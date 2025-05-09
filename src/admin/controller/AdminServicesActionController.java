package admin.controller;

import admin.model.Service;
import admin.model.ServiceImpl;
import admin.view.AdminServicesActionView;
import connection.ClientModel;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class AdminServicesActionController {
    private final AdminServicesActionView view;
    private final ClientModel clientModel;
    private final String serverIP;
    private final int serviceId;
    private final ServiceImpl serviceDao;

    public AdminServicesActionController(ClientModel clientModel, String serverIP, int serviceId) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.serviceId   = serviceId;
        this.view        = new AdminServicesActionView();
        this.serviceDao  = new ServiceImpl();

        loadServiceDetails();
        setupButtonListeners();
    }

    private void loadServiceDetails() {
        try {
            Service svc = serviceDao.getServiceById(serviceId);
            if (svc == null) {
                JOptionPane.showMessageDialog(view,
                        "Service #" + serviceId + " not found.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                view.dispose();
                return;
            }
            List<String> beneficiaries = serviceDao.getBeneficiaries(serviceId);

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
                    svc.getServiceDuration(),
                    svc.getVolunteerCount()
            );
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Error loading service details:\n" + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            view.dispose();
        }
    }

    private void setupButtonListeners() {
        view.getGoBackButton().addActionListener(e -> {
            view.dispose();
            new AdminDashboardController(clientModel, serverIP);
        });
        view.getViewVolunteersBtn().addActionListener(e -> {
            view.dispose();
            new AdminViewVolunteerByServiceController(clientModel, serverIP, serviceId);
        });
        view.getEditServiceBtn().addActionListener(e -> {
            view.dispose();
            new AdminEditServiceController(clientModel, serverIP, serviceId);
        });
        view.getViewReportBtn().addActionListener(e ->{
            view.dispose();
                new AdminViewCompletionReportController(clientModel, serverIP, serviceId);
        });
        // Delete service
        view.getDeleteServiceBtn().addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    view,
                    "Delete service #" + serviceId + "? \n Note: This is irreversible and permanent.",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (choice == JOptionPane.YES_OPTION) {
                deleteService();
            }
        });

        view.getServicesButton().addActionListener(e -> {
            view.dispose();
            new AdminDashboardController(clientModel, serverIP);
        });

        view.getVolunteersButton().addActionListener(e -> {
            view.dispose();
            new AdminVolunteersController(clientModel, serverIP);
        });

        // Coordinators
        view.getCoordinatorsButton().addActionListener(e -> {
            view.dispose();
            new AdminCoordinatorsController(clientModel, serverIP);
        });

        // Category
        view.getCategoryButton().addActionListener(e -> {
            view.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });

        // Completion Report
        view.getReportButton().addActionListener(e -> {
            view.dispose();
            new AdminCompletionReportController(clientModel, serverIP);
        });
    }

    private void deleteService() {
        try {
            boolean deleted = serviceDao.deleteServiceById(serviceId);
            if (deleted) {
                JOptionPane.showMessageDialog(view,
                        "Service deleted successfully.",
                        "Deleted", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();
                // back to the services list
                new AdminDashboardController(clientModel, serverIP);
            } else {
                // unlikely: service not found or zero rows
                JOptionPane.showMessageDialog(view,
                        "Service could not be deleted.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalStateException ise) {
            // thrown when there are active volunteers or service is not Completed/Cancelled
            JOptionPane.showMessageDialog(view,
                    ise.getMessage(),
                    "Cannot Delete Service",
                    JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Error deleting service:\n" + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}