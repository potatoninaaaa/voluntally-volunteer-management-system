package admin.controller;

import admin.model.Service;
import admin.model.Category;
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
            ClientModel clientModel, String serverIP, int categoryID) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.categoryID = categoryID;
        Category cat = fetchCategory(categoryID);
        this.view = new AdminCategoryMoreView(cat.getCategoryName(), cat.getCategoryID(), cat.getDescription());

        loadServices();
        initListeners();
    }

    private Category fetchCategory(int id) {
        try {
            return clientModel.getAdminStub().getCategories().stream()
                    .filter(c -> c.getCategoryID() == id)
                    .findFirst().orElse(new Category(id, "Category " + id, ""));
        } catch (Exception e) {
            return new Category(id, "Category " + id, "");
        }
    }

    private void loadServices() {
        try {
            List<Service> svcs = clientModel.getAdminStub().getServicesByCategory(categoryID);
            List<Object[]> rows = svcs.stream()
                    .map(s -> new Object[] {
                            s.getServiceID(),
                            s.getServiceName(),
                            s.getLocation(),
                            s.getServiceStatus()
                    }).collect(Collectors.toList());
            view.setServiceData(rows);

        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(
                    view, "Error loading services:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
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
        view.getBackButton().addActionListener(e -> {
            view.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });
    }
}
