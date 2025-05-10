package admin.controller;

import admin.model.Category;
import admin.model.Coordinators;
import admin.model.Service;
import admin.model.ServiceImpl;
import admin.view.AdminEditServiceView;
import connection.ClientModel;
import connection.MySQLConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class AdminEditServiceController {
    private final AdminEditServiceView view;
    private final ClientModel clientModel;
    private final String serverIP;
    private final int serviceId;
    private final ServiceImpl serviceDao;
    private final List<String> allBens;

    public AdminEditServiceController(ClientModel clientModel, String serverIP, int serviceId) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.serviceId = serviceId;
        this.view = new AdminEditServiceView();
        this.serviceDao = new ServiceImpl();

        try {
            // 1) load master list of all beneficiaries
            this.allBens = serviceDao.getAllBeneficiaryNames();
        } catch (SQLException e) {
            throw new RuntimeException("Unable to load beneficiary list", e);
        }

        populateCategoryCombo();
        populateCoordinatorCombo();
        populateStatusCombo();
        loadServiceIntoForm();
        setupButtonListeners();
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
        for (String s : Arrays.asList("Pending", "Active", "Completed", "Cancelled")) {
            combo.addItem(s);
        }
    }

    private void loadServiceIntoForm() {
        try {
            Service svc = serviceDao.getServiceById(serviceId);
            if (svc == null) {
                JOptionPane.showMessageDialog(view,
                        "Service #" + serviceId + " not found.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                view.dispose();
                return;
            }

            // 2) fill basic fields
            view.getServiceIdField().setText("" + svc.getServiceID());
            view.getNameField().setText(svc.getServiceName());
            view.getLocationField().setText(svc.getLocation());
            view.getStartDateField().setText(svc.getStartDate().toString());
            view.getStartTimeField().setText(svc.getStartTime().toLocalDateTime().toLocalTime().toString());
            view.getEndDateField().setText(svc.getEndDate().toString());
            view.getEndTimeField().setText(svc.getEndTime().toLocalDateTime().toLocalTime().toString());

            // 3) select combos
            selectComboItem(view.getCategoryCombo(), svc.getCategoryID());
            selectComboItem(view.getCoordinatorCombo(), svc.getCoordinatorID());
            view.getStatusCombo().setSelectedItem(svc.getServiceStatus());

            // 4) build beneficiary dropdowns
            List<String> existing = serviceDao.getBeneficiaries(serviceId);
            view.beneficiariesPanel.removeAll();
            view.beneficiaryFields.clear();

            for (String ben : existing) {
                view.addBeneficiaryField(allBens);
                JComboBox<String> cb = view.beneficiaryFields.get(view.beneficiaryFields.size() - 1);
                cb.setSelectedItem(ben);
            }
            // if no existing, still leave one empty
            if (existing.isEmpty()) {
                view.addBeneficiaryField(allBens);
            }

            view.beneficiariesPanel.revalidate();
            view.beneficiariesPanel.repaint();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Error loading service:\n" + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            view.dispose();
        }
    }

    private void setupButtonListeners() {
        // + button: drop in a new empty combo
        view.getAddBeneficiaryBtn().addActionListener(e -> {
            view.addBeneficiaryField(allBens);
        });

        // – button: pick which dropdown to remove
        view.getRemoveBeneficiaryBtn().addActionListener(e -> {
            List<JComboBox<String>> fields = view.beneficiaryFields;
            if (fields.isEmpty())
                return;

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
            if (toRemove == null)
                return;

            for (int i = 0; i < fields.size(); i++) {
                String sel = (String) fields.get(i).getSelectedItem();
                if (Objects.equals(sel, toRemove)) {
                    view.beneficiariesPanel.remove(fields.get(i));
                    fields.remove(i);
                    view.beneficiariesPanel.revalidate();
                    view.beneficiariesPanel.repaint();
                    break;
                }
            }
        });

        view.getSaveBtn().addActionListener(e -> onSave());
        view.getCancelBtn().addActionListener(e -> {
            view.dispose();
            new AdminServicesController(clientModel, serverIP);
        });

        // nav bar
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
            new AdminViewCompletionReportController(clientModel, serverIP, serviceId);
        });
    }

    private void onSave() {
        try {
            // 1) validate free‐form fields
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

            // 2) normalize times
            String rawStart = view.getStartTimeField().getText().trim();
            String rawEnd = view.getEndTimeField().getText().trim();
            String startTime = rawStart.matches("\\d{2}:\\d{2}") ? rawStart + ":00" : rawStart;
            String endTime = rawEnd.matches("\\d{2}:\\d{2}") ? rawEnd + ":00" : rawEnd;

            // 3) parse combos
            int catId = Integer.parseInt(((String) view.getCategoryCombo().getSelectedItem()).split(" – ")[0]);
            int coordId = Integer.parseInt(((String) view.getCoordinatorCombo().getSelectedItem()).split(" – ")[0]);
            String status = (String) view.getStatusCombo().getSelectedItem();

            // 4) update service record
            serviceDao.updateService(
                    serviceId,
                    view.getNameField().getText().trim(),
                    catId, coordId,
                    view.getLocationField().getText().trim(),
                    view.getStartDateField().getText().trim(),
                    startTime,
                    view.getEndDateField().getText().trim(),
                    endTime,
                    status);

            // 5) collect chosen beneficiaries
            List<String> chosen = view.beneficiaryFields.stream()
                    .map(cb -> (String) cb.getSelectedItem())
                    .filter(Objects::nonNull)
                    .filter(s -> !s.trim().isEmpty())
                    .collect(Collectors.toList());

            if (chosen.isEmpty()) {
                throw new IllegalArgumentException("Please choose at least one beneficiary.");
            }

            // 6) replace beneficiaries in DB
            serviceDao.replaceBeneficiaries(serviceId, chosen);

            JOptionPane.showMessageDialog(view,
                    "Service updated successfully.",
                    "Saved", JOptionPane.INFORMATION_MESSAGE);

            view.dispose();
            new AdminServicesController(clientModel, serverIP);

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view,
                    ex.getMessage(),
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            showError("Error saving changes", ex);
        }
    }

    private void selectComboItem(JComboBox<String> combo, int id) {
        String prefix = id + " – ";
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).startsWith(prefix)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void showError(String title, Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(view,
                title + ":\n" + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}