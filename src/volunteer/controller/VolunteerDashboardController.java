package volunteer.controller;

import volunteer.interfaces.Volunteers;
import volunteer.model.Services;
import volunteer.model.Volunteer;
import volunteer.model.Beneficiary;
import volunteer.view.VolunteerDashboardView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;

public class VolunteerDashboardController {
    private final Volunteers volunteerService;
    private final VolunteerDashboardView volunteerDashboardView;
    private final ClientModel clientModel;
    private final String serverIP;
    private String email;
    private int volunteerID;
    private Volunteer currentVolunteer;

    public VolunteerDashboardController(ClientModel clientModel, String serverIP) throws RemoteException {
        this.clientModel = clientModel;
        this.serverIP = serverIP;

        // Connect to server and obtain the stub
        Volunteers stub;
        if (clientModel.connectToServer(serverIP)) {
            stub = clientModel.getVolunteersStub();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to connect to server: " + serverIP);
            throw new RemoteException("Cannot connect to server");
        }
        this.volunteerService = stub;

        // Initialize the view with the remote stub
        this.volunteerDashboardView = new VolunteerDashboardView(volunteerService);
        this.volunteerDashboardView.setController(this);

        initController();
    }

    private void initController() {
        volunteerDashboardView.getBtnProfile().addActionListener(e -> handleProfile());
        volunteerDashboardView.getBtnManage().addActionListener(e -> {
            try { handleManage(); } catch (RemoteException ex) { ex.printStackTrace(); }
        });
        volunteerDashboardView.getBtnServices().addActionListener(e -> handleServices());

        try {
            bindVolunteerButtons();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void bindVolunteerButtons() throws RemoteException {
        List<JButton> buttons = volunteerDashboardView.getVolunteerButtons();
        List<Services> services = volunteerDashboardView.getServiceList();
        int index = 0;
        for (Services service : services) {
            if ("Cancelled".equalsIgnoreCase(service.getServiceStatus())) continue;
            JButton btn = buttons.get(index);
            btn.addActionListener(e -> {
                try {
                    List<Beneficiary> beneficiaries = volunteerService.getAllBeneficiaries(service.getServiceID());
                    new VolunteerServicesController(volunteerDashboardView, clientModel, serverIP, service, beneficiaries, currentVolunteer);
                } catch (RemoteException ex) {
                    ex.printStackTrace();
                }
            });
            index++;
        }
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
        try {
            // Refresh the services list with the volunteer ID
            displayServices();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void displayServices() throws RemoteException {
        List<Services> services = volunteerService.getAllServices();
        volunteerDashboardView.setServiceList(services);
        volunteerDashboardView.renderServiceCards(services);
    }

    public void setCurrentVolunteer(Volunteer volunteer) {
        this.currentVolunteer = volunteer;
    }

    public ClientModel getClientModel() {
        return clientModel;
    }

    public String getServerIP() {
        return serverIP;
    }

    public Volunteer getCurrentVolunteer() {
        return currentVolunteer;
    }
}