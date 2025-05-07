package volunteer.controller;

import connection.ClientModel;
import volunteer.interfaces.VolunteerLogin;
import volunteer.interfaces.Volunteers;
import volunteer.model.ServiceCardData;
import volunteer.model.Volunteer;
import volunteer.view.VolunteerManageView;

import javax.swing.*;
import java.rmi.RemoteException;
import java.time.LocalDate;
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
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void initialize() throws RemoteException {
        List<ServiceCardData> volunteeredServices = volunteers.getVolunteeredServicesByEmail(email);
        manageView = new VolunteerManageView();
        manageView.setServiceCards(volunteeredServices);
        manageView.setVisible(true);

        manageView.getProfileButton().addActionListener(e -> {
            manageView.dispose();
            VolunteerProfileController profileController = new VolunteerProfileController(clientModel, serverIP);
            profileController.setEmail(email);
            profileController.initialize();
        });

        manageView.getServicesButton().addActionListener(e -> {
            manageView.dispose();
            try {
                VolunteerDashboardController dashboardController = new VolunteerDashboardController(clientModel, serverIP);
                dashboardController.setEmail(email);

                VolunteerLogin loginModel = clientModel.getLoginStub();
                Volunteer currentVolunteer = loginModel.getVolunteerByEmail(email);

                if (currentVolunteer != null) {
                    dashboardController.setCurrentVolunteer(currentVolunteer);
                    dashboardController.setVolunteerID(currentVolunteer.getVolunteerID());
                } else {
                    JOptionPane.showMessageDialog(manageView, "Unable to fetch volunteer data.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(manageView, "Error while opening Dashboard.");
            }
        });

        manageView.getSortCombo().addActionListener(e -> {
            String selected = (String) manageView.getSortCombo().getSelectedItem();
            try {
                List<ServiceCardData> updatedServices = volunteers.getVolunteeredServicesByEmail(email);

                switch (selected) {
                    case "Ascending":
                        updatedServices.sort((a, b) -> a.getServiceName().compareToIgnoreCase(b.getServiceName()));
                        break;
                    case "Descending":
                        updatedServices.sort((a, b) -> b.getServiceName().compareToIgnoreCase(a.getServiceName()));
                        break;
                    case "Latest":
                        updatedServices.sort((a, b) -> {
                            try {
                                return LocalDate.parse(b.getStartDate()).compareTo(LocalDate.parse(a.getStartDate()));
                            } catch (Exception ex) {
                                return 0;
                            }
                        });
                        break;
                    case "Oldest":
                        updatedServices.sort((a, b) -> {
                            try {
                                return LocalDate.parse(a.getStartDate()).compareTo(LocalDate.parse(b.getStartDate()));
                            } catch (Exception ex) {
                                return 0;
                            }
                        });
                        break;
                }
                manageView.setServiceCards(updatedServices);
            } catch (RemoteException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(manageView, "Failed to sort services.");
            }
        });
    }
}
