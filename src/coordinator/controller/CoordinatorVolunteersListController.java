package coordinator.controller;

import connection.ClientModel;
import coordinator.interfaces.Coordinator;
import coordinator.view.CoordinatorVolunteersListView;
import volunteer.model.Volunteer;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class CoordinatorVolunteersListController {
    private CoordinatorVolunteersListView volunteersListView;
    private ClientModel clientModel;
    private String serverIP, coordEmail;
    private Coordinator coordinator;
    private List<Volunteer> volunteers;

    public CoordinatorVolunteersListController(ClientModel clientModel, String serverIP, String coordEmail) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordEmail = coordEmail;
        this.volunteersListView = new CoordinatorVolunteersListView();

        this.coordinator = clientModel.getCoordinator();

        loadVolunteers();

        volunteersListView.servicesLink.addActionListener(e -> {
            volunteersListView.dispose();
            CoordinatorServicesAssignedController servicesController = new CoordinatorServicesAssignedController(
                    clientModel, serverIP);
            servicesController.setCoordEmail(coordEmail);
        });

        volunteersListView.logoutLink.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    volunteersListView,
                    "Are you sure you want to log out?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (choice == JOptionPane.YES_OPTION) {
                volunteersListView.dispose();
                new CoordinatorLoginController(clientModel, serverIP);
            }
        });

        volunteersListView.history.addActionListener(e -> {
            volunteersListView.dispose();
            new CoordinatorHistoryReportController(clientModel, serverIP, coordEmail);
        });

        // Add sort listener
        volunteersListView.getSortByCombo().addActionListener(e -> applySortAndDisplay());
        // Add back button listener
        volunteersListView.getBackButton().addActionListener(e -> {
            volunteersListView.dispose();
            CoordinatorServicesAssignedController servicesController = new CoordinatorServicesAssignedController(
                    clientModel, serverIP);
            servicesController.setCoordEmail(coordEmail);
        });
        // Add search button listener (keep for manual search)
        volunteersListView.getSearchButton().addActionListener(e -> {
            String keyword = volunteersListView.getSearchField().getText().trim();
            if (!keyword.isEmpty()) {
                performSearch(keyword);
            } else {
                applySortAndDisplay(); // Show all if search is empty
            }
        });
        // Add automatic search as user types
        volunteersListView.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                searchLive();
            }

            public void removeUpdate(DocumentEvent e) {
                searchLive();
            }

            public void changedUpdate(DocumentEvent e) {
                searchLive();
            }

            private void searchLive() {
                String keyword = volunteersListView.getSearchField().getText().trim();
                if (!keyword.isEmpty()) {
                    performSearch(keyword);
                } else {
                    applySortAndDisplay();
                }
            }
        });
    }

    private void loadVolunteers() {
        if (!clientModel.connectToServer(serverIP)) {
            JOptionPane.showMessageDialog(null, "Failed to connect to server.");
            return;
        }

        try {
            List<Volunteer> rawList = coordinator.getVolunteersByCoordEmail(coordEmail);

            // Remove duplicates based on volunteerID
            volunteers = rawList.stream()
                    .collect(Collectors.collectingAndThen(
                            Collectors.toMap(
                                    Volunteer::getVolunteerID,  // Use Volunteer ID as unique key
                                    v -> v,
                                    (existing, replacement) -> existing // Keep first if duplicates exist
                            ),
                            map -> new ArrayList<>(map.values())
                    ));

            applySortAndDisplay();
        } catch (RemoteException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to load volunteers: " + e.getMessage());
        }
    }


    private void applySortAndDisplay() {
        if (volunteers == null)
            return;
        List<Volunteer> sorted = new ArrayList<>(volunteers);
        switch (volunteersListView.getSortByCombo().getSelectedIndex()) {
            case 0: // Volunteer ID (A-Z)
                sorted.sort(Comparator.comparingInt(Volunteer::getVolunteerID));
                break;
            case 1: // Volunteer ID (Z-A)
                sorted.sort(Comparator.comparingInt(Volunteer::getVolunteerID).reversed());
                break;
            case 2: // Name (A-Z)
                sorted.sort(Comparator.comparing(Volunteer::getVolunteerName, String.CASE_INSENSITIVE_ORDER));
                break;
            case 3: // Name (Z-A)
                sorted.sort(
                        Comparator.comparing(Volunteer::getVolunteerName, String.CASE_INSENSITIVE_ORDER).reversed());
                break;
            case 4: // Age (Youngest first)
                sorted.sort(Comparator.comparingInt(Volunteer::getAge));
                break;
            case 5: // Age (Oldest first)
                sorted.sort(Comparator.comparingInt(Volunteer::getAge).reversed());
                break;
            case 6: // Gender (A-Z)
                sorted.sort(Comparator.comparing(Volunteer::getGender, String.CASE_INSENSITIVE_ORDER));
                break;
            case 7: // Address (A-Z)
                sorted.sort(Comparator.comparing(Volunteer::getAddress, String.CASE_INSENSITIVE_ORDER));
                break;
        }
        populateTable(sorted);
    }

    private void performSearch(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        List<Volunteer> filtered = volunteers.stream()
                .filter(v -> v.getVolunteerName().toLowerCase().contains(lowerKeyword)
                        || String.valueOf(v.getVolunteerID()).contains(lowerKeyword)
                        || v.getContactInfo().toLowerCase().contains(lowerKeyword)
                        || String.valueOf(v.getAge()).contains(lowerKeyword)
                        || v.getGender().equalsIgnoreCase(keyword)
                        || v.getAddress().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
        populateTable(filtered);
    }

    private void populateTable(List<Volunteer> volunteers) {
        SwingUtilities.invokeLater(() -> {
            DefaultTableModel model = volunteersListView.tableModel;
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
