package controller;

import interfaces.Login;
import interfaces.Volunteers;
import view.VolunteerRegisterView;

import javax.swing.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class VolunteerRegisterController {
    private Login loginStub;
    private final VolunteerRegisterView view;

    public VolunteerRegisterController() {
        view = new VolunteerRegisterView();

        view.joinButton.addActionListener(e -> {
            try {
                Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                Volunteers stub = (Volunteers) registry.lookup("voluntally");

                loginStub = (Login) registry.lookup("Login");

                // Collect input
                String name = view.nameField.getText().trim();
                String contact = view.contactField.getText().trim();
                String ageText = view.ageField.getText().trim();
                String gender = view.genderField.getText().trim();
                String address = view.addressField.getText().trim();
                String password = new String(view.passwordField.getPassword());

                // Basic validation
                if (name.isEmpty() || contact.isEmpty() || ageText.isEmpty() || gender.isEmpty() || address.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(view, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int age = Integer.parseInt(ageText);

                // RMI call
                boolean isRegistered = stub.registerVolunteer(name, contact, age, gender, address, password);

                if (isRegistered) {
                    JOptionPane.showMessageDialog(view, "Registration successful! You can now login.");
                    view.dispose();
                    new LoginController(loginStub);  // Redirect to login
                } else {
                    JOptionPane.showMessageDialog(view, "Registration failed. Name might already be used.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view, "Invalid age. Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
            }
        });

        view.alreadyVolunteerButton.addActionListener(e -> {
            view.dispose();
            new LoginController(loginStub);
        });
    }
}
