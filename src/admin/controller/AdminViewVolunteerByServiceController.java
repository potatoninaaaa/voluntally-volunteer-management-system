package admin.controller;

import admin.interfaces.ServiceRemote;
import admin.model.Volunteers;
import admin.view.AdminViewVolunteerView;
import connection.ClientModel;

import javax.swing.*;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdminViewVolunteerByServiceController {
    private AdminViewVolunteerView view;
    private List<Volunteers> masterList;
    private List<Volunteers> workingList;
    private final int serviceId;
    private final ClientModel clientModel;
    private final String serverIP;
    private final ServiceRemote serviceStub;

    public AdminViewVolunteerByServiceController(
            ClientModel clientModel,
            String serverIP,
            int serviceId
    ) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.serviceId   = serviceId;

        // Lookup the remote Service stub
        try {
            this.serviceStub = clientModel.getServiceStub();
        } catch (Exception e) {
            throw new RuntimeException("Could not lookup ServiceRemote stub", e);
        }

        // Fetch volunteers via RMI
        List<Volunteers> tmp;
        try {
            tmp = serviceStub.fetchVolunteersByService(serviceId);
        } catch (RemoteException | SQLException ex) {
            ex.printStackTrace();
            tmp = new ArrayList<>();
        }

        if (tmp.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "There are no registered volunteers for this service.",
                    "No Volunteers",
                    JOptionPane.INFORMATION_MESSAGE
            );
            // return to services list
            new AdminServicesController(clientModel, serverIP);
            return;
        }

        this.masterList  = tmp;
        this.workingList = new ArrayList<>(masterList);

        this.view = new AdminViewVolunteerView(this);
        view.loadVolunteers(workingList);

        initController();
    }

    private void initController() {
        view.getSearchBtn().addActionListener(e -> applySearch());
        view.getServicesButton().addActionListener(e -> {
            view.dispose();
            new AdminServicesController(clientModel, serverIP);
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

    private void applySearch() {
        String text = view.getSearchField().getText().trim();
        if (text.isEmpty()) {
            workingList = new ArrayList<>(masterList);
        } else {
            String regex = "(?i).*" + text + ".*";
            workingList = masterList.stream()
                    .filter(v ->
                            String.valueOf(v.getVolunteerID()).matches(regex)
                                    || v.getVolunteerName().matches(regex)
                                    || v.getContactInfo().matches(regex)
                                    || String.valueOf(v.getAge()).matches(regex)
                                    || v.getGender().matches(regex)
                                    || v.getAddress().matches(regex)
                    )
                    .collect(Collectors.toList());
        }
        view.loadVolunteers(workingList);
    }
}