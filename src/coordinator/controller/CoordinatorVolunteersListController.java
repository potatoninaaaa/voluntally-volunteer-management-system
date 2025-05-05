package coordinator.controller;

import connection.ClientModel;
import coordinator.interfaces.Coordinator;
import coordinator.view.CoordinatorVolunteersListView;
import volunteer.model.Volunteer;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;
import java.util.stream.Collectors;

public class CoordinatorVolunteersListController {
    private CoordinatorVolunteersListView volunteersListView;
    private ClientModel clientModel;
    private String serverIP, coordEmail;
    private Coordinator coordinator;

    public CoordinatorVolunteersListController(ClientModel clientModel, String serverIP, String coordEmail) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordEmail = coordEmail;
        this.volunteersListView = new CoordinatorVolunteersListView();

        this.coordinator = clientModel.getCoordinator();

        loadVolunteers();

        volunteersListView.servicesLink.addActionListener(e -> {
            volunteersListView.dispose();
            CoordinatorServicesAssignedController servicesController = new CoordinatorServicesAssignedController(clientModel, serverIP);
            servicesController.setCoordEmail(coordEmail);
        });

        volunteersListView.logoutLink.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    volunteersListView,
                    "Are you sure you want to log out?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {
                volunteersListView.dispose();
                new CoordinatorLoginController(clientModel, serverIP);
            }
        });

        volunteersListView.history.addActionListener(e -> {
            volunteersListView.dispose();
            new CoordinatorHistoryReportController(clientModel, serverIP, coordEmail);
        });
    }

//        // Set up search button action
//        volunteersListView.getSearchButton().addActionListener(e -> {
//            String keyword = volunteersListView.getSearchField().getText().trim();
//            if (!keyword.isEmpty()) {
//                performSearch(keyword);
//            } else {
//                loadVolunteers(); // Reload all if search is empty
//            }
//        });

//        // Set up sort combo box action
//        volunteersListView.getSortByCombo().addActionListener(e -> {
//            // Implement sorting logic here if needed
//        });
//    }

    private void loadVolunteers() {
        if (!clientModel.connectToServer(serverIP)) {
            JOptionPane.showMessageDialog(null, "Failed to connect to server.");
            return;
        }

        try {
            List<Volunteer> volunteers = coordinator.getVolunteersByCoordEmail(coordEmail);
            populateTable(volunteers);
        } catch (RemoteException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to load volunteers: " + e.getMessage());
        }
    }

//    private void performSearch(String keyword) {
//        if (!clientModel.connectToServer(serverIP)) {
//            JOptionPane.showMessageDialog(null, "Failed to connect to server.");
//            return;
//        }
//
//        try {
//            List<Volunteer> volunteers = coordinator.getVolunteersByCoordEmail(coordEmail);
//            // Filter locally for simplicity (or implement server-side search)
//            List<Volunteer> filtered = volunteers.stream()
//                    .filter(v -> v.getVolunteerName().toLowerCase().contains(keyword.toLowerCase()) ||
//                            String.valueOf(v.getVolunteerID()).contains(keyword) ||
//                            v.getContactInfo().toLowerCase().contains(keyword.toLowerCase()))
//                    .collect(Collectors.toList());
//            populateTable(filtered);
//        } catch (RemoteException e) {
//            e.printStackTrace();
//            JOptionPane.showMessageDialog(null, "Search failed: " + e.getMessage());
//        }
//    }

    private void populateTable(List<Volunteer> volunteers) {
        SwingUtilities.invokeLater(() -> {
            var model = volunteersListView.tableModel;
            model.setRowCount(0); // Clear table

            for (Volunteer v : volunteers) {
                model.addRow(new Object[] {
                        v.getVolunteerID(),
                        v.getVolunteerName(),
                        v.getContactInfo(),
                        v.getAge(),
                        v.getGender(),
                        v.getAddress()
                });
            }
        });
    }
}

