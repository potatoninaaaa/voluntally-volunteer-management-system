package admin.controller;

import admin.view.AdminDashboardView;
import connection.ClientModel;

import javax.swing.*;

public class AdminDashboardController {
   // private Admin adminInterface; // to do...
    private ClientModel clientModel;
    private AdminDashboardView adminDashboardView;
    private String serverIP;

//    public AdminDashboardController(ClientModel clientModel, String serverIP) {
//        this.clientModel = clientModel;
//        this.serverIP = serverIP;
//        this.adminDashboardView = new AdminDashboardView();

//        if (clientModel.connectToServer(serverIP)) {
//            this.adminInterface = clientModel.getAdmin(); // to do...
//        } else {
//            JOptionPane.showMessageDialog(null, "Server connection failed: " + serverIP);
//        }

       // initController();
//    }


    public AdminDashboardController() {
        this.adminDashboardView = new AdminDashboardView();

        initController();
    }


    private void initController() {
        adminDashboardView.getCreateServiceBtn().addActionListener(e -> createService());
        adminDashboardView.getCreateCategoryBtn().addActionListener(e -> createCategory());

        adminDashboardView.getServicesButton().addActionListener(e -> showServices());
        adminDashboardView.getVolunteersButton().addActionListener(e -> showVolunteers());
        adminDashboardView.getCoordinatorsButton().addActionListener(e -> showCoordinators());
        adminDashboardView.getCategoryButton().addActionListener(e -> showCategories());

        //adminDashboardView.getSearchField().addActionListener(e -> searchService());
    }

    private void createService() {
        JOptionPane.showMessageDialog(adminDashboardView, "Create Service button clicked!");
        // TO DO:  AUDREY
    }

    private void createCategory() {
        JOptionPane.showMessageDialog(adminDashboardView, "Create Category button clicked!");
        // TO DO:  NINA
    }

    private void showServices() {
        JOptionPane.showMessageDialog(adminDashboardView, "Navigating to Services!");
        // // TO DO:  JAS
    }

    private void showVolunteers() {
        JOptionPane.showMessageDialog(adminDashboardView, "Navigating to Volunteers!");
        // // TO DO:  HANNAH
    }

    private void showCoordinators() {
        JOptionPane.showMessageDialog(adminDashboardView, "Navigating to Coordinators!");
        // TO DO: NINA
    }

    private void showCategories() {
        JOptionPane.showMessageDialog(adminDashboardView, "Navigating to Categories!");
        // TO DO:  ARVIN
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
    // fortesting to be remove pag oks na 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AdminDashboardController();
        });
    }
}