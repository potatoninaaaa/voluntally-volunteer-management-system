package admin.controller;

import admin.interfaces.ServiceRemote;
import admin.view.AdminCreateServiceView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class AdminCreateServiceController {
    private final AdminCreateServiceView view;
    private final ClientModel clientModel;
    private final String serverIP;
    private final ServiceRemote serviceStub;
    private final List<String> allBens;

    public AdminCreateServiceController(ClientModel clientModel, String serverIP, Runnable onSuccessCallback) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.view = new AdminCreateServiceView();

        try {
            this.serviceStub = clientModel.getServiceStub();
        } catch (Exception e) {
            throw new RuntimeException("Could not lookup ServiceRemote stub", e);
        }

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
            clientModel.getAdminStub().getCategories().forEach(c ->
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
            clientModel.getAdminStub().getCoordinators().forEach(c ->
                    combo.addItem(c.getCoordinatorID() + " – " + c.getCoordinatorName())
            );
        } catch (Exception e) {
            showError("Failed to load coordinators", e);
        }
    }

    private void populateStatusCombo() {
        JComboBox<String> combo = view.getStatusCombo();
        combo.removeAllItems();
        for (String status : List.of("Pending", "Active", "Completed", "Cancelled")) {
            combo.addItem(status);
        }
    }

    private void setupButtonListeners(Runnable onSuccessCallback) {
        view.getAddBeneficiaryBtn().addActionListener(e -> view.addBeneficiaryField(allBens));

        view.getRemoveBeneficiaryBtn().addActionListener(e -> {
            List<JComboBox<String>> fields = view.getBeneficiaryFields();
            if (fields.isEmpty()) return;

            String[] opts = fields.stream()
                    .map(cb -> Objects.toString(cb.getSelectedItem(), "<none>"))
                    .toArray(String[]::new);

            String toRemove = (String) JOptionPane.showInputDialog(
                    view,
                    "Select the beneficiary to remove:",
                    "Remove Beneficiary",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opts,
                    opts[0]
            );

            if (toRemove == null) return;

            for (int i = 0; i < fields.size(); i++) {
                if (Objects.equals(fields.get(i).getSelectedItem(), toRemove)) {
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

        // Top Navigation
        view.getServicesButton().addActionListener(e -> switchView(AdminServicesController.class));
        view.getVolunteersButton().addActionListener(e -> switchView(AdminVolunteersController.class));
        view.getCoordinatorsButton().addActionListener(e -> switchView(AdminCoordinatorsController.class));
        view.getCategoryButton().addActionListener(e -> switchView(AdminCategoryListController.class));
        view.getReportButton().addActionListener(e -> switchView(AdminCompletionReportController.class));
    }

    private void onCreateService(Runnable onSuccessCallback) {
        try {
            // Input validation omitted for brevity...

            int serviceId = serviceStub.createService(
                    view.getNameField().getText().trim(),
                    Integer.parseInt(view.getCategoryCombo().getSelectedItem().toString().split(" – ")[0]),
                    Integer.parseInt(view.getCoordinatorCombo().getSelectedItem().toString().split(" – ")[0]),
                    view.getLocationField().getText().trim(),
                    view.getStartDateField().getText().trim(),
                    normalizeTime(view.getStartTimeField().getText().trim()),
                    view.getEndDateField().getText().trim(),
                    normalizeTime(view.getEndTimeField().getText().trim()),
                    view.getStatusCombo().getSelectedItem().toString()
            );

            List<String> selectedBeneficiaries = view.getBeneficiaryFields().stream()
                    .map(cb -> (String) cb.getSelectedItem())
                    .filter(Objects::nonNull)
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .distinct()
                    .toList();

            serviceStub.replaceBeneficiaries(serviceId, selectedBeneficiaries);

            JOptionPane.showMessageDialog(view,
                    "Service #" + serviceId + " created successfully.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            // Dispose the view
            view.dispose();

            // Always navigate to AdminServicesController
            new AdminServicesController(clientModel, serverIP);

            // Then run callback if any
            if (onSuccessCallback != null) {
                onSuccessCallback.run();
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (RemoteException | SQLException ex) {
            showError("Error creating service", ex);
        } catch (Exception ex) {
            showError("Unexpected error", ex);
        }
    }

    private String normalizeTime(String raw) {
        return raw.matches("\\d{2}:\\d{2}") ? raw + ":00" : raw;
    }

    private void switchView(Class<?> controllerClass) {
        view.dispose();
        try {
            controllerClass.getConstructor(ClientModel.class, String.class)
                    .newInstance(clientModel, serverIP);
        } catch (Exception e) {
            showError("Failed to navigate", e);
        }
    }

    private void showError(String title, Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(view,
                title + ":\n" + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}