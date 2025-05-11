package admin.controller;

import admin.interfaces.Admin;
import admin.view.AdminCreateBeneficiaryView;
import connection.ClientModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;

public class AdminCreateBeneficiaryController {
    private final int serviceId;
    private Admin adminInterface;
    private ClientModel clientModel;
    private String serverIP;
    private AdminCreateBeneficiaryView view;

    public AdminCreateBeneficiaryController(ClientModel clientModel,
                                            String serverIP,
                                            int serviceId) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.serviceId   = serviceId;
        this.view        = new AdminCreateBeneficiaryView();
        clientModel.connectToServer(serverIP);
        this.adminInterface = clientModel.getAdminStub();
        initController();
    }

    private void initController() {
        view.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = view.getBeneficiaryName();
                String type = view.getBeneficiaryType();

                if (name.isEmpty() || type.isEmpty()) {
                    JOptionPane.showMessageDialog(view, "Please fill in all fields.", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    boolean success = adminInterface.createBeneficiary(serviceId, name, type);
                    if (success) {
                        JOptionPane.showMessageDialog(view, "Beneficiary added successfully.",
                                "Success", JOptionPane.INFORMATION_MESSAGE);
                        view.clearFields();
                    } else {
                        JOptionPane.showMessageDialog(view,
                                "Beneficiary name already exists. Please use a different name.", "Duplicate Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (RemoteException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(view,
                            "An error occurred while adding the beneficiary: " + ex.getMessage(), "Server Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        view.getBackButton().addActionListener(e -> {
            view.dispose();
        });
    }

    private void onAdd(ActionEvent e) {
        String name = view.getBeneficiaryName();
        String type = view.getBeneficiaryType();
        if (name.isBlank() || type.isBlank()) {
            JOptionPane.showMessageDialog(view,
                    "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            boolean success = adminInterface.createBeneficiary(serviceId, name, type);
            if (success) {
                JOptionPane.showMessageDialog(view,
                        "Beneficiary added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                view.clearFields();
            } else {
                JOptionPane.showMessageDialog(view,
                        "That beneficiary already exists for this service.", "Duplicate Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (RemoteException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Error adding beneficiary: " + ex.getMessage(), "Server Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}