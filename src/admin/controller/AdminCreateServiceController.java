package admin.controller;

import admin.view.AdminCreateServiceView;
import admin.model.Category;
import admin.model.Coordinators;
import admin.model.ServiceImpl;
import connection.ClientModel;
import connection.MySQLConnection;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

public class AdminCreateServiceController {
    private final AdminCreateServiceView view;
    private final ClientModel clientModel;
    private final String serverIP;
    private final ServiceImpl serviceDao;
    private final List<String> allBens;

    public AdminCreateServiceController(ClientModel clientModel, String serverIP, Runnable onSuccessCallback) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.view = new AdminCreateServiceView();
        this.serviceDao = new ServiceImpl();
        this.view.setVisible(true);

        try {
            // Load master list of all beneficiaries
            this.allBens = serviceDao.getAllBeneficiaryNames();
        } catch (SQLException e) {
            throw new RuntimeException("Unable to load beneficiary list", e);
        }

        populateCategoryCombo();
        populateCoordinatorCombo();
        populateStatusCombo();
        setupButtonListeners(onSuccessCallback);
    }

    private void populateCategoryCombo() {
        try {
            JComboBox<String> combo = view.getCategoryCombo();
            combo.removeAllItems();
            for (Category c : clientModel.getAdminStub().getCategories()) {
                combo.addItem(c.getCategoryID() + " – " + c.getCategoryName());
            }
        } catch (Exception e) {
            showError("Failed to load categories", e);
        }
    }

    private void populateCoordinatorCombo() {
        try {
            JComboBox<String> combo = view.getCoordinatorCombo();
            combo.removeAllItems();
            for (Coordinators c : clientModel.getAdminStub().getCoordinators()) {
                combo.addItem(c.getCoordinatorID() + " – " + c.getCoordinatorName());
            }
        } catch (Exception e) {
            showError("Failed to load coordinators", e);
        }
    }

    private void populateStatusCombo() {
        JComboBox<String> combo = view.getStatusCombo();
        combo.removeAllItems();
        for (String s : List.of("Pending", "Active", "Completed", "Cancelled")) {
            combo.addItem(s);
        }
    }

    private void setupButtonListeners(Runnable onSuccessCallback) {
        // + button: add new beneficiary field
        view.getAddBeneficiaryBtn().addActionListener(e -> {
            view.addBeneficiaryField(allBens);
        });

        // – button: remove selected beneficiary
        view.getRemoveBeneficiaryBtn().addActionListener(e -> {
            List<JComboBox<String>> fields = view.getBeneficiaryFields();
            if (fields.isEmpty()) return;

            String[] opts = fields.stream()
                    .map(cb -> (String) cb.getSelectedItem())
                    .map(s -> s == null ? "<none>" : s)
                    .toArray(String[]::new);

            String toRemove = (String) JOptionPane.showInputDialog(
                    view,
                    "Which beneficiary do you want to remove?",
                    "Remove Beneficiary",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opts,
                    opts[0]);
            if (toRemove == null) return;

            for (int i = 0; i < fields.size(); i++) {
                String sel = (String) fields.get(i).getSelectedItem();
                if (Objects.equals(sel, toRemove)) {
                    view.removeBeneficiaryField(i);
                    break;
                }
            }
        });

        view.getSaveBtn().addActionListener(e -> onCreateService(onSuccessCallback));
        view.getCancelBtn().addActionListener(e -> {
            view.dispose();
            new AdminServicesController(clientModel, serverIP);
        });

        // Navigation buttons
        view.getServicesButton().addActionListener(e -> {
            view.dispose();
            new AdminServicesController(clientModel, serverIP);
        });
        view.getVolunteersButton().addActionListener(e -> {
            view.dispose();
            new AdminVolunteersController(clientModel, serverIP);
        });
        view.getCoordinatorsButton().addActionListener(e -> {
            view.dispose();
            new AdminCoordinatorsController(clientModel, serverIP);
        });
        view.getCategoryButton().addActionListener(e -> {
            view.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });
        view.getReportButton().addActionListener(e -> {
            view.dispose();
            new AdminCompletionReportController(clientModel, serverIP);
        });
    }

    private void onCreateService(Runnable onSuccessCallback) {
        try {
            // Validate required fields
            if (view.getNameField().getText().trim().isEmpty()
                    || view.getLocationField().getText().trim().isEmpty()
                    || view.getStartDateField().getText().trim().isEmpty()
                    || view.getStartTimeField().getText().trim().isEmpty()
                    || view.getEndDateField().getText().trim().isEmpty()
                    || view.getEndTimeField().getText().trim().isEmpty()) {
                throw new IllegalArgumentException("All text fields must be filled out.");
            }

            if (view.getCategoryCombo().getSelectedItem() == null
                    || view.getCoordinatorCombo().getSelectedItem() == null
                    || view.getStatusCombo().getSelectedItem() == null) {
                throw new IllegalArgumentException("Category, Coordinator & Status must be selected.");
            }

            // Normalize times
            String rawStart = view.getStartTimeField().getText().trim();
            String rawEnd = view.getEndTimeField().getText().trim();
            String startTime = rawStart.matches("\\d{2}:\\d{2}") ? rawStart + ":00" : rawStart;
            String endTime = rawEnd.matches("\\d{2}:\\d{2}") ? rawEnd + ":00" : rawEnd;

            // Parse combos
            int catId = Integer.parseInt(((String) view.getCategoryCombo().getSelectedItem()).split(" – ")[0]);
            int coordId = Integer.parseInt(((String) view.getCoordinatorCombo().getSelectedItem()).split(" – ")[0]);
            String status = (String) view.getStatusCombo().getSelectedItem();

            // Create service record
            int serviceId = serviceDao.createService(
                    view.getNameField().getText().trim(),
                    catId, coordId,
                    view.getLocationField().getText().trim(),
                    view.getStartDateField().getText().trim(),
                    startTime,
                    view.getEndDateField().getText().trim(),
                    endTime,
                    status);

            // Collect chosen beneficiaries
            List<String> chosen = view.getBeneficiaryFields().stream()
                    .map(cb -> (String) cb.getSelectedItem())
                    .filter(Objects::nonNull)
                    .filter(s -> !s.isBlank())
                    .toList();

            if (chosen.isEmpty()) {
                throw new IllegalArgumentException("Please choose at least one beneficiary.");
            }

            // Add beneficiaries to DB
            serviceDao.replaceBeneficiaries(serviceId, chosen);

            JOptionPane.showMessageDialog(view,
                    "Service #" + serviceId + " created successfully.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            view.dispose();
            if (onSuccessCallback != null) {
                onSuccessCallback.run();
            } else {
                new AdminServicesController(clientModel, serverIP);
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view,
                    ex.getMessage(),
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            showError("Error creating service", ex);
        }
    }

    private void showError(String title, Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(view,
                title + ":\n" + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}