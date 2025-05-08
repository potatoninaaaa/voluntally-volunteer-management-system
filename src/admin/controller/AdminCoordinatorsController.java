package admin.controller;

import admin.interfaces.Admin;
import admin.model.Coordinators;
import admin.model.Service;
import admin.view.AddCoordinatorView;
import admin.view.AdminCoordinatorsView;
import admin.view.AdminCoordinatorServicesView;
import connection.ClientModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;
import java.util.List;

public class AdminCoordinatorsController {
    private Admin adminInterface;
    private ClientModel clientModel;
    private String serverIP;
    private AdminCoordinatorsView adminCoordinatorsView;

    public AdminCoordinatorsController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.adminCoordinatorsView = new AdminCoordinatorsView(this);

        initializeServerConnection();
        loadCoordinators();
        initController();
    }

    private void initializeServerConnection() {
        if (clientModel.connectToServer(serverIP)) {
            this.adminInterface = clientModel.getAdminStub();
        } else {
            JOptionPane.showMessageDialog(null,
                    "Server connection failed: " + serverIP,
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadCoordinators() {
        try {
            List<Coordinators> coordinatorsList = adminInterface.getCoordinators();
            adminCoordinatorsView.loadCoordinators(coordinatorsList);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(null,
                    "Failed to load coordinators: " + e.getMessage(),
                    "Data Loading Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void initController() {
        setupSearchFunctionality();
        setupAddCoordinatorButton();
        setupNavigationButtons();
    }

    private void setupSearchFunctionality() {
        adminCoordinatorsView.getSearchBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });
    }

    private void performSearch() {
        String keyword = adminCoordinatorsView.getSearchField().getText().trim().toLowerCase();

        try {
            List<Coordinators> allCoordinators = adminInterface.getCoordinators();

            if (keyword.isEmpty()) {
                // If search field is empty, show all coordinators
                adminCoordinatorsView.loadCoordinators(allCoordinators);
                return;
            }

            // Filter coordinators by keyword
            List<Coordinators> filtered = allCoordinators.stream()
                    .filter(coordinator -> coordinator.getCoordinatorName().toLowerCase().contains(keyword) ||
                            coordinator.getCoordEmail().toLowerCase().contains(keyword))
                    .collect(java.util.stream.Collectors.toList());

            if (filtered.isEmpty()) {
                JOptionPane.showMessageDialog(adminCoordinatorsView,
                        "No coordinators found matching: \"" + keyword + "\"",
                        "Search Results",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            // Show filtered list
            adminCoordinatorsView.loadCoordinators(filtered);

        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(adminCoordinatorsView,
                    "Error searching coordinators: " + e.getMessage(),
                    "Search Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void setupAddCoordinatorButton() {
        adminCoordinatorsView.getAddCoordinatorBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddCoordinatorDialog();
            }
        });
    }

    private void showAddCoordinatorDialog() {
        AddCoordinatorView addView = new AddCoordinatorView(adminCoordinatorsView);

        // Submit button action
        addView.getSubmitButton().addActionListener(e -> handleCoordinatorSubmission(addView));

        // Cancel button action
        addView.getCancelButton().addActionListener(e -> addView.dispose());

        addView.setVisible(true);
    }

    private void handleCoordinatorSubmission(AddCoordinatorView addView) {
        String name = addView.getNameField().getText().trim();
        String email = addView.getEmailField().getText().trim();
        String password = new String(addView.getPasswordField().getPassword());

        // Validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            showErrorDialog(addView, "Please fill all fields", "Validation Error");
            return;
        }

        if (!email.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            showErrorDialog(addView, "Please enter a valid email", "Validation Error");
            return;
        }

        if (password.length() < 8) {
            showErrorDialog(addView, "Password must be at least 8 characters", "Validation Error");
            return;
        }

        try {
            boolean success = adminInterface.addCoordinator(name, email, password);

            if (success) {
                showSuccessDialog(addView);
                refreshCoordinatorList();
                addView.dispose();
            } else {
                showErrorDialog(addView, "Failed to add coordinator", "Error");
            }
        } catch (RemoteException ex) {
            showErrorDialog(addView, "Connection error: " + ex.getMessage(), "Network Error");
            ex.printStackTrace();
        }
    }

    private void showErrorDialog(JFrame parent, String message, String title) {
        JOptionPane.showMessageDialog(parent, message, title, JOptionPane.ERROR_MESSAGE);
    }

    private void showSuccessDialog(JFrame parent) {
        JOptionPane.showMessageDialog(parent,
                "Coordinator added successfully",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshCoordinatorList() {
        try {
            List<Coordinators> coordinatorsList = adminInterface.getCoordinators();
            adminCoordinatorsView.loadCoordinators(coordinatorsList);
        } catch (RemoteException e) {
            showErrorDialog(adminCoordinatorsView,
                    "Failed to refresh coordinator list: " + e.getMessage(),
                    "Refresh Error");
        }
    }

    private void setupNavigationButtons() {
        adminCoordinatorsView.getServicesButton().addActionListener(e -> {
            adminCoordinatorsView.dispose();
            new AdminDashboardController(clientModel, serverIP);
        });

        adminCoordinatorsView.getCoordinatorsButton().addActionListener(e -> {
            adminCoordinatorsView.dispose();
            new AdminCoordinatorsController(clientModel, serverIP);
        });

        adminCoordinatorsView.getCategoryButton().addActionListener(e -> {
            adminCoordinatorsView.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });

        adminCoordinatorsView.getVolunteersButton().addActionListener(e -> {
            adminCoordinatorsView.dispose();
            new AdminVolunteersController(clientModel, serverIP);
        });

        adminCoordinatorsView.getReportButton().addActionListener(e -> {
            adminCoordinatorsView.dispose();
            new AdminCompletionReportController(clientModel, serverIP);
        });
    }

    public void handleViewDetails(int coordinatorId, String coordinatorName) {
        try {
            List<Service> services = adminInterface.getServicesByCoordinator(coordinatorId);

            if (services.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "No services found for this coordinator",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            AdminCoordinatorServicesView servicesView = new AdminCoordinatorServicesView(coordinatorName,
                    coordinatorId, services);
            servicesView.loadServices(services);
            servicesView.getBackButton().addActionListener(e -> servicesView.dispose());
            // Wire up search bar to filter table
            JTextField searchField = servicesView.getSearchField();
            JTable servicesTable = servicesView.getServicesTable();
            searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
                public void insertUpdate(javax.swing.event.DocumentEvent e) {
                    filter();
                }

                public void removeUpdate(javax.swing.event.DocumentEvent e) {
                    filter();
                }

                public void changedUpdate(javax.swing.event.DocumentEvent e) {
                    filter();
                }

                private void filter() {
                    String keyword = searchField.getText().trim().toLowerCase();
                    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) servicesTable
                            .getModel();
                    model.setRowCount(0);
                    for (Service s : services) {
                        String id = String.valueOf(s.getServiceID()).toLowerCase();
                        String name = s.getServiceName().toLowerCase();
                        if (keyword.isEmpty() || id.contains(keyword) || name.contains(keyword)) {
                            model.addRow(new Object[] { s.getServiceID(), s.getServiceName() });
                        }
                    }
                }
            });
            servicesView.setVisible(true);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(null,
                    "Error fetching services: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}