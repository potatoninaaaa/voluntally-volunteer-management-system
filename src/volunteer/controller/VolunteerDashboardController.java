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
            JOptionPane.showMessageDialog(null, "Server failed: " + serverIP);
        }
        this.volunteerDashboardView.setController(this);
        initController();

    }

    private void initController(){
        volunteerDashboardView.getBtnProfile().addActionListener(e -> handleProfile());
        volunteerDashboardView.getBtnManage().addActionListener(e -> {
            try {
                handleManage();
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }
        });
        volunteerDashboardView.getBtnServices().addActionListener(e -> handleServices());

        try {
            bindVolunteerButtons();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void bindVolunteerButtons() throws RemoteException {
        var allButtons = volunteerDashboardView.getVolunteerButtons();
        var allServices = volunteerDashboardView.getServiceList();

        int btnIndex = 0;
        for (Services service : allServices) {
            if ("Cancelled".equalsIgnoreCase(service.getServiceStatus())) {
                continue; // Skip cancelled
            }

            // Bind to the current button (assumed to match filtered service)
            JButton btn = allButtons.get(btnIndex);
            btn.addActionListener(e -> {
                try {
                    var beneficiaries = servicesOpportunities.getAllBeneficiaries(service.getServiceID());
                    new VolunteerServicesController(volunteerDashboardView, clientModel, serverIP, service, beneficiaries, currentVolunteer);
                } catch (RemoteException ex) {
                    ex.printStackTrace();
                }
            });

            btnIndex++;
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

    private void handleProfile() {
        volunteerDashboardView.dispose();
        VolunteerProfileController profileController = new VolunteerProfileController(clientModel, serverIP);
        profileController.setEmail(email);
        profileController.initialize();
    }

    private void handleManage() throws RemoteException {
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

    public void setVolunteerID(int volunteerID) {
        this.volunteerID = volunteerID;
    }

    public void setCurrentVolunteer(Volunteer volunteer) {
        this.currentVolunteer = volunteer;
    }
}
