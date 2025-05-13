package admin.controller;

import admin.interfaces.Admin;
import admin.model.Category;
import admin.view.AdminCreateCategoryView;
import connection.ClientModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.List;

public class AdminCreateCategoryController {
    private Admin      adminInterface;
    private final ClientModel clientModel;
    private final String      serverIP;
    private final AdminCreateCategoryView view;

    public AdminCreateCategoryController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.view        = new AdminCreateCategoryView();

        if (!clientModel.connectToServer(serverIP)) {
            JOptionPane.showMessageDialog(null,
                    "Server connection failed: " + serverIP,
                    "Connection Error", JOptionPane.ERROR_MESSAGE);
            view.dispose();
            return;
        }

        this.adminInterface = clientModel.getAdminStub();
        initController();
        view.setVisible(true);
    }

    private void initController() {
        view.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoryName = view.getCategoryName().trim();
                String description  = view.getDescription().trim();

                if (categoryName.isEmpty() || description.isEmpty()) {
                    JOptionPane.showMessageDialog(view,
                            "Please fill in all fields.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    // Try to create on server
                    boolean success = adminInterface.createCategory(categoryName, description);

                    if (success) {
                        JOptionPane.showMessageDialog(view,
                                "Category added successfully.",
                                "Success", JOptionPane.INFORMATION_MESSAGE);
                        view.clearFields();
                        return;
                    }

                    // Stub returned false → double-check real duplicates
                    List<Category> refreshed = adminInterface.getCategories();
                    boolean isDuplicate = refreshed.stream()
                            .anyMatch(c -> c.getCategoryName().equalsIgnoreCase(categoryName));

                    if (isDuplicate) {
                        JOptionPane.showMessageDialog(view,
                                "Category name \"" + categoryName + "\" already exists.",
                                "Duplicate Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(view,
                                "An unexpected error occurred creating the category.\n"
                                        + "Please check server logs.",
                                "Server Error", JOptionPane.ERROR_MESSAGE);
                    }

                } catch (RemoteException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(view,
                            "An error occurred while adding the category:\n" + ex.getMessage(),
                            "Server Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        view.getBackButton().addActionListener(e -> {
            view.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });
    }
}