package admin.controller;

import admin.interfaces.ServiceRemote;
import admin.model.Category;
import admin.model.Coordinators;
import admin.model.Service;
import admin.view.AdminCreateBeneficiaryView;
import admin.view.AdminEditServiceView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class AdminEditServiceController {
    private final AdminEditServiceView view;
    private final ClientModel clientModel;
    private final String serverIP;
    private final int serviceId;
    private final ServiceRemote serviceStub;
    private final List<String> allBens;

    public AdminEditServiceController(ClientModel clientModel, String serverIP, int serviceId) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.serviceId   = serviceId;
        this.view        = new AdminEditServiceView();

        // lookup the remote stub
        try {
            this.serviceStub = clientModel.getServiceStub();
        } catch (Exception e) {
            throw new RuntimeException("Could not lookup ServiceRemote stub", e);
        }

        // fetch master beneficiary list
        try {
            this.allBens = serviceStub.getAllBeneficiaryNames();
        } catch (RemoteException | SQLException e) {
            throw new RuntimeException("Unable to load beneficiary list", e);
        }

        populateCategoryCombo();
        populateCoordinatorCombo();
        populateStatusCombo();
        loadServiceIntoForm();
        setupButtonListeners();

        view.setVisible(true);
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

    private void loadServiceIntoForm() {
        try {
            Service svc = serviceStub.getServiceById(serviceId);
            if (svc == null) {
                JOptionPane.showMessageDialog(view,
                        "Service #" + serviceId + " not found.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                view.dispose();
                return;
            }

            // populate text fields
            view.getServiceIdField().setText(String.valueOf(svc.getServiceID()));
            view.getNameField().setText(svc.getServiceName());
            view.getLocationField().setText(svc.getLocation());
            view.getStartDateField().setText(svc.getStartDate().toString());
            view.getStartTimeField().setText(
                    svc.getStartTime().toLocalDateTime().toLocalTime().toString());
            view.getEndDateField().setText(svc.getEndDate().toString());
            view.getEndTimeField().setText(
                    svc.getEndTime().toLocalDateTime().toLocalTime().toString());

            // select combos
            selectComboItem(view.getCategoryCombo(),   svc.getCategoryID());
            selectComboItem(view.getCoordinatorCombo(),svc.getCoordinatorID());
            view.getStatusCombo().setSelectedItem(svc.getServiceStatus());

            // load existing beneficiaries
            List<String> existing = serviceStub.getBeneficiaries(serviceId);
            view.getBeneficiariesPanel().removeAll();
            view.getBeneficiaryFields().clear();

            if (existing.isEmpty()) {
                view.addBeneficiaryField(allBens);
            } else {
                for (String ben : existing) {
                    view.addBeneficiaryField(allBens);
                    JComboBox<String> cb = view.getBeneficiaryFields()
                            .get(view.getBeneficiaryFields().size()-1);
                    cb.setSelectedItem(ben);
                }
            }

            view.getBeneficiariesPanel().revalidate();
            view.getBeneficiariesPanel().repaint();

        } catch (RemoteException | SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Error loading service:\n" + ex.getMessage(),
                    "Remote/DB Error", JOptionPane.ERROR_MESSAGE);
            view.dispose();
        }
    }

    private void setupButtonListeners() {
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
                    view.getBeneficiariesPanel().remove(fields.get(i));
                    fields.remove(i);
                    view.getBeneficiariesPanel().revalidate();
                    view.getBeneficiariesPanel().repaint();
                    break;
                }
            }
        });

        view.getAddNewBeneficiaryBtn().addActionListener(e -> {
            new AdminCreateBeneficiaryController(
                    clientModel,
                    serverIP,
                    serviceId,
                    () -> {  // <-- onSuccess callback using RMI
                        SwingUtilities.invokeLater(() -> {
                            try {
                                // fetch updated beneficiaries from RMI stub
                                List<String> updated = clientModel.getAdminStub().getBeneficiaries(serviceId);

                                // rebuild the combo-boxes
                                view.beneficiariesPanel.removeAll();
                                view.beneficiaryFields.clear();
                                for (String ben : updated) {
                                    view.addBeneficiaryField(allBens);
                                    JComboBox<String> cb = view.beneficiaryFields.get(view.beneficiaryFields.size() - 1);
                                    cb.setSelectedItem(ben);
                                }
                                // if none, leave one empty
                                if (updated.isEmpty()) {
                                    view.addBeneficiaryField(allBens);
                                }
                                view.beneficiariesPanel.revalidate();
                                view.beneficiariesPanel.repaint();
                            } catch (RemoteException ex) {
                                ex.printStackTrace();
                                JOptionPane.showMessageDialog(view,
                                        "Error refreshing beneficiaries:\n" + ex.getMessage(),
                                        "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        });
                    }
            );
        });

        view.getSaveBtn().addActionListener(e -> onSave());
        view.getCancelBtn().addActionListener(e -> {
            view.dispose();
            new AdminServicesController(clientModel, serverIP);
        });

        view.getServicesButton().addActionListener(e -> switchToServices());
        view.getVolunteersButton().addActionListener(e -> switchToVolunteers());
        view.getCoordinatorsButton().addActionListener(e -> switchToCoordinators());
        view.getCategoryButton().addActionListener(e -> switchToCategory());
        view.getReportButton().addActionListener(e -> switchToReport());
    }

    private void onSave() {
        try {
            // validation
            if (view.getNameField().getText().trim().isEmpty()
                    || view.getLocationField().getText().trim().isEmpty()
                    || view.getStartDateField().getText().trim().isEmpty()
                    || view.getStartTimeField().getText().trim().isEmpty()
                    || view.getEndDateField().getText().trim().isEmpty()
                    || view.getEndTimeField().getText().trim().isEmpty())
                throw new IllegalArgumentException("All text fields must be filled out.");

            if (view.getCategoryCombo().getSelectedItem() == null
                    || view.getCoordinatorCombo().getSelectedItem() == null
                    || view.getStatusCombo().getSelectedItem() == null)
                throw new IllegalArgumentException("Category, Coordinator & Status must be selected.");

            // normalize times
            String rawStart = view.getStartTimeField().getText().trim();
            String rawEnd   = view.getEndTimeField().getText().trim();
            String startTime = rawStart.matches("\\d{2}:\\d{2}") ? rawStart + ":00" : rawStart;
            String endTime   = rawEnd  .matches("\\d{2}:\\d{2}") ? rawEnd   + ":00" : rawEnd;

            // parse combos
            int catId   = Integer.parseInt(((String)view.getCategoryCombo().getSelectedItem()).split(" – ")[0]);
            int coordId = Integer.parseInt(((String)view.getCoordinatorCombo().getSelectedItem()).split(" – ")[0]);
            String status = (String)view.getStatusCombo().getSelectedItem();

            // check volunteers if setting Active
            int volCount = serviceStub.getVolunteerCount(serviceId);
            if ("Active".equalsIgnoreCase(status) && volCount == 0)
                throw new IllegalArgumentException(
                        "Cannot set status to Active because no volunteers are registered.");

            // collect beneficiaries
            List<String> chosen = view.getBeneficiaryFields().stream()
                    .map(cb -> (String)cb.getSelectedItem())
                    .filter(Objects::nonNull)
                    .filter(s -> !s.isBlank())
                    .toList();

            if (chosen.isEmpty())
                throw new IllegalArgumentException("Please choose at least one beneficiary.");
            if (chosen.size() != new HashSet<>(chosen).size())
                throw new IllegalArgumentException("Each beneficiary must be unique.");

            // update via RMI
            serviceStub.updateService(
                    serviceId,
                    view.getNameField().getText().trim(),
                    catId, coordId,
                    view.getLocationField().getText().trim(),
                    view.getStartDateField().getText().trim(),
                    startTime,
                    view.getEndDateField().getText().trim(),
                    endTime,
                    status
            );
            serviceStub.replaceBeneficiaries(serviceId, chosen);

            JOptionPane.showMessageDialog(view,
                    "Service updated successfully.",
                    "Saved", JOptionPane.INFORMATION_MESSAGE);

            view.dispose();
            new AdminServicesController(clientModel, serverIP);

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view,
                    ex.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);

        } catch (RemoteException | SQLException ex) {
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

    private void switchToServices() {
        view.dispose();
        new AdminServicesController(clientModel, serverIP);
    }
    private void switchToVolunteers() {
        view.dispose();
        new AdminVolunteersController(clientModel, serverIP);
    }
    private void switchToCoordinators() {
        view.dispose();
        new AdminCoordinatorsController(clientModel, serverIP);
    }
    private void switchToCategory() {
        view.dispose();
        new AdminCategoryListController(clientModel, serverIP);
    }
    private void switchToReport() {
        view.dispose();
        new AdminCompletionReportController(clientModel, serverIP);
    }

    private void showError(String title, Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(view,
                title + ":\n" + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}