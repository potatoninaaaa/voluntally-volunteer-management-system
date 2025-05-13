package coordinator.controller;

import connection.ClientModel;
import coordinator.interfaces.Coordinator;
import coordinator.model.CompletionReport;
import coordinator.view.CoordinatorHistoryReportView;

import javax.swing.*;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.*;
import java.util.stream.*;

public class CoordinatorHistoryReportController {
    private final ClientModel clientModel;
    private final String serverIP, coordEmail;
    private final Coordinator coordinator;
    private final CoordinatorHistoryReportView view;
    private List<CompletionReport> reports = Collections.emptyList();

    public CoordinatorHistoryReportController(
            ClientModel clientModel,
            String serverIP,
            String coordEmail) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordEmail = coordEmail;
        this.coordinator = clientModel.getCoordinator();
        this.view = new CoordinatorHistoryReportView();

        // Remove manual search button action listener
        // view.getSearchButton().addActionListener(e -> applySearchAndSort());
        // view.getSearchField().addActionListener(e -> applySearchAndSort());

        // Add live search as user types with loading spinner
        javax.swing.Timer[] debounce = new javax.swing.Timer[1];
        view.getSearchField().getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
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
                view.setSearchLoading(true);
                if (debounce[0] != null && debounce[0].isRunning())
                    debounce[0].stop();
                debounce[0] = new javax.swing.Timer(350, evt -> {
                    applySearchAndSort();
                    view.setSearchLoading(false);
                });
                debounce[0].setRepeats(false);
                debounce[0].start();
            }
        });

        // hook up Sort combo
        view.getSortCategoryCombo().addActionListener(e -> applySearchAndSort());

        loadReports();
        setupNavigation();
    }

    private void loadReports() {
        try {
            int id = coordinator.getCoordinatorIDByEmail(coordEmail);
            reports = coordinator.getReportsByCoordinator(id);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(
                    null, "Failed to load reports: " + e.getMessage());
        }
        // Show all reports on load
        view.getSearchField().setText("");
        applySearchAndSort();
    }

    private void applySearchAndSort() {
        // 1) filter (case-insensitive, web-style)
        String txt = view.getSearchField().getText().trim().toLowerCase();
        List<CompletionReport> filtered = reports.stream()
                .filter(r -> {
                    if (txt.isEmpty() || txt.equals("type to search…"))
                        return true;
                    return String.valueOf(r.getServiceID()).toLowerCase().contains(txt)
                            || r.getServiceName().toLowerCase().contains(txt)
                            || r.getLocation().toLowerCase().contains(txt)
                            || r.getServiceStatus().toLowerCase().contains(txt)
                            || (r.getFeedback() != null && r.getFeedback().toLowerCase().contains(txt));
                })
                .collect(Collectors.toList());

        // 2) sort
        switch (view.getSortCategoryCombo().getSelectedIndex()) {
            case 0:
                filtered.sort(Comparator.comparingInt(r -> statusOrder(r.getServiceStatus())));
                break;
            case 1:
                filtered.sort(
                        Comparator.comparingInt((CompletionReport r) -> statusOrder(r.getServiceStatus())).reversed());
                break;
            case 2:
                filtered.sort(Comparator.comparing(CompletionReport::getEndDate).reversed());
                break;
            case 3:
                filtered.sort(Comparator.comparing(CompletionReport::getEndDate));
                break;
            case 4:
                filtered.sort(Comparator.comparing(CompletionReport::getServiceName, String.CASE_INSENSITIVE_ORDER));
                break;
            case 5:
                filtered.sort(Comparator.comparing(CompletionReport::getServiceName, String.CASE_INSENSITIVE_ORDER)
                        .reversed());
                break;
        }

        // 3) redisplay
        view.displayHistory(filtered);
    }

    private void setupNavigation() {
        view.history.addActionListener(e -> JOptionPane.showMessageDialog(view, "You are already viewing History."));

        view.servicesLink.addActionListener(e -> {
            view.dispose();
            CoordinatorServicesAssignedController svc = new CoordinatorServicesAssignedController(
                    clientModel, serverIP);
            svc.setCoordEmail(coordEmail);
        });

        view.logoutLink.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(
                    view,
                    "Are you sure you want to log out?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (c == JOptionPane.YES_OPTION) {
                view.dispose();
                new CoordinatorLoginController(clientModel, serverIP);
            }
        });
    }

    private int statusOrder(String status) {
        switch (status == null ? "" : status.toLowerCase()) {
            case "pending":
                return 0;
            case "active":
                return 1;
            case "completed":
                return 2;
            case "cancelled":
                return 3;
            default:
                return 4;
        }
    }
}
