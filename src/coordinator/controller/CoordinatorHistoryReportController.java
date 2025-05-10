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
    private final String      serverIP, coordEmail;
    private final Coordinator coordinator;
    private final CoordinatorHistoryReportView view;
    private List<CompletionReport> reports = Collections.emptyList();

    public CoordinatorHistoryReportController(
            ClientModel clientModel,
            String      serverIP,
            String      coordEmail
    ) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.coordEmail  = coordEmail;
        this.coordinator = clientModel.getCoordinator();
        this.view        = new CoordinatorHistoryReportView();

        // hook up Search button + Enter key
        view.getSearchButton().addActionListener(e -> applySearchAndSort());
        view.getSearchField().addActionListener(e -> applySearchAndSort());

        // hook up Sort combo
        view.getSortCategoryCombo().addActionListener(e -> applySearchAndSort());

        loadReports();
        setupNavigation();
    }

    private void loadReports() {
        try {
            int id = coordinator.getCoordinatorIDByEmail(coordEmail);
            reports = coordinator.getReportsByCoordinator(id);
        } catch(RemoteException e) {
            JOptionPane.showMessageDialog(
                    null, "Failed to load reports: "+e.getMessage()
            );
        }
        applySearchAndSort();
    }

    private void applySearchAndSort() {
        // 1) filter (case-sensitive)
        String txt = view.getSearchField().getText().trim();
        String by  = (String)view.getSearchByCombo().getSelectedItem();
        List<CompletionReport> filtered = reports.stream()
                .filter(r -> {
                    if (txt.isEmpty()) return true;
                    switch(by) {
                        case "ID":       return String.valueOf(r.getServiceID()).contains(txt);
                        case "Name":     return r.getServiceName().contains(txt);
                        case "Category": return r.getServiceStatus().contains(txt); // or getCategoryName() if you added it
                        case "Location": return r.getLocation().contains(txt);
                        default:         return true;
                    }
                })
                .collect(Collectors.toList());

        // 2) sort
        switch(view.getSortCategoryCombo().getSelectedIndex()) {
            case 0: filtered.sort(
                    Comparator.comparing(CompletionReport::getServiceStatus, String.CASE_INSENSITIVE_ORDER)
            ); break;
            case 1: filtered.sort(
                    Comparator.comparing(CompletionReport::getServiceStatus, String.CASE_INSENSITIVE_ORDER)
                            .reversed()
            ); break;
            case 2: filtered.sort(
                    Comparator.comparing(CompletionReport::getEndDate).reversed()
            ); break;
            case 3: filtered.sort(
                    Comparator.comparing(CompletionReport::getEndDate)
            ); break;
            case 4: filtered.sort(
                    Comparator.comparing(CompletionReport::getServiceName, String.CASE_INSENSITIVE_ORDER)
            ); break;
            case 5: filtered.sort(
                    Comparator.comparing(CompletionReport::getServiceName, String.CASE_INSENSITIVE_ORDER)
                            .reversed()
            ); break;
        }

        // 3) redisplay
        view.displayHistory(filtered);
    }

    private void setupNavigation() {
        view.history.addActionListener(e ->
                JOptionPane.showMessageDialog(view, "You are already viewing History.")
        );

        view.servicesLink.addActionListener(e -> {
            view.dispose();
            var svc = new CoordinatorServicesAssignedController(
                    clientModel, serverIP
            );
            svc.setCoordEmail(coordEmail);
        });

        view.logoutLink.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(
                    view,
                    "Are you sure you want to log out?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (c == JOptionPane.YES_OPTION) {
                view.dispose();
                new CoordinatorLoginController(clientModel, serverIP);
            }
        });
    }
}
