package volunteer.controller;

import connection.RoleSelectionController;
import volunteer.interfaces.VolunteerLogin;
import connection.ClientModel;
import volunteer.model.Volunteer;
import volunteer.view.VolunteerLoginView;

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
            JOptionPane.showMessageDialog(null, "ayaw sumakses sa server:<< : " + serverIP);
        }

        view.loginButton.addActionListener(e -> {
            String contactInfo = view.emailField.getText().trim();
            if (contactInfo.equals("Email") || contactInfo.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter your email.");
                return;
            }

            String password = new String(view.passwordField.getPassword());
            if (contactInfo.equals("Password") || password.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter your password.");
                return;
            }

            try {
                Volunteer volunteer = loginModel.getVolunteerByEmail(contactInfo);
                if (volunteer != null && loginModel.authenticate(contactInfo, password)) {
                    view.dispose();
                    VolunteerDashboardController dashboardController = new VolunteerDashboardController(clientModel, serverIP);
                    dashboardController.setCurrentVolunteer(volunteer);
                    dashboardController.setEmail(contactInfo);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid credentials.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                view.dispose();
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
