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
import java.rmi.RemoteException;
import java.util.List;
import java.awt.BorderLayout;
import java.awt.Color;

public class VolunteerServicesController {
    public VolunteerServicesView volunteerServicesView;
    private Volunteers volunteersStub;
    private Services service;
    private Volunteer currentVolunteer;
    private String serverIP, email;
    private int volunteerID;
    private ClientModel model;

    public VolunteerServicesController(JFrame parent, ClientModel model, String serverIP, Services service,
            List<Beneficiary> beneficiaries, Volunteer currentVolunteer) {
        this.model = model;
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

        String labelText = "<html><b>Volunteers:</b> " +
                (volunteerCount == 0
                        ? "<span style='font-weight:normal;'>No volunteers have registered yet. Be the first to join.</span>"
                        : "<span style='font-weight:normal;'>" + volunteerCount
                                + (volunteerCount == 1 ? " person" : " persons") + "</span>")
                +
                "</html>";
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
            JOptionPane.showMessageDialog(volunteerServicesView,
                    "You must agree to the terms of service before volunteering.",
                    "Terms Not Accepted",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Get the currently displayed service from the view
        Services currentService = volunteerServicesView.getCurrentService();
        if (currentService == null) {
            JOptionPane.showMessageDialog(volunteerServicesView,
                    "Error: Service information not available.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            boolean success = volunteersStub.volunteerToService(currentService.getServiceID(),
                    currentVolunteer.getVolunteerID());

            if (success) {
                JOptionPane.showMessageDialog(volunteerServicesView,
                        "Thank you for volunteering! Your registration was successful.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                volunteerServicesView.dispose();

            } else {
                String status = volunteersStub.getVolunteerAssignmentStatus(
                        currentVolunteer.getVolunteerID(),
                        currentService.getServiceID());
                String message = String.format(
                        "You have already registered for this service.%n" +
                                "Current status: %s",
                        status != null ? status : "Unknown");
                JOptionPane.showMessageDialog(
                        volunteerServicesView,
                        message,
                        "Duplicate Registration",
                        JOptionPane.WARNING_MESSAGE);
            }

        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(volunteerServicesView,
                    e.getMessage(),
                    "Schedule Conflict",
                    JOptionPane.WARNING_MESSAGE);

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(volunteerServicesView,
                    e.getMessage(),
                    "Invalid Service",
                    JOptionPane.ERROR_MESSAGE);

        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(volunteerServicesView,
                    "A server error occurred while processing your request.\nPlease try again later.",
                    "Server Error",
                    JOptionPane.ERROR_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(volunteerServicesView,
                    "An unexpected error occurred.\n" + e.getMessage(),
                    "Unexpected Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}