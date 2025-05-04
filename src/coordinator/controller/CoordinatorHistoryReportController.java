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
import java.util.List;

public class CoordinatorHistoryReportController {
    private ClientModel clientModel;
    private String serverIP, coordEmail;
    private Coordinator coordinator;
    private CoordinatorHistoryReportView coordinatorHistoryReportView;

    public CoordinatorHistoryReportController(ClientModel clientModel, String serverIP, String coordEmail) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordinator = clientModel.getCoordinator();
        this.coordEmail = coordEmail;
        this.coordinatorHistoryReportView = new CoordinatorHistoryReportView();

        loadReports();
        setupNavigation();
    }

    private void loadReports() {
        try {
            List<CompletionReport> completedReports = coordinator.getCoordinatorCompletionReports(coordEmail);
            List<ServiceModel> services = new ArrayList<>();

            for (CompletionReport report : completedReports) {
                ServiceModel service = new ServiceModel(
                        report.getServiceID(),
                        report.getServiceName(),
                        0, // categoryID (default to 0 or any valid int)
                        0, // coordinatorID
                        report.getLocation(),
                        null, // startDate
                        null, // startTime
                        report.getEndDate(),
                        report.getEndTime(),
                        report.getServiceStatus(),
                        new ArrayList<>() // beneficiaries (empty list)
                );
                services.add(service);

                services.add(service);
            }

            coordinatorHistoryReportView.displayHistory(services);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(null, "Failed to load reports: " + e.getMessage());
        }
    }


    private void setupNavigation() {
        coordinatorHistoryReportView.history.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "You are already in your Completion History Report.");

        });
        coordinatorHistoryReportView.servicesLink.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                coordinatorHistoryReportView.dispose();
                new CoordinatorServicesAssignedController(clientModel, serverIP);
            }
        });

        coordinatorHistoryReportView.logoutLink.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                coordinatorHistoryReportView.dispose();
                int choice = JOptionPane.showConfirmDialog(
                        coordinatorHistoryReportView,
                        "Are you sure you want to log out?",
                        "Confirm Logout",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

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
