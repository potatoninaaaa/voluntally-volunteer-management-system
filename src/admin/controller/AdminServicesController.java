package admin.controller;

import admin.model.Service;
import admin.model.ServiceImpl;
import admin.view.AdminServicesView;
import connection.ClientModel;
import connection.RoleSelectionController;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class AdminServicesController {
    private AdminServicesView view;
    private ClientModel clientModel;
    private String serverIP;
    private final ServiceImpl serviceDao;

    public AdminServicesController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.serviceDao = new ServiceImpl();
        this.view = new AdminServicesView(this);

        setupEventListeners();
        loadServices();
        setupNavigationButtons();
    }

    private void setupEventListeners() {
        view.getCreateServiceBtn().addActionListener(e -> showCreateServiceDialog());
        view.getSearchBtn().addActionListener(e -> searchServices());
        view.getSortComboBox().addActionListener(e -> sortServices());
        view.getLogoutBtn().addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    view,
                    "Are you sure you want to log out?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (choice == JOptionPane.YES_OPTION) {
                view.dispose();
                new RoleSelectionController(clientModel, serverIP);
            }
        });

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
            List<Service> services = serviceDao.getAllServices();
            view.loadServices(services);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view,
            "Error loading services: " + e.getMessage(),
                    "Load Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchServices() {
        String query = view.getSearchField().getText().trim().toLowerCase();

        try {
            // Fetch every service (with count & duration) and then filter by name
            List<Service> results = serviceDao.getAllServices().stream()
                    .filter(s -> query.isEmpty()
                            || s.getServiceName().toLowerCase().contains(query))
                    .collect(Collectors.toList());

            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(view,
                        "No services match: " + query,
                        "Search Results",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            view.loadServices(results);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view,
                    "Search failed: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sortServices() {
        int sortOption = view.getSortComboBox().getSelectedIndex();

        try {
            // Always grab the full list (with count & duration) before sorting
            List<Service> services = serviceDao.getAllServices();

            switch (sortOption) {
                case 0: // Service ID Ascending
                    services.sort(Comparator.comparingInt(Service::getServiceID));
                    break;
                case 1: // Service ID Descending
                    services.sort(Comparator.comparingInt(Service::getServiceID).reversed());
                    break;
                case 2: // Name Ascending
                    services.sort(Comparator.comparing(Service::getServiceName,
                            String.CASE_INSENSITIVE_ORDER));
                    break;
                case 3: // Name Descending
                    services.sort(Comparator.comparing(Service::getServiceName,
                            String.CASE_INSENSITIVE_ORDER).reversed());
                    break;
                case 4: // Category Ascending
                    services.sort(Comparator.comparing(Service::getCategoryName,
                            String.CASE_INSENSITIVE_ORDER));
                    break;
                case 5: // Category Descending
                    services.sort(Comparator.comparing(Service::getCategoryName,
                            String.CASE_INSENSITIVE_ORDER).reversed());
                    break;
                default:
                    break;
            }
            view.loadServices(services);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view,
                    "Error sorting services: " + e.getMessage(),
                    "Sort Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void showCreateServiceDialog() {
        new AdminCreateServiceController(clientModel, serverIP, this::loadServices);
    }

    public void openServiceAction(int serviceId) {
        view.dispose();
        new AdminServicesActionController(clientModel, serverIP, serviceId);
    }
}