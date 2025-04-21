package volunteer.controller;

import volunteer.interfaces.Volunteers;
import connection.ClientModel;
import volunteer.model.Services;
import volunteer.model.Volunteer;
import volunteer.model.VolunteersImpl;
import volunteer.view.VolunteerDashboardView;

import javax.swing.*;
import java.rmi.RemoteException;


public class VolunteerDashboardController {
    private Volunteers volunteersImpl;
    private VolunteerDashboardView volunteerDashboardView;
    private VolunteersImpl servicesOpportunities;
    private ClientModel clientModel;
    private String serverIP;
    private String email;
    private int volunteerID;
    private Volunteer currentVolunteer;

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
        this.volunteerDashboardView.setController(this);
        initController();

    }

    private void initController(){
        volunteerDashboardView.getBtnProfile().addActionListener(e -> handleProfile());
        volunteerDashboardView.getBtnManage().addActionListener(e -> handleManage());
        volunteerDashboardView.getBtnServices().addActionListener(e -> handleServices());

        try {
            bindVolunteerButtons();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void bindVolunteerButtons() throws RemoteException {
        var buttons = volunteerDashboardView.getVolunteerButtons();
        var services = volunteerDashboardView.getServiceList();

        for (int i = 0; i < buttons.size(); i++) {
            JButton btn = buttons.get(i);
            Services service = services.get(i);

            btn.addActionListener(e -> {
                try {
                    var beneficiaries = servicesOpportunities.getAllBeneficiaries(service.getServiceID());
                    new VolunteerServicesController(volunteerDashboardView, clientModel, serverIP, service, beneficiaries, currentVolunteer);
                } catch (RemoteException ex) {
                    ex.printStackTrace();
                }
            });
        }

    }

    public void rebindVolunteerButtons() throws RemoteException {
        var buttons = volunteerDashboardView.getVolunteerButtons();
        for (JButton btn : buttons) {
            for (var al : btn.getActionListeners()) {
                btn.removeActionListener(al);
            }
        }
        bindVolunteerButtons();
    }


    //for log out
    /*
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
    */

    private void handleProfile() {
        volunteerDashboardView.dispose();
        VolunteerProfileController manageController = new VolunteerProfileController(clientModel, serverIP);
        manageController.setEmail(email);
        manageController.initialize();
    }

    private void handleManage() {
        //TO DO
    }

    private void handleServices() {
        JOptionPane.showMessageDialog(volunteerDashboardView, "You're already on Services.");
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setVolunteerID(int volunteerID) {
        this.volunteerID = volunteerID;
    }

    public void setCurrentVolunteer(Volunteer volunteer) {
        this.currentVolunteer = volunteer;
    }
}
