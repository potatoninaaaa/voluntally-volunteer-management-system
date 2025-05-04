package coordinator.controller;

import connection.ClientModel;
import coordinator.interfaces.Coordinator;
import coordinator.model.CompletionReport;
import coordinator.model.ServiceModel;
import coordinator.view.CoordinatorCompletionReportView;
import javax.swing.*;
import java.rmi.RemoteException;
import java.time.LocalDate;
import java.time.LocalTime;

public class CoordinatorCompletionReportController {
    private CoordinatorCompletionReportView reportView;
    private ClientModel clientModel;
    private String serverIP;
    private String coordEmail;
    private ServiceModel selectedService;
    private Coordinator coordinator;

    public CoordinatorCompletionReportController(ClientModel clientModel, String serverIP, String coordEmail, ServiceModel selectedService) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordEmail = coordEmail;
        this.selectedService = selectedService;
        this.reportView = new CoordinatorCompletionReportView();
        reportView.setVisible(true);

        populateServiceDetails();
        setupListeners();
    }

    // Getter for coordinator email
    public String getCoordEmail() {
        return coordEmail;
    }

    // Setter for coordinator email
    public void setCoordEmail(String coordEmail) {
        this.coordEmail = coordEmail;
    }

    private void populateServiceDetails() {
        try {
            if (clientModel.connectToServer(serverIP)) {
                this.coordinator = clientModel.getCoordinator();

                coordinator.getCoordinatorServices(coordEmail);

                reportView.serviceIDField.setText(String.valueOf(selectedService.getServiceID()));
                reportView.serviceNameField.setText(selectedService.getServiceName());
                reportView.categoryIDField.setText(String.valueOf(selectedService.getCategoryID()));

                // Note: You'll need to get coordinator ID differently since getCoordinatorServices returns List<ServiceModel>
                // This is just a placeholder - implement according to your actual requirements
                reportView.coordinatorIDField.setText(""); // You might want to pass this from the previous controller

                reportView.endDateField.setText(selectedService.getEndDate());
                reportView.endTimeField.setText(selectedService.getEndTime());
                reportView.feedbackArea.setText("Feedback (maximum of 30 words)");
            }
        } catch (RemoteException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to fetch service details.");
        }
    }

    private void setupListeners() {
        reportView.addReportButton.addActionListener(e -> submitCompletionReport());
        reportView.goBackButton.addActionListener(e -> goBackToServices());
    }

    private void submitCompletionReport() {
        String serviceStatus = (String) reportView.statusComboBox.getSelectedItem();
        String endDate = reportView.endDateField.getText().trim();
        String endTime = reportView.endTimeField.getText().trim();

        if (serviceStatus.isEmpty() || endDate.isEmpty() || endTime.isEmpty()) {
            JOptionPane.showMessageDialog(reportView, "All fields must be filled.");
            return;
        }

        try {
            LocalDate.parse(endDate);
            LocalTime.parse(endTime);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(reportView, "Invalid date or time format.");
            return;
        }

        try {
            CompletionReport report = new CompletionReport();
            report.setServiceID(selectedService.getServiceID());
            // You'll need to properly set coordinator ID here
            report.setCoordinatorID(Integer.parseInt(reportView.coordinatorIDField.getText()));
            report.setServiceStatus(serviceStatus);
            report.setEndDate(endDate);
            report.setEndTime(endTime);
            report.setFeedback(""); // Coordinator can't edit feedback

            boolean success = coordinator.submitCompletionReport(report);

            if (success) {
                JOptionPane.showMessageDialog(reportView, "Completion report submitted successfully.");
                reportView.dispose();
                returnToServicesAssigned();
            } else {
                JOptionPane.showMessageDialog(reportView, "Failed to submit the report.");
            }
        } catch (RemoteException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(reportView, "Error while submitting report.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(reportView, "Invalid Coordinator ID format.");
        }
    }

    private void goBackToServices() {
        reportView.dispose();
        returnToServicesAssigned();
    }

    private void returnToServicesAssigned() {
        CoordinatorServicesAssignedController controller = new CoordinatorServicesAssignedController(clientModel, serverIP);
        controller.setCoordEmail(coordEmail); // Pass the email back
    }
}