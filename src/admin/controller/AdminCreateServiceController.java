package admin.controller;

import admin.interfaces.ServiceRemote;
import admin.model.Category;
import admin.model.Coordinators;
import admin.view.AdminCreateServiceView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

public class AdminCreateServiceController {
    private final AdminCreateServiceView view;
    private final ClientModel clientModel;
    private final String serverIP;
    private final ServiceRemote serviceStub;
    private final List<String> allBens;

    public AdminCreateServiceController(
            ClientModel clientModel,
            String serverIP,
            Runnable onSuccessCallback
    ) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;

        // look up the remote Service stub
        try {
            this.serviceStub = clientModel.getServiceStub();
        } catch (Exception e) {
            throw new RuntimeException("Could not lookup ServiceRemote stub", e);
        }

        this.view = new AdminCreateServiceView();
        this.view.setVisible(true);

        // fetch master beneficiary list over RMI
        try {
            this.allBens = serviceStub.getAllBeneficiaryNames();
        } catch (RemoteException | SQLException e) {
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
            clientModel.getAdminStub()
                    .getCategories()
                    .forEach(c ->
                            combo.addItem(c.getCategoryID() + " – " + c.getCategoryName())
                    );
        } catch (Exception e) {
            showError("Failed to load categories", e);
        }
    }

    private void populateCoordinatorCombo() {
        try {
            JComboBox<String> combo = view.getCoordinatorCombo();
            combo.removeAllItems();
            clientModel.getAdminStub()
                    .getCoordinators()
                    .forEach(c ->
                            combo.addItem(c.getCoordinatorID() + " – " + c.getCoordinatorName())
                    );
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
        view.getAddBeneficiaryBtn().addActionListener(e ->
                view.addBeneficiaryField(allBens)
        );

        view.getRemoveBeneficiaryBtn().addActionListener(e -> {
            List<JComboBox<String>> fields = view.getBeneficiaryFields();
            if (fields.isEmpty()) return;

            String[] opts = fields.stream()
                    .map(cb -> Objects.toString(cb.getSelectedItem(), "<none>"))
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
                if (Objects.equals(fields.get(i).getSelectedItem(), toRemove)) {
                    view.removeBeneficiaryField(i);
                    break;
                }
            }
        });

        view.getSaveBtn().addActionListener(e ->
                onCreateService(onSuccessCallback)
        );
        view.getCancelBtn().addActionListener(e -> {
            view.dispose();
            new AdminServicesController(clientModel, serverIP);
        });

        // navigation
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
            if (view.getNameField().getText().trim().isEmpty()
                    || view.getLocationField().getText().trim().isEmpty()
                    || view.getStartDateField().getText().trim().isEmpty()
                    || view.getStartTimeField().getText().trim().isEmpty()
                    || view.getEndDateField().getText().trim().isEmpty()
                    || view.getEndTimeField().getText().trim().isEmpty())
            {
                throw new IllegalArgumentException("All text fields must be filled out.");
            }
            if (view.getCategoryCombo().getSelectedItem() == null
                    || view.getCoordinatorCombo().getSelectedItem() == null
                    || view.getStatusCombo().getSelectedItem() == null)
            {
                throw new IllegalArgumentException("Category, Coordinator & Status must be selected.");
            }

            String rawStart = view.getStartTimeField().getText().trim();
            String rawEnd   = view.getEndTimeField().getText().trim();
            String startTime = rawStart.matches("\\d{2}:\\d{2}") ? rawStart + ":00" : rawStart;
            String endTime   = rawEnd .matches("\\d{2}:\\d{2}") ? rawEnd   + ":00" : rawEnd;

            int catId   = Integer.parseInt(((String)view.getCategoryCombo().getSelectedItem()).split(" – ")[0]);
            int coordId = Integer.parseInt(((String)view.getCoordinatorCombo().getSelectedItem()).split(" – ")[0]);
            String status = (String)view.getStatusCombo().getSelectedItem();

            int serviceId = serviceStub.createService(
                    view.getNameField().getText().trim(),
                    catId, coordId,
                    view.getLocationField().getText().trim(),
                    view.getStartDateField().getText().trim(),
                    startTime,
                    view.getEndDateField().getText().trim(),
                    endTime,
                    status
            );

            List<String> chosen = view.getBeneficiaryFields().stream()
                    .map(cb -> (String) cb.getSelectedItem())
                    .filter(Objects::nonNull)
                    .filter(s -> !s.isBlank())
                    .toList();

            if (chosen.isEmpty())
                throw new IllegalArgumentException("Please choose at least one beneficiary.");

            serviceStub.replaceBeneficiaries(serviceId, chosen);

            JOptionPane.showMessageDialog(view,
                    "Service #" + serviceId + " created successfully.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            view.dispose();
            if (onSuccessCallback != null) onSuccessCallback.run();
            else new AdminServicesController(clientModel, serverIP);

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view,
                    ex.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);

        } catch (RemoteException | SQLException ex) {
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