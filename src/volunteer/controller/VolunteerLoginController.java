package volunteer.controller;

import connection.RoleSelectionController;
import volunteer.interfaces.VolunteerLogin;
import connection.ClientModel;
import volunteer.model.Volunteer;
import volunteer.view.VolunteerLoginView;

import javax.swing.*;
import java.awt.*;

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
            JOptionPane.showMessageDialog(null, "Server Failed: " + serverIP);
        }

        view.loginButton.addActionListener(e -> {
            String contactInfo = view.emailField.getText().trim();
            if (contactInfo.equals("Volunteer Email") || contactInfo.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter your email.");
                return;
            }
            if (contactInfo.equalsIgnoreCase("admin@voluntally.ph")) {
                JLabel message = new JLabel("<html><div style='text-align: center;'>"
                        + "<b style='color: red; font-size: 14px;'>VOLUNTEER PORTAL RESTRICTION</b><br><br>"
                        + "You are attempting to access the Volunteer Portal with:<br>"
                        + "<b>" + contactInfo + "</b><br><br>"
                        + "This system is strictly for <b>VOLUNTEERS ONLY</b>.<br><br>" );

                JOptionPane.showMessageDialog(
                        view,
                        message,
                        "Unauthorized Access Attempt",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            if (contactInfo.toLowerCase().endsWith("@voluntally.ph")) {
                JLabel message = new JLabel("<html><div style='text-align: center;'>"
                        + "<b style='color: red; font-size: 14px;'>VOLUNTEER PORTAL RESTRICTION</b><br><br>"
                        + "You are attempting to access the Volunteer Portal with:<br>"
                        + "<b>" + contactInfo + "</b><br><br>"
                        + "This system is strictly for <b>VOLUNTEERS ONLY</b>.<br><br>" );

                JOptionPane.showMessageDialog(
                        view,
                        message,
                        "Unauthorized Access Attempt",
                        JOptionPane.WARNING_MESSAGE
                );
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

        view.forgotPasswordButton.addActionListener(e -> showEmailInputDialog());
    }

    private void showEmailInputDialog() {
        JDialog emailDialog = new JDialog(view, "Reset Password", true);
        emailDialog.setSize(400, 220);
        emailDialog.setLayout(null);
        emailDialog.setLocationRelativeTo(view);
        emailDialog.getContentPane().setBackground(Color.WHITE);
        emailDialog.setResizable(false);

        JLabel title = new JLabel("Enter Your Registered Email");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(new Color(47, 97, 57));
        title.setBounds(60, 20, 300, 30);
        emailDialog.add(title);

        JTextField emailField = new JTextField();
        emailField.setBounds(50, 70, 280, 30);
        emailDialog.add(emailField);

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(50, 120, 120, 35);
        submitButton.setBackground(new Color(78, 121, 88));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusPainted(false);
        emailDialog.add(submitButton);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(210, 120, 120, 35);
        cancelButton.setBackground(Color.WHITE);
        cancelButton.setForeground(new Color(47, 97, 57));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createLineBorder(new Color(47, 97, 57)));
        emailDialog.add(cancelButton);

        submitButton.addActionListener(e -> {
            String email = emailField.getText().trim();
            if (email.isEmpty()) {
                JOptionPane.showMessageDialog(emailDialog, "Email is required.");
                return;
            }

            try {
                Volunteer volunteer = loginModel.getVolunteerByEmail(email);
                if (volunteer != null) {
                    emailDialog.dispose();
                    showResetPasswordDialog(email);
                } else {
                    // Updated the error dialog to match the rest of the styling
                    JDialog errorDialog = new JDialog(emailDialog, "Error", true);
                    errorDialog.setSize(400, 150);
                    errorDialog.setLayout(null);
                    errorDialog.setLocationRelativeTo(emailDialog);
                    errorDialog.getContentPane().setBackground(Color.WHITE);
                    errorDialog.setResizable(false);

                    JLabel errorMessage = new JLabel("No account found for this email.");
                    errorMessage.setFont(new Font("SansSerif", Font.PLAIN, 14));
                    errorMessage.setForeground(new Color(0, 0, 0, 255));

                    Dimension dialogSize = errorDialog.getSize();
                    Dimension labelSize = errorMessage.getPreferredSize();

                    int labelWidth = Math.max(labelSize.width, 300); // Ensure label is wide enough
                    int labelHeight = labelSize.height; // Keep original height

                    int x = (dialogSize.width - labelWidth) / 2;
                    int y = (dialogSize.height - labelHeight) / 4; // Adjust Y position as needed

                    errorMessage.setBounds(x, y, labelWidth, labelHeight);
                    errorDialog.add(errorMessage);

                    JButton okButton = new JButton("OK");
                    okButton.setBounds(150, 70, 100, 35);
                    okButton.setBackground(new Color(78, 121, 88));
                    okButton.setForeground(Color.WHITE);
                    okButton.setFocusPainted(false);
                    errorDialog.add(okButton);

                    okButton.addActionListener(e1 -> errorDialog.dispose());

                    errorDialog.setVisible(true);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                // Updated the error dialog for exceptions as well
                JDialog errorDialog = new JDialog(emailDialog, "Error", true);
                errorDialog.setSize(400, 150);
                errorDialog.setLayout(null);
                errorDialog.setLocationRelativeTo(emailDialog);
                errorDialog.getContentPane().setBackground(Color.WHITE);
                errorDialog.setResizable(false);

                JLabel errorMessage = new JLabel("Error during password lookup.");
                errorMessage.setFont(new Font("SansSerif", Font.PLAIN, 14));
                errorMessage.setForeground(new Color(255, 0, 0));
                errorMessage.setBounds(50, 30, 300, 30);
                errorDialog.add(errorMessage);

                JButton okButton = new JButton("OK");
                okButton.setBounds(150, 70, 100, 35);
                okButton.setBackground(new Color(78, 121, 88));
                okButton.setForeground(Color.WHITE);
                okButton.setFocusPainted(false);
                errorDialog.add(okButton);

                okButton.addActionListener(e1 -> errorDialog.dispose());

                errorDialog.setVisible(true);
            }
        });

        cancelButton.addActionListener(e -> emailDialog.dispose());

        emailDialog.setVisible(true);
    }

    private void showResetPasswordDialog(String email) {
        JDialog dialog = new JDialog(view, "Reset Password", true);
        dialog.setSize(400, 350);
        dialog.setLayout(null);
        dialog.setLocationRelativeTo(view);
        dialog.getContentPane().setBackground(Color.WHITE);
        dialog.setResizable(false);

        JLabel title = new JLabel("Reset Your Password");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(47, 97, 57));
        title.setBounds(100, 20, 250, 30);
        dialog.add(title);

        JLabel newPassLabel = new JLabel("New Password:");
        newPassLabel.setBounds(50, 70, 120, 25);
        newPassLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        dialog.add(newPassLabel);

        JPasswordField newPassField = new JPasswordField();
        newPassField.setBounds(50, 100, 280, 30);
        dialog.add(newPassField);

        JLabel confirmPassLabel = new JLabel("Confirm Password:");
        confirmPassLabel.setBounds(50, 140, 150, 25);
        confirmPassLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        dialog.add(confirmPassLabel);

        JPasswordField confirmPassField = new JPasswordField();
        confirmPassField.setBounds(50, 170, 280, 30);
        dialog.add(confirmPassField);

        JCheckBox showPasswordCheckbox = new JCheckBox("Show Password");
        showPasswordCheckbox.setFont(new Font("SansSerif", Font.PLAIN, 12));
        showPasswordCheckbox.setBackground(Color.WHITE);
        showPasswordCheckbox.setBounds(50, 210, 150, 20);
        dialog.add(showPasswordCheckbox);

        showPasswordCheckbox.addActionListener(e -> {
            char echo = showPasswordCheckbox.isSelected() ? (char) 0 : '•';
            newPassField.setEchoChar(echo);
            confirmPassField.setEchoChar(echo);
        });

        JButton confirmButton = new JButton("Confirm");
        confirmButton.setBounds(50, 250, 120, 35);
        confirmButton.setBackground(new Color(78, 121, 88));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFocusPainted(false);
        dialog.add(confirmButton);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(210, 250, 120, 35);
        cancelButton.setFocusPainted(false);
        cancelButton.setBackground(Color.WHITE);
        cancelButton.setForeground(new Color(47, 97, 57));
        cancelButton.setBorder(BorderFactory.createLineBorder(new Color(47, 97, 57)));
        dialog.add(cancelButton);

        confirmButton.addActionListener(e -> {
            String newPassword = new String(newPassField.getPassword());
            String confirmPassword = new String(confirmPassField.getPassword());

            if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Password fields cannot be empty.");
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(dialog, "Passwords do not match.");
                return;
            }

            try {
                boolean updated = loginModel.updateVolunteerPassword(email.trim(), newPassword);
                if (updated) {
                    JOptionPane.showMessageDialog(dialog, "Password successfully reset.");
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to update password.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(dialog, "Error updating password.");
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
}