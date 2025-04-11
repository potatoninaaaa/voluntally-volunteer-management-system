package controller;

import interfaces.Login;
import model.ClientModel;
import model.ServerModel;
import view.LoginView;

import javax.swing.*;

public class LoginController {
    private Login loginModel;
    private ClientModel clientModel;
    private LoginView view;
    private String serverIP;

    public LoginController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.view = new LoginView();

        view.loginButton.addActionListener(e -> {
            String email = view.emailField.getText();
            String password = new String(view.passwordField.getPassword());

            try {
                if (loginModel.authenticate(email, password)) {
                    JOptionPane.showMessageDialog(null, "Login successful!");
                    //insert new volunteer ui here : to do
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
            new VolunteerRegisterController(serverIP);  // Pass IP correctly
        });
    }
}
