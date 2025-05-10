package admin.controller;

import admin.interfaces.Admin;
import admin.view.AdminCreateCategoryView;
import connection.ClientModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;

public class AdminCreateCategoryController {
    private Admin adminInterface;
    private ClientModel clientModel;
    private String serverIP;
    private AdminCreateCategoryView adminCreateCategoryView;

    public AdminCreateCategoryController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.adminCreateCategoryView = new AdminCreateCategoryView();

        if (clientModel.connectToServer(serverIP)) {
            this.adminInterface = clientModel.getAdminStub();
        } else {
            JOptionPane.showMessageDialog(null, "Server connection failed: " + serverIP);
        }

        initController();
    }

    private void initController() {
        adminCreateCategoryView.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoryName = adminCreateCategoryView.getCategoryName();
                String description = adminCreateCategoryView.getDescription();

                if (categoryName.isEmpty() || description.isEmpty()) {
                    JOptionPane.showMessageDialog(adminCreateCategoryView, "Please fill in all fields.", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    boolean success = adminInterface.createCategory(categoryName, description);
                    if (success) {
                        JOptionPane.showMessageDialog(adminCreateCategoryView, "Category added successfully.",
                                "Success", JOptionPane.INFORMATION_MESSAGE);
                        adminCreateCategoryView.clearFields();
                    } else {
                        JOptionPane.showMessageDialog(adminCreateCategoryView,
                                "Category name already exists. Please use a different name.", "Duplicate Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (RemoteException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(adminCreateCategoryView,
                            "An error occurred while adding the category: " + ex.getMessage(), "Server Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        adminCreateCategoryView.getBackButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adminCreateCategoryView.dispose();
                new AdminServicesController(clientModel, serverIP);
            }
        });
    }
}
