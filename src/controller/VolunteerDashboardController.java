package controller;

import interfaces.Volunteers;
import model.ClientModel;
import model.VolunteersImpl;
import view.VolunteerDashboardView;

import javax.swing.*;
import java.rmi.RemoteException;


public class VolunteerDashboardController {
    private Volunteers volunteersImpl;
    private VolunteerDashboardView volunteerDashboardView;
    private VolunteersImpl servicesOpportunities;
    private ClientModel clientModel;
    private String serverIP;
    private String email;

    public VolunteerDashboardController(ClientModel clientModel, String serverIP) throws RemoteException {
        this.volunteerDashboardView = new VolunteerDashboardView();
        this.servicesOpportunities = new VolunteersImpl();
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.volunteersImpl = new VolunteersImpl();

        if (clientModel.connectToServer(serverIP)) {
            volunteersImpl = clientModel.getVolunteersStub();
        } else {
            JOptionPane.showMessageDialog(null, "ayaw sumakses sa server nnmn:<< : " + serverIP);
        }

        initController();

    }

    private void initController(){
        volunteerDashboardView.getBtnLogout().addActionListener(e -> handleLogout());
        volunteerDashboardView.getBtnManage().addActionListener(e -> handleManage());
        volunteerDashboardView.getBtnServices().addActionListener(e -> handleServices());
    }

    private void handleLogout() {
        int choice = JOptionPane.showConfirmDialog(
                volunteerDashboardView,
                "Are you sure you want to log out?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            volunteerDashboardView.dispose();
            new VolunteerLoginController(clientModel, serverIP);
        }
    }

    private void handleManage() {
        volunteerDashboardView.dispose();
        VolunteerManageController manageController = new VolunteerManageController(clientModel, serverIP);
        manageController.setEmail(email);
        manageController.initialize();
    }

    private void handleServices() {
        JOptionPane.showMessageDialog(volunteerDashboardView, "You're already on Services.");
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
