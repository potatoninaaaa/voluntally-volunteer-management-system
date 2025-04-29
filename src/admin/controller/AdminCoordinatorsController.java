package admin.controller;

import admin.interfaces.Admin;
import admin.model.Coordinators;
import admin.view.AdminCoordinatorsView;
import connection.ClientModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;
import java.util.List;

public class AdminCoordinatorsController {
    private Admin adminInterface;
    private ClientModel clientModel;
    private String serverIP;
    private AdminCoordinatorsView adminCoordinatorsView;

    public AdminCoordinatorsController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.adminCoordinatorsView = new AdminCoordinatorsView();

        if (clientModel.connectToServer(serverIP)) {
            this.adminInterface = clientModel.getAdminStub();
        } else {
            JOptionPane.showMessageDialog(null, "Server connection failed: " + serverIP);
        }

        try {
            List<Coordinators> coordinatorsList = adminInterface.getCoordinators();
            adminCoordinatorsView.loadCoordinators(coordinatorsList);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        initController();
    }

    private void initController() {

        //TO BE IMPLEMENTED PROPERLY --> nina
        adminCoordinatorsView.getSearchBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String keyword = adminCoordinatorsView.getSearchField().getText().trim().toLowerCase();
                DefaultTableModel model = adminCoordinatorsView.getTableModel();
                JTable table = adminCoordinatorsView.getCoordinatorTable();

                if (keyword.isEmpty()) {
                    JOptionPane.showMessageDialog(adminCoordinatorsView, "Please enter a keyword to search.", "Search", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                for (int row = 0; row < model.getRowCount(); row++) {
                    boolean matchFound = false;
                    for (int col = 0; col < model.getColumnCount(); col++) {
                        Object value = model.getValueAt(row, col);
                        if (value != null && value.toString().toLowerCase().contains(keyword)) {
                            matchFound = true;
                            break;
                        }
                    }

                    if (matchFound) {
                        table.addRowSelectionInterval(row, row);
                    } else {
                        table.removeRowSelectionInterval(row, row);
                    }
                }
            }
        });

        adminCoordinatorsView.getAddCoordinatorBtn().addActionListener(e -> {
            JOptionPane.showMessageDialog(adminCoordinatorsView, "go zeus");
            // TO BE IMPLEMENTED BY ZEUS
        });

        adminCoordinatorsView.getServicesButton().addActionListener(e -> {
            adminCoordinatorsView.dispose();
            new AdminDashboardController(clientModel, serverIP);
        });

        adminCoordinatorsView.getCoordinatorsButton().addActionListener(e -> {
            JOptionPane.showMessageDialog(adminCoordinatorsView, "You are already in the Coordinators!");
        });

        adminCoordinatorsView.getCategoryButton().addActionListener(e -> {
            JOptionPane.showMessageDialog(adminCoordinatorsView, "to be implemented soon..");
        });

        adminCoordinatorsView.getVolunteersButton().addActionListener(e -> {
            JOptionPane.showMessageDialog(adminCoordinatorsView, "to be implemented soon..");
        });
    }
}
