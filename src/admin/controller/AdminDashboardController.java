package admin.controller;

import admin.model.Service;
import admin.interfaces.Admin;
import admin.view.AdminDashboardView;
import connection.ClientModel;
import connection.RoleSelectionController;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;
import java.util.ArrayList;

public class AdminDashboardController {
    private Admin adminInterface;
    private ClientModel clientModel;
    private AdminDashboardView adminDashboardView;
    private String serverIP;

    public AdminDashboardController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.adminDashboardView = new AdminDashboardView();

        if (clientModel.connectToServer(serverIP)) {
            this.adminInterface = clientModel.getAdminStub();
        } else {
            JOptionPane.showMessageDialog(null, "Server connection failed: " + serverIP);
        }

        initController();
        loadServices();
    }

    private void initController() {
        adminDashboardView.getCreateServiceBtn().addActionListener(e -> createService());
        adminDashboardView.getCreateCategoryBtn().addActionListener(e -> createCategory());
        adminDashboardView.getServicesButton().addActionListener(e -> showServices());
        adminDashboardView.getVolunteersButton().addActionListener(e -> showVolunteers());
        adminDashboardView.getCoordinatorsButton().addActionListener(e -> showCoordinators());
        adminDashboardView.getCategoryButton().addActionListener(e -> showCategories());
        adminDashboardView.getReportButton().addActionListener(e -> showReports());
        adminDashboardView.getSearchField().addActionListener(e -> searchServices());
        adminDashboardView.getLogoutButton().addActionListener(e -> logout());
    }

    private void loadServices() {
        try {
            List<Service> services = clientModel.getAdminStub().getAllServices();
            List<Object[]> serviceData = convertServicesToObjectArrays(services);
            adminDashboardView.setServiceData(serviceData);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(adminDashboardView,
                    "Error loading services: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void createService() {
        adminDashboardView.dispose();
        new AdminCreateServiceController(clientModel);
    }

    private void createCategory() {
        adminDashboardView.dispose();
        new AdminCreateCategoryController(clientModel, serverIP);
    }

    private void showServices() {
        adminDashboardView.dispose();
        new AdminServicesController(clientModel, serverIP);
    }

    private void showVolunteers() {
        adminDashboardView.dispose();
        new AdminVolunteersController(clientModel, serverIP);
    }

    private void showCoordinators() {
        adminDashboardView.dispose();
        new AdminCoordinatorsController(clientModel, serverIP);
    }

    private void showCategories() {
        adminDashboardView.dispose();
        new AdminCategoryListController(clientModel, serverIP);
    }

    private void showReports() {
        adminDashboardView.dispose();
        new AdminCompletionReportController(clientModel, serverIP);
    }

    private void searchServices() {
        String keyword = adminDashboardView.getSearchField().getText().trim();

        try {
            if (keyword.isEmpty()) {
                loadServices(); // Reload all services if search is empty
            } else {
                List<Service> results = clientModel.getAdminStub().searchServices(keyword);
                if (results.isEmpty()) {
                    JOptionPane.showMessageDialog(adminDashboardView,
                            "No services found matching: " + keyword,
                            "Search Results",
                            JOptionPane.INFORMATION_MESSAGE);
                }
                List<Object[]> serviceData = convertServicesToObjectArrays(results);
                adminDashboardView.setServiceData(serviceData);
            }
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(adminDashboardView,
                    "Search failed: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private List<Object[]> convertServicesToObjectArrays(List<Service> services) {
        List<Object[]> serviceData = new ArrayList<>();
        for (Service service : services) {
            Object[] row = {
                    service.getServiceID(),
                    service.getServiceName(),
                    service.getVolunteerCount(),
                    service.getServiceDuration(),
                    service.getServiceStatus(),
                    "Manage"
            };
            serviceData.add(row);
        }
        return serviceData;
    }

    private void logout() {
        int choice = JOptionPane.showConfirmDialog(
                adminDashboardView,
                "Are you sure you want to log out?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            adminDashboardView.dispose();
            new RoleSelectionController(clientModel, serverIP);
        }
    }
}