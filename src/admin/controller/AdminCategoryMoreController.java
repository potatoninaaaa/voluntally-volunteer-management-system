package admin.controller;

import admin.model.Service;
import admin.view.AdminCategoryMoreView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;
import java.util.stream.Collectors;

public class AdminCategoryMoreController {
    private final ClientModel clientModel;
    private final String serverIP;
    private final AdminCategoryMoreView view;
    private final int categoryID;

    public AdminCategoryMoreController(
            ClientModel clientModel, String serverIP, int categoryID
    ) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.categoryID = categoryID;
        String name = fetchCategoryName(categoryID);
        this.view = new AdminCategoryMoreView(name);

        loadServices();
        initListeners();
    }

    private String fetchCategoryName(int id) {
        try {
            return clientModel.getAdminStub().getCategories().stream()
                    .filter(c -> c.getCategoryID() == id)
                    .map(c -> c.getCategoryName())
                    .findFirst().orElse("Category " + id);
        } catch (Exception e) {
            return "Category " + id;
        }
    }

    private void loadServices() {
        try {
            List<Service> svcs =
                    clientModel.getAdminStub().getServicesByCategory(categoryID);
            List<Object[]> rows = svcs.stream()
                    .map(s -> new Object[]{
                            s.getServiceID(),
                            s.getServiceName(),
                            s.getLocation(),
                            s.getServiceStatus()
                    }).collect(Collectors.toList());
            view.setServiceData(rows);

        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(
                    view, "Error loading services:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void initListeners() {
        view.getServicesButton().addActionListener(e -> {
            view.dispose();
            new AdminDashboardController(clientModel, serverIP);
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
}
