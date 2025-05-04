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

    public AdminCategoryMoreController(ClientModel clientModel, String serverIP, int categoryID) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.categoryID  = categoryID;
        // We need the category name for the window title:
        String categoryName = fetchCategoryName(categoryID);
        this.view = new AdminCategoryMoreView(categoryName);

        loadServices();
        initListeners();
    }

    private String fetchCategoryName(int id) {
        try {
            return clientModel.getAdminStub()
                    .getCategories()
                    .stream()
                    .filter(c -> c.getCategoryID() == id)
                    .map(c -> c.getCategoryName())
                    .findFirst()
                    .orElse("Category " + id);
        } catch (RemoteException e) {
            return "Category " + id;
        }
    }

    private void loadServices() {
        try {
            List<Service> services = clientModel.getAdminStub().getServicesByCategory(categoryID);
            List<Object[]> rows = services.stream()
                    .map(s -> new Object[]{
                            s.getServiceID(),
                            s.getServiceName(),
                            s.getLocation(),
                            s.getServiceStatus()
                    })
                    .collect(Collectors.toList());
            view.setServiceData(rows);

        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Error loading services:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initListeners() {
        view.getBackButton().addActionListener(e -> {
            view.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });
    }
}