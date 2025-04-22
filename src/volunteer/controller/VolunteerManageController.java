package volunteer.controller;

import connection.ClientModel;
import volunteer.interfaces.Volunteers;
import volunteer.model.ServiceCardData;
import volunteer.view.VolunteerManageView;

import java.rmi.RemoteException;
import java.util.List;

public class VolunteerManageController {
    private VolunteerManageView manageView;
    private Volunteers volunteers;
    private ClientModel clientModel;
    private String email, serverIP;

    public VolunteerManageController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.volunteers = clientModel.getVolunteersStub();
//
//        manageView.addServicesButtonListener(e -> {
//           // TO DO TOMO...
//        });
//
//        manageView.addProfileButtonListener(e -> {
//            manageView.dispose();
//            VolunteerProfileController profileController = new VolunteerProfileController(clientModel, serverIP);
//            profileController.setEmail(email);
//            profileController.initialize();
//        });

    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void initialize() throws RemoteException {
        List<ServiceCardData> volunteeredServices = volunteers.getVolunteeredServicesByEmail(email);
        manageView = new VolunteerManageView();
        manageView.setServiceCards(volunteeredServices);
        manageView.setVisible(true);
    }
}
