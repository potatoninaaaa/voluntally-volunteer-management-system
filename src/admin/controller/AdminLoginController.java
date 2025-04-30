package admin.controller;

import admin.interfaces.AdminLogin;
import admin.view.AdminLoginView;
import connection.ClientModel;
import connection.RoleSelectionController;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminLoginController {
    private AdminLogin adminLogin;
    private ClientModel clientModel;
    private AdminLoginView adminLoginView;
    private String serverIP;

    public AdminLoginController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.adminLoginView = new AdminLoginView();

        if (clientModel.connectToServer(serverIP)) {
            this.adminLogin = clientModel.getAdminLogin();
        } else {
            JOptionPane.showMessageDialog(null, "Server connection failed: " + serverIP);
        }

        adminLoginView.loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = adminLoginView.emailField.getText().trim();
                if (email.equals("Email") || email.isEmpty()) {
                    JOptionPane.showMessageDialog(adminLoginView, "Please enter your email.");
                    return;
                }

                if (!email.toLowerCase().endsWith("@voluntally.ph")) {
                    JLabel message = new JLabel("<html><div style='text-align: center;'>"
                    + "This portal is strictly for admin only. <br>"
                    + "Please use your authorized account!");
                    JOptionPane.showMessageDialog(adminLoginView, message, "Unauthorized Email", JOptionPane.WARNING_MESSAGE);
                }

                String password = new String(adminLoginView.passwordField.getPassword()).trim();
                if (password.equals("Password") || password.isEmpty()) {
                    JOptionPane.showMessageDialog(adminLoginView, "Please enter your password.");
                    return;
                }
                try {
                    if (adminLogin.login(email, password)) {
                        adminLoginView.dispose();
                        new AdminDashboardController(clientModel, serverIP);
                    } else {
                        JOptionPane.showMessageDialog(adminLoginView, "Invalid credentials!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(adminLoginView, "Error connecting to server:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });
        adminLoginView.backButton.addActionListener(e -> {
            adminLoginView.dispose();
            new RoleSelectionController(clientModel, serverIP);
        });
    }
}
