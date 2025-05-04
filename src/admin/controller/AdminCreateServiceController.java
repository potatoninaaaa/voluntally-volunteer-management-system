package admin.controller;

import admin.view.AdminCreateServiceView;
import connection.ClientModel;
import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;

public class AdminCreateServiceController {
    private AdminCreateServiceView view;
    private ClientModel clientModel;

    public AdminCreateServiceController(ClientModel clientModel) {
        this.clientModel = clientModel;
        this.view = new AdminCreateServiceView(null); // Pass parent frame if available

        view.getSubmitBtn().addActionListener(e -> createService());
        view.getCancelBtn().addActionListener(e -> view.dispose());

        loadCategories();
    }

    private void loadCategories() {
        try {
            List<String> categories = clientModel.getAdminStub().getAllCategories();
            JComboBox<String> categoryCombo = view.getCategoryComboBox();
            categoryCombo.setModel(new DefaultComboBoxModel<>(categories.toArray(new String[0])));
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view, "Error loading categories",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void createService() {
        // Validate inputs first
        if (view.getServiceName().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Service name cannot be empty",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            boolean success = clientModel.getAdminStub().createService(
                    view.getServiceName(),
                    (String) view.getCategoryComboBox().getSelectedItem(),
                    String.valueOf(view.getLocation()),
                    view.getStartDate(),
                    view.getEndDate()
            );

            if (success) {
                JOptionPane.showMessageDialog(view,
                        "Service created successfully",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();
            } else {
                JOptionPane.showMessageDialog(view,
                        "Failed to create service",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Error creating service: " + e.getMessage(),
                    "Connection Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}