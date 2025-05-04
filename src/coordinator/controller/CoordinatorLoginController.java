package coordinator.controller;

import connection.ClientModel;
import connection.RoleSelectionController;
import coordinator.interfaces.CoordinatorLogin;
import coordinator.model.Coordinators;
import coordinator.view.CoordinatorLoginView;

import javax.swing.*;

public class CoordinatorLoginController {
    private CoordinatorLogin coordinatorLogin;
    private ClientModel clientModel;
    private String serverIP;
    private CoordinatorLoginView coordinatorLoginView;

    public CoordinatorLoginController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordinatorLoginView = new CoordinatorLoginView();

        if (clientModel.connectToServer(serverIP)) {
            this.coordinatorLogin = clientModel.getCoordinatorLogin();
        } else {
            JOptionPane.showMessageDialog(null, "Server connection failed: " + serverIP);
        }

        coordinatorLoginView.getLoginButton().addActionListener(e -> {
            String email = coordinatorLoginView.getEmailField().getText().trim();
            if (email.equals("Coordinator Email") || email.isEmpty()) {
                JOptionPane.showMessageDialog(coordinatorLoginView, "Please enter your email.");
                return;
            }

            if (!email.toLowerCase().endsWith("@voluntally.ph")) {
                JLabel message = new JLabel("<html><div style='text-align: center;'>"
                        + "<b style='color: red; font-size: 14px;'>COORDINATOR PORTAL RESTRICTION</b><br><br>"
                        + "You are attempting to access the Coordinator Portal with:<br>"
                        + "<b>" + email + "</b><br><br>"
                        + "Please use your valid coordinator account.<br><br>" );

                JOptionPane.showMessageDialog(
                        coordinatorLoginView,
                        message,
                        "Unauthorized Access Attempt",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            String password = new String(coordinatorLoginView.passwordField.getPassword());
            if (password.equals("Password") || password.isEmpty()) {
                JOptionPane.showMessageDialog(coordinatorLoginView, "Please enter your password.");
                return;
            }

            try {
                Coordinators coordinator = coordinatorLogin.getCoordinatorByEmail(email);
                if (coordinator != null && coordinatorLogin.authenticate(email, password)) {
                    coordinatorLoginView.dispose();
                    CoordinatorServicesAssignedController c = new CoordinatorServicesAssignedController(clientModel, serverIP);
                    c.setCoordinator(coordinator);
                    c.setCoordEmail(email);
                } else {
                    JOptionPane.showMessageDialog(coordinatorLoginView, "Invalid credentials!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                coordinatorLoginView.dispose();
                JOptionPane.showMessageDialog(null, "Error connecting to server.");
            }
        });

        coordinatorLoginView.backButton.addActionListener(e -> {
            coordinatorLoginView.dispose();
            new RoleSelectionController(clientModel, serverIP);
        });
    }
}