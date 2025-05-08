package admin.controller;

import admin.model.Service;
import admin.view.AdminServicesView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class AdminServicesController {
    private AdminServicesView view;
    private ClientModel clientModel;
    private String serverIP;

    public AdminServicesController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.view = new AdminServicesView(this);

        setupEventListeners();
        loadServices();
        setupNavigationButtons();
    }

    private void setupEventListeners() {
        view.getCreateServiceBtn().addActionListener(e -> showCreateServiceDialog());
        view.getSearchBtn().addActionListener(e -> searchServices());
        view.getSortComboBox().addActionListener(e -> sortServices());
    }

    private void setupNavigationButtons() {
        view.getServicesButton().addActionListener(e -> {
            JOptionPane.showMessageDialog(view,
                    "You are already on the Services page",
                    "Navigation",
                    JOptionPane.INFORMATION_MESSAGE);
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

    private void loadServices() {
        try {
            List<Service> services = clientModel.getAdminStub().getAllServices();
            view.loadServices(services);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view, "Error loading services: " + e.getMessage());
        }
    }

    private void searchServices() {
        String query = view.getSearchField().getText().trim();

        try {
            List<Service> results;
            if (query.isEmpty()) {
                results = clientModel.getAdminStub().getAllServices();
            } else {
                results = clientModel.getAdminStub().searchServices(query);
            }

            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(view,
                        "No services match: " + query,
                        "Search Results",
                        JOptionPane.INFORMATION_MESSAGE);
            }
            view.loadServices(results);

        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Search failed: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sortServices() {
        int sortOption = view.getSortComboBox().getSelectedIndex();

        try {
            List<Service> services = clientModel.getAdminStub().getAllServices();

            // Sort based on selected option
            switch (sortOption) {
                case 0: // Service ID Ascending
                    services.sort(Comparator.comparingInt(Service::getServiceID));
                    break;

                case 1: // Service ID Descending
                    services.sort(Comparator.comparingInt(Service::getServiceID).reversed());
                    break;

                case 2: // Name Ascending
                    services.sort(Comparator.comparing(Service::getServiceName, String.CASE_INSENSITIVE_ORDER));
                    break;

                case 3: // Name Descending
                    services.sort(Comparator.comparing(Service::getServiceName, String.CASE_INSENSITIVE_ORDER).reversed());
                    break;

                case 4: // Category Ascending
                    services.sort(Comparator.comparing(Service::getCategoryName, String.CASE_INSENSITIVE_ORDER));
                    break;

                case 5: // Category Descending
                    services.sort(Comparator.comparing(Service::getCategoryName, String.CASE_INSENSITIVE_ORDER).reversed());
                    break;

                default:
                    break;
            }

            view.loadServices(services);

        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Error sorting services: " + e.getMessage(),
                    "Sort Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showCreateServiceDialog() {
        new AdminCreateServiceController(clientModel, this::loadServices);
    }
}