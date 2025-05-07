package admin.controller;

import admin.interfaces.Admin;
import admin.view.AdminCategoryListView;
import admin.view.AdminCreateCategoryView;
import admin.view.AdminDashboardView;
import connection.ClientModel;
import connection.RoleSelectionController;
import volunteer.controller.VolunteerLoginController;

import javax.swing.*;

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
        adminDashboardView.getLogoutButton().addActionListener(e -> {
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
        });
    }

    private void createService() {
        new AdminCreateServiceController(clientModel);
    }

    private void createCategory() {
        adminDashboardView.dispose();
        new AdminCreateCategoryController(clientModel, serverIP);
    }

    private void showServices() {
        adminDashboardView.dispose();
        new AdminServicesController(clientModel);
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
        String keyword = adminDashboardView.getSearchField().getText();
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(adminDashboardView, "Please enter a search term.");
        } else {
            JOptionPane.showMessageDialog(adminDashboardView, "Searching for: " + keyword);
            // You would normally call a service/model class to search and update the table here
            //simulateSearchResults(keyword);
        }
    }
}