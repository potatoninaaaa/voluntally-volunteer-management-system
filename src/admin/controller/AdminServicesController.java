package admin.controller;

import admin.view.AdminServicesView;
import admin.model.Service;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;

public class AdminServicesController {
    private AdminServicesView view;
    private ClientModel clientModel;

    public AdminServicesController(ClientModel clientModel) {
        this.clientModel = clientModel;
        this.view = new AdminServicesView();

        setupEventListeners();
        loadServices();
    }

    private void setupEventListeners() {
        view.getCreateServiceBtn().addActionListener(e -> showCreateServiceDialog());
        view.getSearchBtn().addActionListener(e -> searchServices());
        view.getSortComboBox().addActionListener(e -> sortServices());
    }

    private void loadServices() {
        try {
            List<Service> services = clientModel.getAdminStub().getAllServices();
            view.loadServices(services);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view, "Error loading services");
        }
    }

    private void searchServices() {
        String query = view.getSearchField().getText();
        // Implement search logic
    }

    private void sortServices() {
        int sortOption = view.getSortComboBox().getSelectedIndex();
        // Implement sort logic
    }

    private void showCreateServiceDialog() {
        new AdminCreateServiceController(clientModel);
    }
}