package admin.controller;

import admin.model.CompletionReport;
import admin.view.AdminCompletionReportView;
import connection.ClientModel;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.rmi.RemoteException;
import java.util.List;
import java.util.stream.Collectors;

public class AdminCompletionReportController {
    private final ClientModel clientModel;
    private final String serverIP;
    private final AdminCompletionReportView view;
    private final TableRowSorter<DefaultTableModel> sorter;

    public AdminCompletionReportController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.view = new AdminCompletionReportView();

        sorter = new TableRowSorter<>(view.getModel());
        view.getTable().setRowSorter(sorter);

        loadReports();
        initListeners();
    }

    private void loadReports() {
        try {
            List<CompletionReport> reps = clientModel.getAdminStub().getCompletionReports();
            List<Object[]> rows = reps.stream().map(r -> new Object[] {
                    r.getReportID(),
                    r.getServiceName(),
                    r.getCoordinatorName(),
                    r.getServiceStatus(),
                    r.getEndDate(),
                    r.getEndTime(),
                    r.getFeedback()
            }).collect(Collectors.toList());
            view.setData(rows);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(
                    view, "Error loading reports:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initListeners() {
        view.getServicesButton().addActionListener(e -> {
            view.dispose();
            new AdminServicesController(clientModel, serverIP);
        });
        view.getVolunteersButton().addActionListener(e -> {
            view.dispose();
            new AdminVolunteersController(clientModel, serverIP);
        });
        view.getCoordinatorsButton().addActionListener(e -> {
            view.dispose();
            new AdminCoordinatorsController(clientModel, serverIP);
        });
        view.getCategoryButton().addActionListener(e -> {
            view.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });
        view.getReportButton().addActionListener(e -> {
            view.dispose();
            new AdminCompletionReportController(clientModel, serverIP);
        });

        view.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            void update() {
                String txt = view.getSearchField().getText();
                sorter.setRowFilter(
                        txt.trim().isEmpty()
                                ? null
                                : RowFilter.regexFilter("(?i)" + txt));
            }

            public void insertUpdate(DocumentEvent e) {
                update();
            }

            public void removeUpdate(DocumentEvent e) {
                update();
            }

            public void changedUpdate(DocumentEvent e) {
                update();
            }
        });
    }
}
