package volunteer.controller;

import volunteer.interfaces.Volunteers;
import connection.ClientModel;
import volunteer.view.VolunteerRegisterView;

import javax.swing.*;

import static java.awt.SystemColor.text;

public class VolunteerRegisterController {
    private final VolunteerRegisterView view;
    private final ClientModel clientModel;

    public VolunteerRegisterController(String serverIP) {
        view = new VolunteerRegisterView();
        clientModel = new ClientModel();

        // Ensure serverIP is valid before attempting to connect
        if (serverIP == null || serverIP.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Server IP is invalid.", "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Try to connect to the server using the provided IP
        boolean connected = clientModel.connectToServer(serverIP);
        if (!connected) {
            JOptionPane.showMessageDialog(view, "Cannot connect to server at IP: " + serverIP, "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        view.joinButton.addActionListener(e -> {
            try {
                Volunteers stub = clientModel.getVolunteersStub();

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

                //age validation
                int age = Integer.parseInt(ageText);
                if (age < 18) {
                    JOptionPane.showMessageDialog(view, "Age must be 18 above.");
                    return;
                }
                if (age > 60) {
                    JOptionPane.showMessageDialog(view, "Age must be 60 below.");
                    return;
                }

                //gender validation
                gender = gender.trim();
                if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Other")) {
                    JOptionPane.showMessageDialog(view, "Gender must be Male, Female, or Other.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                gender = capitalizeFirstLetter(gender);

                boolean isRegistered = stub.registerVolunteer(name, contact, age, gender, address, password);

                if (isRegistered) {
                    JOptionPane.showMessageDialog(view, "Registration successful! You can now login.");
                    view.dispose();
                    new VolunteerLoginController(clientModel, serverIP);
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
            new VolunteerLoginController(clientModel, serverIP);
        });
    }

    private String capitalizeFirstLetter(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
    }
}