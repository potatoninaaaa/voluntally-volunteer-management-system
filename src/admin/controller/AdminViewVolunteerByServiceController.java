package admin.controller;

import admin.model.ServiceImpl;
import admin.model.Volunteers;
import admin.view.AdminViewVolunteerView;
import connection.ClientModel;

import javax.swing.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AdminViewVolunteerByServiceController {
    private AdminViewVolunteerView view;
    private List<Volunteers> masterList;
    private List<Volunteers> workingList;
    private final int serviceId;
    private final ClientModel clientModel;
    private final String serverIP;

    public AdminViewVolunteerByServiceController(ClientModel clientModel,
                                                 String serverIP,
                                                 int serviceId) {
        this.clientModel = clientModel;
        this.serverIP     = serverIP;
        this.serviceId    = serviceId;

        clientModel.connectToServer(serverIP);

        List<Volunteers> tmp;
        try {
            tmp = new ServiceImpl().fetchVolunteersByService(serviceId);
        } catch (SQLException ex) {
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
        view.getSortByComboBox().removeAllItems();
        view.getSortByComboBox().addItem("Volunteer ID");
        view.getSortByComboBox().addItem("First Name");
        view.getSortByComboBox().addItem("Last Name");
        view.loadVolunteers(workingList);

        initController();
    }

    private void initController() {
        view.getSearchBtn().addActionListener(e -> applySearch());
        view.getSortByComboBox().addActionListener(e -> applySort());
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
                    .filter(v -> String.valueOf(v.getVolunteerID()).matches(regex) ||
                            v.getVolunteerName().matches(regex) ||
                            v.getContactInfo().matches(regex) ||
                            String.valueOf(v.getAge()).matches(regex) ||
                            v.getGender().matches(regex) ||
                            v.getAddress().matches(regex))
                    .toList();
        }
        view.loadVolunteers(workingList);
    }

    private void applySort() {
        String criterion = (String) view.getSortByComboBox().getSelectedItem();
        Comparator<Volunteers> cmp;

        switch (criterion) {
            case "First Name" -> cmp = Comparator.comparing(
                    v -> getNamePart(v.getVolunteerName(), 0),
                    String.CASE_INSENSITIVE_ORDER);
            case "Last Name" -> cmp = Comparator.comparing(
                    v -> getNamePart(v.getVolunteerName(),
                            v.getVolunteerName().trim().split("\\s+").length - 1),
                    String.CASE_INSENSITIVE_ORDER);
            default /* Volunteer ID */ -> cmp = Comparator.comparingInt(Volunteers::getVolunteerID);
        }

        workingList.sort(cmp);
        view.loadVolunteers(workingList);
    }

    /** Utility: split full name by whitespace and pick the part at `partIndex`. */
    private String getNamePart(String fullName, int partIndex) {
        String[] parts = fullName.trim().split("\\s+");
        return (partIndex >= 0 && partIndex < parts.length) ? parts[partIndex] : "";
    }
}