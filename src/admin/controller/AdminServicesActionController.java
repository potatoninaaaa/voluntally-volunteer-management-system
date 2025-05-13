package admin.controller;

import admin.interfaces.ServiceRemote;
import admin.model.Service;
import admin.view.AdminServicesActionView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.List;

public class AdminServicesActionController {
    private final AdminServicesActionView view;
    private final ClientModel clientModel;
    private final ServiceRemote serviceStub;
    private final int serviceId;
    private final String serverIP;

    public AdminServicesActionController(ClientModel clientModel, String serverIP, int serviceId) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.serviceId   = serviceId;

        try {
            this.serviceStub = clientModel.getServiceStub();
        } catch (Exception e) {
            throw new RuntimeException("Failed to lookup ServiceRemote stub", e);
        }

        this.view = new AdminServicesActionView();
        loadServiceDetails();
        setupButtonListeners();
        view.setVisible(true);
    }

    private void loadServiceDetails() {
        try {
            Service svc = serviceStub.getServiceById(serviceId);
            if (svc == null) {
                JOptionPane.showMessageDialog(view,
                        "Service #" + serviceId + " not found.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                view.dispose();
                return;
            }

            List<String> beneficiaries = serviceStub.getBeneficiaries(serviceId);
            int volCount = serviceStub.getVolunteerCount(serviceId);
            String duration = serviceStub.getServiceDuration(serviceId);

            view.setServiceDetails(
                    svc.getServiceID(),
                    svc.getServiceName(),
                    svc.getServiceStatus(),
                    svc.getCoordinatorID(),
                    svc.getCategoryName(),
                    svc.getLocation(),
                    svc.getStartDate().toString(),
                    svc.getStartTime().toLocalDateTime().toLocalTime().toString(),
                    svc.getEndDate().toString(),
                    svc.getEndTime().toLocalDateTime().toLocalTime().toString(),
                    beneficiaries,
                    duration,
                    volCount
            );

        } catch (RemoteException | SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Error loading service details:\n" + ex.getMessage(),
                    "Remote/DB Error", JOptionPane.ERROR_MESSAGE);
            view.dispose();
        }
    }

    private void setupButtonListeners() {
        view.getGoBackButton().addActionListener(e -> {
            view.dispose();
            new AdminServicesController(clientModel, serverIP);
        });
        view.getViewVolunteersBtn().addActionListener(e -> {
            view.dispose();
            new AdminViewVolunteerByServiceController(clientModel, serverIP, serviceId);
        });
        view.getEditServiceBtn().addActionListener(e -> {
            view.dispose();
            new AdminEditServiceController(clientModel, serverIP, serviceId);
        });
        view.getAddBeneficiaryBtn().addActionListener(e -> {
            new AdminCreateBeneficiaryController(
                    clientModel,
                    serverIP,
                    serviceId,
                    () -> SwingUtilities.invokeLater(this::loadServiceDetails)
            );
        });
        view.getViewReportBtn().addActionListener(e -> {
            view.dispose();
            new AdminViewCompletionReportController(clientModel, serverIP, serviceId);
        });
        view.getDeleteServiceBtn().addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    view,
                    "Delete service #" + serviceId + "? This is irreversible.",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (choice == JOptionPane.YES_OPTION) {
                deleteService();
            }
        });
        // Nav bar listeners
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
    }

    private void deleteService() {
        try {
            boolean deleted = serviceStub.deleteServiceById(serviceId);
            if (deleted) {
                JOptionPane.showMessageDialog(view,
                        "Service deleted successfully.",
                        "Deleted", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();
                new AdminServicesController(clientModel, serverIP);
            } else {
                JOptionPane.showMessageDialog(view,
                        "Service could not be deleted.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (RemoteException | SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Error deleting service:\n" + ex.getMessage(),
                    "Remote/DB Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalStateException ise) {
            JOptionPane.showMessageDialog(view,
                    ise.getMessage(),
                    "Cannot Delete Service", JOptionPane.WARNING_MESSAGE);
        }
    }
}