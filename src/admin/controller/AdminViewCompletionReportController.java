package admin.controller;

import admin.model.CompletionReport;
import admin.model.Service;
import admin.model.ServiceImpl;
import admin.view.AdminViewCompletionReportView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.List;

public class AdminViewCompletionReportController {
    private final AdminViewCompletionReportView view;
    private final ClientModel clientModel;
    private final String serverIP;
    private final int serviceId;
    private final ServiceImpl serviceDao;

    public AdminViewCompletionReportController(ClientModel clientModel,
                                               String serverIP,
                                               int serviceId) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.serviceId   = serviceId;
        this.view        = new AdminViewCompletionReportView();
        this.serviceDao  = new ServiceImpl();

        loadReport();
        setupListeners();
    }

    private void loadReport() {
        try {
            if (!clientModel.connectToServer(serverIP)) {
                JOptionPane.showMessageDialog(null,
                        "Cannot connect to server: " + serverIP,
                        "Connection Error",
                        JOptionPane.ERROR_MESSAGE);
                view.dispose();
                return;
            }

            // fetch all reports and pick the one for this service
            List<CompletionReport> reports =
                    clientModel.getAdminStub().getCompletionReports();
            CompletionReport rpt = reports.stream()
                    .filter(r -> r.getServiceID() == serviceId)
                    .findFirst()
                    .orElse(null);

            if (rpt == null) {
                JOptionPane.showMessageDialog(view,
                        "No completion report has been submitted for service #" + serviceId,
                        "No Report",
                        JOptionPane.INFORMATION_MESSAGE);
                view.dispose();
                new AdminServicesActionController(clientModel, serverIP, serviceId);
                return;
            }

            // now fetch the Service (which has the category name)
            Service svc = serviceDao.getServiceById(serviceId);
            String categoryName = (svc != null)
                    ? svc.getCategoryName()
                    : "Unknown";

            // populate fields
            view.getReportIDField()      .setText(String.valueOf(rpt.getReportID()));
            view.getServiceIDField()     .setText(String.valueOf(rpt.getServiceID()));
            view.getCoordinatorIDField() .setText(String.valueOf(rpt.getCoordinatorID()));
            view.getServiceNameField()   .setText(rpt.getServiceName());
            view.getCategoryIDField()    .setText(categoryName);
            view.getStatusComboBox()     .setSelectedItem(rpt.getServiceStatus());
            view.getEndDateField()       .setText(rpt.getEndDate().toString());
            view.getEndTimeField()       .setText(rpt.getEndTime().toString());
            view.getFeedbackArea()       .setText(rpt.getFeedback());

        } catch (RemoteException | SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Error loading report or service details:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            view.dispose();
        }
    }

    private void setupListeners() {
        view.getGoBackButton().addActionListener(e -> {
            view.dispose();
            new AdminDashboardController(clientModel, serverIP);
        });
    }
}