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

    public AdminCreateServiceController(ClientModel clientModel, String serverIP) {
        this(clientModel, serverIP, null);
    }

    public AdminCreateServiceController(ClientModel clientModel, String serverIP, Runnable onSuccessCallback) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.view = new AdminCreateServiceView(); // View already includes styled nav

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

        // Top Navigation Buttons
        view.getServicesButton().addActionListener(e -> switchView(AdminServicesController.class));
        view.getVolunteersButton().addActionListener(e -> switchView(AdminVolunteersController.class));
        view.getCoordinatorsButton().addActionListener(e -> switchView(AdminCoordinatorsController.class));
        view.getCategoryButton().addActionListener(e -> switchView(AdminCategoryListController.class));
        view.getReportButton().addActionListener(e -> switchView(AdminCompletionReportController.class));
    }

    private void onCreateService(Runnable onSuccessCallback) {
        try {
            // Trim and collect all field inputs
            String name = view.getNameField().getText().trim();
            String location = view.getLocationField().getText().trim();
            String startDate = view.getStartDateField().getText().trim();
            String endDate = view.getEndDateField().getText().trim();
            String rawStartTime = view.getStartTimeField().getText().trim();
            String rawEndTime = view.getEndTimeField().getText().trim();

            // Basic empty field check
            if (name.isEmpty() || location.isEmpty() ||
                    startDate.isEmpty() || endDate.isEmpty() ||
                    rawStartTime.isEmpty() || rawEndTime.isEmpty()) {
                throw new IllegalArgumentException("All fields must be filled out.");
            }

            // Validate dropdown selections
            if (view.getCategoryCombo().getSelectedItem() == null ||
                    view.getCoordinatorCombo().getSelectedItem() == null ||
                    view.getStatusCombo().getSelectedItem() == null) {
                throw new IllegalArgumentException("Please select Category, Coordinator, and Status.");
            }

            // Normalize and validate time format
            String startTime = rawStartTime.matches("\\d{2}:\\d{2}") ? rawStartTime + ":00" : rawStartTime;
            String endTime = rawEndTime.matches("\\d{2}:\\d{2}") ? rawEndTime + ":00" : rawEndTime;

            if (!startTime.matches("\\d{2}:\\d{2}:\\d{2}") || !endTime.matches("\\d{2}:\\d{2}:\\d{2}")) {
                throw new IllegalArgumentException("Time must be in HH:mm or HH:mm:ss format.");
            }

            // Parse dates and times to compare
            LocalDate sDate = LocalDate.parse(startDate);
            LocalDate eDate = LocalDate.parse(endDate);
            LocalTime sTime = LocalTime.parse(startTime);
            LocalTime eTime = LocalTime.parse(endTime);

            if (sDate.isAfter(eDate)) {
                throw new IllegalArgumentException("Start date cannot be after end date.");
            }

            if (sDate.equals(eDate) && !sTime.isBefore(eTime)) {
                throw new IllegalArgumentException("Start time must be before end time on the same day.");
            }

            // Extract combo selections
            int categoryId = Integer.parseInt(view.getCategoryCombo().getSelectedItem().toString().split(" – ")[0]);
            int coordinatorId = Integer.parseInt(view.getCoordinatorCombo().getSelectedItem().toString().split(" – ")[0]);
            String status = view.getStatusCombo().getSelectedItem().toString();

            // Collect and validate beneficiaries
            List<String> selectedBeneficiaries = view.getBeneficiaryFields().stream()
                    .map(cb -> (String) cb.getSelectedItem())
                    .filter(Objects::nonNull)
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .distinct()
                    .toList();


            Set<String> uniqueBeneficiaries = new HashSet<>(selectedBeneficiaries);

            if (selectedBeneficiaries.isEmpty()) {
                throw new IllegalArgumentException("At least one beneficiary must be selected.");
            }
            if (uniqueBeneficiaries.isEmpty()) {
                throw new IllegalArgumentException("At least one beneficiary must be selected.");
            }

            // Create service
            int serviceId = serviceStub.createService(
                    name, categoryId, coordinatorId, location,
                    startDate, startTime, endDate, endTime, status
            );

            // Attach beneficiaries
            serviceStub.replaceBeneficiaries(serviceId, selectedBeneficiaries);

            // Notify and redirect
            JOptionPane.showMessageDialog(view,
                    "Service #" + serviceId + " created successfully.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            new AdminServicesController(clientModel, serverIP);

            if (onSuccessCallback != null) onSuccessCallback.run();
            else new AdminServicesController(clientModel, serverIP);

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (RemoteException | SQLException ex) {
            showError("Error creating service", ex);
        } catch (Exception ex) {
            showError("Unexpected error", ex);
        }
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
