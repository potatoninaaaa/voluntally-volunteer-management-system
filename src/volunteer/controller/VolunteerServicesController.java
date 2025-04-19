package volunteer.controller;

import volunteer.interfaces.Volunteers;
import volunteer.model.Beneficiary;
import connection.ClientModel;
import volunteer.model.Services;
import volunteer.model.Volunteer;
import volunteer.view.VolunteerServicesView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class VolunteerServicesController {
    public VolunteerServicesView volunteerServicesView;
    private Volunteers volunteersStub;
    private Services service;
    private Volunteer currentVolunteer;
    private String serverIP, email;
    private int volunteerID;

    public VolunteerServicesController(JFrame parent, ClientModel model, String serverIP, Services service, List<Beneficiary> beneficiaries, Volunteer currentVolunteer) {
        this.service = service;
        this.volunteersStub = model.getVolunteersStub();
        this.serverIP = serverIP;
        this.currentVolunteer = currentVolunteer;

        volunteerServicesView = new VolunteerServicesView(parent, service, beneficiaries);

        int volunteerCount = 0;
        try {
            volunteerCount = volunteersStub.countVolunteersForService(service.getServiceID());
        } catch (Exception e) {
            e.printStackTrace();
        }

        String labelText = "Volunteers: " + (volunteerCount == 0 ? "No volunteers have registered yet. Be the first to join." : volunteerCount + (volunteerCount == 1 ? " person" : " persons"));
        volunteerServicesView.getVolunteerCountLabel().setText(labelText);
        initController();
        volunteerServicesView.setVisible(true);
    }

    private void initController() {
        volunteerServicesView.getVolunteerButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleVolunteerAction();
            }
        });

        volunteerServicesView.getBackButton().addActionListener(e -> volunteerServicesView.dispose());
    }

    private void handleVolunteerAction() {
        JCheckBox agreeCheckBox = volunteerServicesView.getAgreeCheckBox();

        if (agreeCheckBox != null && !agreeCheckBox.isSelected()) {
            JOptionPane.showMessageDialog(volunteerServicesView, "Please agree to the terms of service.");
            return;
        }

        try {
            boolean success = volunteersStub.volunteerToService(service.getServiceID(), currentVolunteer.getVolunteerID());

            if (success) {
                JOptionPane.showMessageDialog(volunteerServicesView, "Thank you for volunteering!");
                volunteerServicesView.dispose();
            } else {
                JOptionPane.showMessageDialog(volunteerServicesView, "You're already registered.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(volunteerServicesView, "Failed to contact the server.");
        }
    }
}


