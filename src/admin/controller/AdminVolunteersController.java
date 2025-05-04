package admin.controller;

import admin.model.Volunteers;
import admin.view.AdminVolunteersView;
import connection.ClientModel;
import connection.MySQLConnection;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Comparator;

public class AdminVolunteersController {

    private AdminVolunteersView adminVolunteersView;
    private String serverIP;
    private ClientModel clientModel;

    public AdminVolunteersController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;

        adminVolunteersView = new AdminVolunteersView(this);
        loadVolunteers();
        setupNavigationButtons();
    }

    public void loadVolunteers() {
        ArrayList<Volunteers> volunteersList = fetchVolunteers();

        for (Volunteers v : volunteersList) {
            adminVolunteersView.addVolunteerToTable(new Object[]{
                    v.getVolunteerID(),
                    v.getVolunteerName(),
                    v.getContactInfo(),
                    v.getAge(),
                    v.getGender(),
                    v.getAddress(),
                    v.getPassword()
            });
        }
    }

    public ArrayList<Volunteers> fetchVolunteers() {
        ArrayList<Volunteers> volunteersList = new ArrayList<>();

        try {
            Connection conn = MySQLConnection.getConnection();
            String query = "SELECT * FROM volunteer";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Volunteers v = new Volunteers(
                        rs.getInt("volunteerID"),
                        rs.getString("volunteerName"),
                        rs.getString("contactInfo"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("password")
                );
                volunteersList.add(v);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return volunteersList;
    }

    public void sortVolunteers(int sortIndex) {
        ArrayList<Volunteers> volunteersList = fetchVolunteers();

        switch (sortIndex) {
            case 0: // Volunteer ID Ascending
                volunteersList.sort(Comparator.comparingInt(Volunteers::getVolunteerID));
                break;
            case 1: // Volunteer ID Descending
                volunteersList.sort(Comparator.comparingInt(Volunteers::getVolunteerID).reversed());
                break;
            case 2: // Volunteer Name Ascending
                volunteersList.sort(Comparator.comparing(Volunteers::getVolunteerName, String.CASE_INSENSITIVE_ORDER));
                break;
            case 3: // Volunteer Name Descending
                volunteersList.sort(Comparator.comparing(Volunteers::getVolunteerName, String.CASE_INSENSITIVE_ORDER).reversed());
                break;
        }

        adminVolunteersView.clearTable();
        for (Volunteers v : volunteersList) {
            adminVolunteersView.addVolunteerToTable(new Object[]{
                    v.getVolunteerID(),
                    v.getVolunteerName(),
                    v.getContactInfo(),
                    v.getAge(),
                    v.getGender(),
                    v.getAddress(),
                    v.getPassword()
            });
        }
    }

    private void setupNavigationButtons() {
        adminVolunteersView.getServicesButton().addActionListener(e -> {
            adminVolunteersView.dispose();
            new AdminDashboardController(clientModel, serverIP);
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
