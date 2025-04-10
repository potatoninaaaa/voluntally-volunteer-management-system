package controller;

import interfaces.Login;
import view.LoginView;

import javax.swing.*;

public class LoginController {
    private Login loginModel;
    private LoginView view;

    public LoginController(Login loginModel) {
        this.loginModel = loginModel;
        this.view = new LoginView();

        view.loginButton.addActionListener(e -> {
            String email = view.emailField.getText();
            String password = new String(view.passwordField.getPassword());

            try {
                if (loginModel.authenticate(email, password)) {
                    JOptionPane.showMessageDialog(null, "Login successful!");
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
            new VolunteerRegisterController();
        });
    }
}
