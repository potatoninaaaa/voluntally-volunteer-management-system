package admin.controller;

import admin.model.Service;
import admin.view.AdminServicesView;
import connection.ClientModel;
import connection.RoleSelectionController;

import javax.swing.*;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AdminServicesController {
    private final AdminServicesView view;
    private final ClientModel clientModel;
    private final String serverIP;

    public AdminServicesController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.view        = new AdminServicesView(this);

        setupEventListeners();
        loadServices();
        setupNavigationButtons();
    }

    private void setupEventListeners() {
        view.getCreateServiceBtn().addActionListener(e -> showCreateServiceDialog());
        view.getSearchBtn().    addActionListener(e -> searchServices());
        view.getSortComboBox(). addActionListener(e -> sortServices());
        view.getLogoutBtn().    addActionListener(e -> {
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
        view.getServicesButton().addActionListener(e ->
                JOptionPane.showMessageDialog(view,
                        "You are already on the Services page",
                        "Navigation", JOptionPane.INFORMATION_MESSAGE));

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
            List<Service> svcs = clientModel.getServiceStub().getAllServices();
            for (Service s : svcs) {
                s.setVolunteerCount(
                        clientModel.getServiceStub().getVolunteerCount(s.getServiceID()));
                s.setServiceDuration(
                        clientModel.getServiceStub().getServiceDuration(s.getServiceID()));
            }
            view.loadServices(svcs);

        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Error loading services: " + e.getMessage(),
                    "Load Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void searchServices() {
        String query = view.getSearchField().getText().trim().toLowerCase();
        try {
            List<Service> all = clientModel.getAdminStub().getAllServices();
            List<Service> results = all.stream()
                    .filter(s -> query.isEmpty()
                            || s.getServiceName().toLowerCase().contains(query))
                    .collect(Collectors.toList());

            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(view,
                        "No services match: " + query,
                        "Search Results", JOptionPane.INFORMATION_MESSAGE);
            }
            view.loadServices(results);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Search failed: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sortServices() {
        int opt = view.getSortComboBox().getSelectedIndex();
        try {
            List<Service> services = clientModel.getAdminStub().getAllServices();
            switch (opt) {
                case 0 -> services.sort(Comparator.comparingInt(Service::getServiceID));
                case 1 -> services.sort(Comparator.comparingInt(Service::getServiceID).reversed());
                case 2 -> services.sort(Comparator.comparing(Service::getServiceName, String.CASE_INSENSITIVE_ORDER));
                case 3 -> services.sort(Comparator.comparing(Service::getServiceName, String.CASE_INSENSITIVE_ORDER).reversed());
                case 4 -> services.sort(Comparator.comparing(Service::getCategoryName, String.CASE_INSENSITIVE_ORDER));
                case 5 -> services.sort(Comparator.comparing(Service::getCategoryName, String.CASE_INSENSITIVE_ORDER).reversed());
            }
            view.loadServices(services);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Error sorting services: " + e.getMessage(),
                    "Sort Error", JOptionPane.ERROR_MESSAGE);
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