package controller;

import interfaces.VolunteerLogin;
import model.ClientModel;
import view.VolunteerDashboardView;
import view.VolunteerLoginView;

import javax.swing.*;

public class VolunteerLoginController {
    private VolunteerLogin loginModel;
    private ClientModel clientModel;
    private VolunteerLoginView view;
    private String serverIP;

    public VolunteerLoginController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.view = new VolunteerLoginView();

        if (clientModel.connectToServer(serverIP)) {
            this.loginModel = clientModel.getLoginStub();
        } else {
            JOptionPane.showMessageDialog(null, "ayaw sumakses sa server nnmn:<< : " + serverIP);
        }

        view.loginButton.addActionListener(e -> {
            String email = view.emailField.getText();
            String password = new String(view.passwordField.getPassword());

            try {
                if (loginModel.authenticate(email, password)) {
//                    JOptionPane.showMessageDialog(null, "Login successful!");
                    view.dispose();
                    new VolunteerDashboardController(clientModel, serverIP);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid credentials.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error connecting to server.");
            }
        });

        view.registerButton.addActionListener(e -> {
            view.dispose();
            new VolunteerRegisterController(serverIP);
        });

        view.backButton.addActionListener(e -> {
            view.dispose();
            new RoleSelectionController(clientModel, serverIP);
        });

    }
}
