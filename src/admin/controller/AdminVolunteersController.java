package admin.controller;

import admin.model.Volunteers;
import admin.view.AdminVolunteersView;
import connection.ClientModel;
import volunteer.model.Volunteer;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.Comparator;
import java.util.List;

public class AdminVolunteersController {
    private AdminVolunteersView adminVolunteersView;
    private final String serverIP;
    private final ClientModel clientModel;

    public AdminVolunteersController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;

        adminVolunteersView = new AdminVolunteersView(this);
        loadVolunteers();
        setupNavigationButtons();
    }

    // Load volunteers from the RMI server and populate the table
    public void loadVolunteers() {
        try {
            List<Volunteers> volunteers = clientModel.getAdminStub().getAllVolunteers();
            adminVolunteersView.clearTable();
            for (Volunteers v : volunteers) {
                adminVolunteersView.addVolunteerToTable(new Object[] {
                        v.getVolunteerID(),
                        v.getVolunteerName(),
                        v.getContactInfo(),
                        v.getAge(),
                        v.getGender(),
                        v.getAddress(),
                        v.getPassword()
                });
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    // Sort volunteers based on index and reload table
    public void sortVolunteers(int sortIndex) {
        try {
            List<Volunteers> volunteersList = clientModel.getAdminStub().getAllVolunteers();

            switch (sortIndex) {
                case 0:
                    volunteersList.sort(Comparator.comparingInt(Volunteers::getVolunteerID));
                    break;
                case 1:
                    volunteersList.sort(Comparator.comparingInt(Volunteers::getVolunteerID).reversed());
                    break;
                case 2:
                    volunteersList
                            .sort(Comparator.comparing(Volunteers::getVolunteerName, String.CASE_INSENSITIVE_ORDER));
                    break;
                case 3:
                    volunteersList.sort(Comparator
                            .comparing(Volunteers::getVolunteerName, String.CASE_INSENSITIVE_ORDER).reversed());
                    break;
            }

            adminVolunteersView.clearTable();
            for (Volunteers v : volunteersList) {
                adminVolunteersView.addVolunteerToTable(new Object[] {
                        v.getVolunteerID(),
                        v.getVolunteerName(),
                        v.getContactInfo(),
                        v.getAge(),
                        v.getGender(),
                        v.getAddress(),
                        v.getPassword()
                });
            }
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(adminVolunteersView, "Error sorting volunteers: " + e.getMessage());
        }
    }

    // Navigation bar logic
    private void setupNavigationButtons() {
        adminVolunteersView.getServicesButton().addActionListener(e -> {
            adminVolunteersView.dispose();
            new AdminServicesController(clientModel, serverIP);
        });

        adminVolunteersView.getVolunteersButton().addActionListener(e -> {
            JOptionPane.showMessageDialog(adminVolunteersView,
                    "You are already on the Volunteer Lists",
                    "Volunteer Navigation Bar",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        adminVolunteersView.getCoordinatorsButton().addActionListener(e -> {
            adminVolunteersView.dispose();
            new AdminCoordinatorsController(clientModel, serverIP);
        });

        adminVolunteersView.getCategoryButton().addActionListener(e -> {
            adminVolunteersView.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });

        adminVolunteersView.getReportButton().addActionListener(e -> {
            adminVolunteersView.dispose();
            new AdminCompletionReportController(clientModel, serverIP);
        });
    }
}
