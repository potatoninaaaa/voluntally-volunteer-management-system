package admin.controller;

import admin.interfaces.Admin;
import admin.view.AdminCategoryListView;
import admin.view.AdminCreateCategoryView;
import admin.view.AdminDashboardView;
import connection.ClientModel;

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

        //adminDashboardView.getSearchField().addActionListener(e -> searchService());
    }

    private void createService() {
        JOptionPane.showMessageDialog(adminDashboardView, "Create Service button clicked!");
        // TO DO:  AUDREY
    }

    private void createCategory() {
        adminDashboardView.dispose();
        new AdminCreateCategoryController(clientModel, serverIP);
    }

    private void showServices() {
        JOptionPane.showMessageDialog(adminDashboardView, "You are already in the Services!");
        // // TO DO:  JAS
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

    //TO IMPLEMENT THE SEARCH FUNCTION PROPERLY
    // TO DO:  AUDREY
//    private void searchService() {
//        String keyword = adminDashboardView.getSearchField().getText();
//        if (keyword.isEmpty()) {
//            JOptionPane.showMessageDialog(adminDashboardView, "Please enter a search term.");
//        } else {
//            JOptionPane.showMessageDialog(adminDashboardView, "Searching for: " + keyword);
//            // You would normally call a service/model class to search and update the table here
//            simulateSearchResults(keyword);
//        }
//    }
}