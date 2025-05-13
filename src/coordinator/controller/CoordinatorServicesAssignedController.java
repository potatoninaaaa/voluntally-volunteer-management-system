package coordinator.controller;

import connection.ClientModel;
import coordinator.interfaces.Coordinator;
import coordinator.model.Coordinators;
import coordinator.model.ServiceModel;
import coordinator.view.CoordinatorServicesAssignedView;
import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class CoordinatorServicesAssignedController {
    private Coordinator coordinator;
    private Coordinators currentCoordinator;
    private ClientModel clientModel;
    private String serverIP;
    private String coordEmail;
    private CoordinatorServicesAssignedView coordinatorServicesAssignedView;
    private List<ServiceModel> services;

    public CoordinatorServicesAssignedController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordinatorServicesAssignedView = new CoordinatorServicesAssignedView();
        initializeViewListeners();
        coordinatorServicesAssignedView.setSortListener(e -> applySortAndDisplay());

        // Add live search as user types with loading spinner
        javax.swing.Timer[] debounce = new javax.swing.Timer[1];
        coordinatorServicesAssignedView.getSearchField().getDocument()
                .addDocumentListener(new javax.swing.event.DocumentListener() {
                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        triggerSearch();
                    }

                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        triggerSearch();
                    }

                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        triggerSearch();
                    }

                    private void triggerSearch() {
                        coordinatorServicesAssignedView.setSearchLoading(true);
                        if (debounce[0] != null && debounce[0].isRunning())
                            debounce[0].stop();
                        debounce[0] = new javax.swing.Timer(350, evt -> {
                            applySearch();
                            coordinatorServicesAssignedView.setSearchLoading(false);
                        });
                        debounce[0].setRepeats(false);
                        debounce[0].start();
                    }
                });
    }

    public void setCoordEmail(String coordEmail) {
        this.coordEmail = coordEmail;
        loadServices();
    }

    public String getCoordEmail() {
        return coordEmail;
    }

    private void initializeViewListeners() {
        coordinatorServicesAssignedView.servicesLink.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "You are already in your Services Assigned View.");
        });

        coordinatorServicesAssignedView.logoutLink.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    coordinatorServicesAssignedView,
                    "Are you sure you want to log out?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (choice == JOptionPane.YES_OPTION) {
                coordinatorServicesAssignedView.dispose();
                new CoordinatorLoginController(clientModel, serverIP);
            }
        });

        coordinatorServicesAssignedView.setReportButtonListener(e -> {
            int serviceId = Integer.parseInt(e.getActionCommand());
            ServiceModel selectedService = services.stream()
                    .filter(s -> s.getServiceId() == serviceId)
                    .findFirst()
                    .orElse(null);
            if (selectedService != null) {
                coordinatorServicesAssignedView.dispose();
                new CoordinatorCompletionReportController(
                        clientModel,
                        serverIP,
                        coordEmail,
                        selectedService);
            }
        });

        coordinatorServicesAssignedView.history.addActionListener(e -> {
            coordinatorServicesAssignedView.dispose();
            CoordinatorHistoryReportController coordinatorHistoryReportController = new CoordinatorHistoryReportController(
                    clientModel, serverIP, coordEmail);
        });

    }

    private void loadServices() {
        if (clientModel.connectToServer(serverIP)) {
            this.coordinator = clientModel.getCoordinator();

            try {
                services = coordinator.getCoordinatorServices(coordEmail);
                applySortAndDisplay();

                coordinatorServicesAssignedView.setVolunteersButtonListener(e -> {
                    int serviceIndex = Integer.parseInt(e.getActionCommand());
                    ServiceModel selectedService = services.get(serviceIndex);
                    coordinatorServicesAssignedView.dispose();
                    new CoordinatorVolunteersListController(clientModel, serverIP, coordEmail);
                });

            } catch (RemoteException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Failed to fetch services.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Server connection failed: " + serverIP);
        }
    }

    private void applySearch() {
        String txt = coordinatorServicesAssignedView.getSearchField().getText().trim().toLowerCase();
        if (txt.isEmpty()) {
            applySortAndDisplay();
            return;
        }
        List<ServiceModel> filtered = services.stream()
                .filter(svc -> String.valueOf(svc.getServiceId()).toLowerCase().contains(txt) ||
                        svc.getServiceName().toLowerCase().contains(txt) ||
                        svc.getCategoryName().toLowerCase().contains(txt) ||
                        svc.getLocation().toLowerCase().contains(txt) ||
                        (svc.getBeneficiaries() != null
                                && svc.getBeneficiaries().stream().anyMatch(b -> b.toLowerCase().contains(txt))))
                .collect(Collectors.toList());
        coordinatorServicesAssignedView.displayServices(filtered);
    }

    private void applySortAndDisplay() {
        if (services == null)
            return;
        List<ServiceModel> sorted = new ArrayList<>(services);
        switch (coordinatorServicesAssignedView.getSortIndex()) {
            case 0: // Category A-Z
                sorted.sort(Comparator.comparing(ServiceModel::getCategoryName, String.CASE_INSENSITIVE_ORDER));
                break;
            case 1: // Category Z-A
                sorted.sort(
                        Comparator.comparing(ServiceModel::getCategoryName, String.CASE_INSENSITIVE_ORDER).reversed());
                break;
            case 2: // Start date Newest first
                sorted.sort(Comparator.comparing(ServiceModel::getStartDate).reversed());
                break;
            case 3: // Start date Oldest first
                sorted.sort(Comparator.comparing(ServiceModel::getStartDate));
                break;
            case 4: // Service name A-Z
                sorted.sort(Comparator.comparing(ServiceModel::getServiceName, String.CASE_INSENSITIVE_ORDER));
                break;
            case 5: // Service name Z-A
                sorted.sort(
                        Comparator.comparing(ServiceModel::getServiceName, String.CASE_INSENSITIVE_ORDER).reversed());
                break;
        }
        coordinatorServicesAssignedView.displayServices(sorted);
    }

    public void setCoordinator(Coordinators coordinator) {
        this.currentCoordinator = coordinator;
    }

    public Coordinators getCurrentCoordinator() {
        return currentCoordinator;
    }
}