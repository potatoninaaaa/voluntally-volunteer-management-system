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
    private final Admin adminInterface;
    private final ClientModel clientModel;
    private final String serverIP;
    private final AdminCreateBeneficiaryView view;
    private final Runnable onSuccess;      // <-- reload callback

    public AdminCreateBeneficiaryController(ClientModel clientModel,
                                            String serverIP,
                                            int serviceId,
                                            Runnable onSuccess) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.serviceId   = serviceId;
        this.onSuccess   = onSuccess;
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
                        onSuccess.run();    // <-- refresh the edit view
                        view.dispose();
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

        view.getBackButton().addActionListener(e -> view.dispose());
    }
}