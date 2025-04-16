package controller;

import interfaces.VolunteerLogin;
import interfaces.Volunteers;
import model.ClientModel;
import model.Volunteer;
import view.ManageVolunteerView;

import javax.swing.*;

public class ManageVolunteerController {
    private ClientModel clientModel;
    private VolunteerLogin loginModel;
    private String serverIP;
    private Volunteer currentVolunteer;
    private Volunteers volunteerModel;
    private ManageVolunteerView manageVolunteerView;
    private String email;

    public ManageVolunteerController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.loginModel = clientModel.getLoginStub();
        this.volunteerModel = clientModel.getVolunteersStub();
    }

    public void initialize() {
        try {
            currentVolunteer = loginModel.getVolunteerByEmail(email);
            if (currentVolunteer == null) {
                JOptionPane.showMessageDialog(null, "Volunteer not found.");
                return;
            }

            manageVolunteerView = new ManageVolunteerView(currentVolunteer);
            registerEventHandlers();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading volunteer data.");
        }
    }


    private void registerEventHandlers() {
        manageVolunteerView.getBtnSaveChanges().addActionListener(e -> {
            try {
                currentVolunteer.setAge(Integer.parseInt(manageVolunteerView.getAge()));
                currentVolunteer.setGender(manageVolunteerView.getGender());
                currentVolunteer.setContactInfo(manageVolunteerView.getEmail());
                currentVolunteer.setAddress(manageVolunteerView.getAddress());
                currentVolunteer.setPassword(manageVolunteerView.getPassword());

                boolean success = volunteerModel.updateVolunteer(currentVolunteer);
                if (success) {
                    JOptionPane.showMessageDialog(manageVolunteerView, "Changes saved successfully.");
                } else {
                    JOptionPane.showMessageDialog(manageVolunteerView, "Failed to save changes.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(manageVolunteerView, "Invalid age input.");
            } catch (Exception ex2) {
                ex2.printStackTrace();
                JOptionPane.showMessageDialog(manageVolunteerView, "Error updating data.");
            }
        });

        manageVolunteerView.getBtnDeleteAccount().addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(manageVolunteerView, "Are you sure you want to delete your account?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    boolean canDelete = volunteerModel.canDeleteVolunteer(currentVolunteer.getVolunteerID());
                    if (!canDelete) {
                        JOptionPane.showMessageDialog(manageVolunteerView, "This account cannot be deleted.");
                        return;
                    }

                    boolean deleted = volunteerModel.deleteVolunteer(currentVolunteer.getVolunteerID());
                    if (deleted) {
                        JOptionPane.showMessageDialog(manageVolunteerView, "Account deleted successfully.");
                        manageVolunteerView.dispose();
                        new VolunteerLoginController(clientModel, serverIP);
                    } else {
                        JOptionPane.showMessageDialog(manageVolunteerView, "Failed to delete account.");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(manageVolunteerView, "Error deleting account.");
                }
            }
        });
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
