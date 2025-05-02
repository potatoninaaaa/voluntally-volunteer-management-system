package coordinator.controller;

import connection.ClientModel;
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
            String email = coordinatorLoginView.getCoordinatorEmail().trim();
            if (email.equals("Coordinator Email") || email.isEmpty()) {
                JOptionPane.showMessageDialog(coordinatorLoginView, "Please enter your email.");
                return;
            }

//            if (!email.toLowerCase().endsWith("@voluntally.ph")) {
//                JLabel message = new JLabel("<html><div style='text-align: center;'>"
//                        + "This portal is strictly for COORDINATORS only. <br>"
//                        + "Please use your authorized account!");
//                JOptionPane.showMessageDialog(coordinatorLoginView, message, "Unauthorized Email", JOptionPane.WARNING_MESSAGE);
//            }

            String password = coordinatorLoginView.getPassword().trim();
            if (password.equals("Password") || password.isEmpty()) {
                JOptionPane.showMessageDialog(coordinatorLoginView, "Please enter your password.");
                return;
            }

            try {
                Coordinators coordinator = coordinatorLogin.getCoordinatorByEmail(email);
                if (coordinator != null && coordinatorLogin.authenticate(email, password)) {
                    coordinatorLoginView.dispose();
                    JOptionPane.showMessageDialog(coordinatorLoginView, "sumakses k jan b");
                    CoordinatorServicesAssignedController c = new CoordinatorServicesAssignedController(clientModel, serverIP);
                    c.setCoordEmail(email);
                    c.setCoordinator(coordinator);
                    //to declare maya... try ko muna login

                } else {
                    JOptionPane.showMessageDialog(coordinatorLoginView, "Invalid credentials!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            }catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        //TO ADD BACK BUTTON...
    }
}