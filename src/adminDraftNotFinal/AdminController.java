package adminDraftNotFinal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class AdminController {
    private Admin adminStub;
    private AdminView view;

    public AdminController(AdminView view) {
        this.view = view;
        connectToRMI();
        initListeners();
        loadServices();
    }

    private void connectToRMI() {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            adminStub = (Admin) registry.lookup("adminService"); // Make sure the name matches the one used in server
            System.out.println("Connected to RMI adminDraftNotFinal.Admin adminDraftNotFinal.Service");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Failed to connect to RMI adminDraftNotFinal.Admin adminDraftNotFinal.Service", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void initListeners() {
        view.getCreateServiceButton().addActionListener(e -> showCreateServiceDialog());
    }

    private void loadServices() {
        try {
            DefaultTableModel model = view.getTableModel();
            model.setRowCount(0); // Clear table

            List<Service> services = adminStub.getAllServices();
            for (Service s : services) {
                String duration = s.getStartDate() + " to " + s.getEndDate();
                model.addRow(new Object[]{
                        s.getServiceID(),
                        s.getServiceName(),
                        s.getCoordinatorID(), // You can customize this to show actual coordinator names if needed
                        duration,
                        s.getServiceStatus(),
                        "View Details"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Failed to load services via RMI", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void showCreateServiceDialog() {
        JTextField nameField = new JTextField(20);
        JTextField categoryField = new JTextField(20);
        JTextField coordinatorField = new JTextField(20);
        JTextField locationField = new JTextField(20);
        JTextField startDateField = new JTextField(20); // format: yyyy-mm-dd
        JTextField startTimeField = new JTextField(20); // e.g. "09:00"
        JTextField endDateField = new JTextField(20);
        JTextField endTimeField = new JTextField(20);
        JTextField statusField = new JTextField(20);

        JPanel panel = new JPanel(new java.awt.GridLayout(0, 2));
        panel.add(new JLabel("adminDraftNotFinal.Service Name:")); panel.add(nameField);
        panel.add(new JLabel("Category ID:")); panel.add(categoryField);
        panel.add(new JLabel("Coordinator ID:")); panel.add(coordinatorField);
        panel.add(new JLabel("Location:")); panel.add(locationField);
        panel.add(new JLabel("Start Date (yyyy-mm-dd):")); panel.add(startDateField);
        panel.add(new JLabel("Start Time:")); panel.add(startTimeField);
        panel.add(new JLabel("End Date (yyyy-mm-dd):")); panel.add(endDateField);
        panel.add(new JLabel("End Time:")); panel.add(endTimeField);
        panel.add(new JLabel("Status:")); panel.add(statusField);

        int option = JOptionPane.showConfirmDialog(view, panel, "Create New adminDraftNotFinal.Service", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                Service service = new Service();
                service.setServiceName(nameField.getText());
                service.setCategoryID(Integer.parseInt(categoryField.getText()));
                service.setCoordinatorID(Integer.parseInt(coordinatorField.getText()));
                service.setLocation(locationField.getText());
                service.setStartDate(java.sql.Date.valueOf(startDateField.getText()));
                service.setStartTime(startTimeField.getText());
                service.setEndDate(java.sql.Date.valueOf(endDateField.getText()));
                service.setEndTime(endTimeField.getText());
                service.setServiceStatus(statusField.getText());

                boolean success = adminStub.createService(service);
                if (success) {
                    JOptionPane.showMessageDialog(view, "adminDraftNotFinal.Service created successfully!");
                    loadServices();
                } else {
                    JOptionPane.showMessageDialog(view, "Failed to create service.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view, "Invalid input. Please check all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
