package coordinator.controller;

import connection.ClientModel;
import coordinator.interfaces.Coordinator;
import coordinator.interfaces.CoordinatorLogin;
import coordinator.model.Coordinators;
import coordinator.model.ServiceModel;
import coordinator.view.CoordinatorServicesAssignedView;

import javax.swing.*;
import java.rmi.RemoteException;
import java.util.List;

public class CoordinatorServicesAssignedController {
    public Coordinator coordinator;
    private Coordinators currentCoordinator;
    public ClientModel clientModel;
    private String serverIP, coordEmail;
    private CoordinatorServicesAssignedView coordinatorServicesAssignedView;

    public CoordinatorServicesAssignedController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP = serverIP;
        this.coordinatorServicesAssignedView = new CoordinatorServicesAssignedView();

        if (clientModel.connectToServer(serverIP)) {
            this.coordinator = clientModel.getCoordinator();
            try {
                List<ServiceModel> services = coordinator.getCoordinatorServices(coordEmail);
                coordinatorServicesAssignedView.displayServices(services);
            } catch (RemoteException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Failed to fetch services.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Server connection failed: " + serverIP);
        }


    }

    public void setCoordEmail(String coordEmail) {
        this.coordEmail = coordEmail;
    }

    public void setCoordinator(Coordinators coordinator) {this.currentCoordinator = coordinator;}
}
//public class ServiceController {
//    private ServicesView servicesView;
//    private List<ServiceModel> services;
//
//    public ServiceController(ServicesView view) {
//        this.servicesView = view;
//        this.services = new ArrayList<>();
//        initializeListeners();
//        loadServices();
//    }
//
//    private void initializeListeners() {
//        servicesView.addVolunteersListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                // Get selected service and show volunteers
//                ServiceModel selectedService = getSelectedService();
//                if (selectedService != null) {
//                    showVolunteers(selectedService);
//                }
//            }
//        });
//
//        servicesView.addReportListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                // Get selected service and show completion report
//                ServiceModel selectedService = getSelectedService();
//                if (selectedService != null) {
//                    showCompletionReport(selectedService);
//                }
//            }
//        });
//    }
//
//    private void loadServices() {
//        // TODO: Load services from database
//        // For now, adding sample data
//        List<String> beneficiaries1 = new ArrayList<>();
//        beneficiaries1.add("1. Local School");
//        beneficiaries1.add("2. Youth Center");
//        beneficiaries1.add("3. Literacy Advocates");
//
//        ServiceModel service1 = new ServiceModel(
//                "222001", "Youth Literacy Program", "Education", "City Library",
//                "2025-03-01", "09:00:00", "2025-03-15", "15:00:00",
//                "Completed", beneficiaries1);
//        services.add(service1);
//
//        List<String> beneficiaries2 = new ArrayList<>();
//        beneficiaries2.add("1. Blood Bank");
//        beneficiaries2.add("2. Elderly Support Group");
//
//        ServiceModel service2 = new ServiceModel(
//                "222006", "Senior Care Support", "Elderly Care", "Elderly Center",
//                "2023-09-05", "08:00:00", "2023-09-15", "12:00:00",
//                "Completed", beneficiaries2);
//        services.add(service2);
//
//        // Display services in view
//        displayServices();
//    }
//
//    private void displayServices() {
//        for (ServiceModel service : services) {
//            servicesView.addServiceCard(
//                    service.getServiceId(),
//                    service.getServiceName(),
//                    service.getCategory(),
//                    service.getLocation(),
//                    service.getStartDate(),
//                    service.getStartTime(),
//                    service.getEndDate(),
//                    service.getEndTime(),
//                    service.getStatus(),
//                    service.getBeneficiaries());
//        }
//    }
//
//    private ServiceModel getSelectedService() {
//        // TODO: Implement service selection logic
//        return services.get(0); // For demonstration
//    }
//
//    private void showVolunteers(ServiceModel service) {
//        VolunteersListView volunteersView = new VolunteersListView(service.getServiceId(), service.getServiceName());
//        // TODO: Load actual volunteer data
//        volunteersView.addVolunteer("000001", "Hannah Parayno", "hannahp@gmail.com", 24, "Female",
//                "123 Green St, Cambridge");
//        volunteersView.addVolunteer("000002", "Maurice Tay-Og", "mgamao@gmail.com", 29, "Male",
//                "456 Oak Ave, Netherlands");
//        volunteersView.addVolunteer("000003", "Nina Padua", "ninap@gmail.com", 35, "Female", "789 Pine Rd, La Union");
//        volunteersView.setVisible(true);
//    }
//
//    private void showCompletionReport(ServiceModel service) {
//        CompletionReportView reportView = new CompletionReportView();
//        reportView.setServiceData(
//                service.getServiceId(),
//                "333001", // Coordinator ID
//                service.getServiceName(),
//                "111001", // Category ID
//                service.getStatus(),
//                service.getEndDate(),
//                service.getEndTime());
//        reportView.setVisible(true);
//    }
//}