package coordinator.controller;

import connection.ClientModel;
import coordinator.interfaces.Coordinator;
import coordinator.model.CompletionReport;
import coordinator.model.ServiceModel;
import coordinator.view.CoordinatorHistoryReportView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CoordinatorHistoryReportController {
    private ClientModel clientModel;
    private String serverIP, coordEmail;
    private Coordinator coordinator;
    private CoordinatorHistoryReportView coordinatorHistoryReportView;
    private List<CompletionReport> reports;

    public CoordinatorHistoryReportController(ClientModel clientModel, String serverIP, String coordEmail) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordinator = clientModel.getCoordinator();
        this.coordEmail = coordEmail;
        this.coordinatorHistoryReportView = new CoordinatorHistoryReportView();

        coordinatorHistoryReportView.setSortListener(e -> applySortAndDisplay());
        coordinatorHistoryReportView.setSearchListener();
        loadReports();
        setupNavigation();
    }

    private void loadReports() {
        try {
            int coordID = coordinator.getCoordinatorIDByEmail(coordEmail);
            reports = coordinator.getReportsByCoordinator(coordID);
            applySortAndDisplay();
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(null, "Failed to load reports: " + e.getMessage());
            System.out.println(e.getMessage());
        }
    }

    private void applySortAndDisplay() {
        if (reports == null)
            return;
        List<CompletionReport> sorted = new ArrayList<>(reports);
        switch (coordinatorHistoryReportView.getSortIndex()) {
            case 0: // Category A-Z
                sorted.sort(Comparator.comparing(CompletionReport::getServiceName, String.CASE_INSENSITIVE_ORDER));
                break;
            case 1: // Category Z-A
                sorted.sort(Comparator.comparing(CompletionReport::getServiceName, String.CASE_INSENSITIVE_ORDER)
                        .reversed());
                break;
            case 2: // End date Newest first
                sorted.sort(Comparator.comparing(CompletionReport::getEndDate).reversed());
                break;
            case 3: // End date Oldest first
                sorted.sort(Comparator.comparing(CompletionReport::getEndDate));
                break;
            case 4: // Service name A-Z
                sorted.sort(Comparator.comparing(CompletionReport::getServiceName, String.CASE_INSENSITIVE_ORDER));
                break;
            case 5: // Service name Z-A
                sorted.sort(Comparator.comparing(CompletionReport::getServiceName, String.CASE_INSENSITIVE_ORDER)
                        .reversed());
                break;
        }
        coordinatorHistoryReportView.displayHistory(sorted);
    }

    private void setupNavigation() {
        coordinatorHistoryReportView.history.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "You are already in your Completion History Report.");

        });
        coordinatorHistoryReportView.servicesLink.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                coordinatorHistoryReportView.dispose();
                CoordinatorServicesAssignedController c = new CoordinatorServicesAssignedController(clientModel,
                        serverIP);
                c.setCoordEmail(coordEmail);
            }
        });

        coordinatorHistoryReportView.logoutLink.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(
                        coordinatorHistoryReportView,
                        "Are you sure you want to log out?",
                        "Confirm Logout",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE);

                if (choice == JOptionPane.YES_OPTION) {
                    coordinatorHistoryReportView.dispose();
                    new CoordinatorLoginController(clientModel, serverIP);
                }
            }
        });
    }

    public void setCoordEmail(String coordEmail) {
        this.coordEmail = coordEmail;

    }
}
