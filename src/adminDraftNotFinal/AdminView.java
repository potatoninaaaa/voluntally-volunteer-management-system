package adminDraftNotFinal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AdminView extends JFrame {
    private JTable serviceTable;
    private JTextField searchField;
    private JButton createServiceButton, createCategoryButton;
    private JComboBox<String> sortDropdown;
    private DefaultTableModel tableModel;

    // Constructor
    public AdminView() {
        setTitle("VolunTally - adminDraftNotFinal.Admin");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top panel setup
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 88, 66));
        topPanel.setPreferredSize(new Dimension(1000, 60));

        JLabel logoLabel = new JLabel("  Voluntally", JLabel.LEFT);
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        topPanel.add(logoLabel, BorderLayout.WEST);

        JPanel navPanel = new JPanel();
        navPanel.setBackground(new Color(63, 88, 66));

        String[] navItems = {"Services", "interfaces.Volunteers", "Coordinators", "Category"};
        for (String item : navItems) {
            JButton navButton = new JButton(item);
            navButton.setFocusPainted(false);
            navButton.setForeground(Color.WHITE);
            navButton.setBackground(new Color(63, 88, 66));
            navButton.setBorderPainted(false);
            navButton.setFont(new Font("SansSerif", Font.BOLD, 14));
            navPanel.add(navButton);
        }
        topPanel.add(navPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel setup (with Table and buttons)
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.add(new JLabel("Listed Services:   Sort by:"));

        sortDropdown = new JComboBox<>(new String[]{"adminDraftNotFinal.Service ID", "adminDraftNotFinal.Service Name", "Status"});
        controlPanel.add(sortDropdown);

        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(200, 30));
        controlPanel.add(searchField);
        JButton searchButton = new JButton("Search");
        controlPanel.add(searchButton);

        createServiceButton = new JButton("Create adminDraftNotFinal.Service");
        createCategoryButton = new JButton("Create Category");
        controlPanel.add(createServiceButton);
        controlPanel.add(createCategoryButton);

        centerPanel.add(controlPanel, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {
                "adminDraftNotFinal.Service ID", "adminDraftNotFinal.Service Name", "Category ID", "Coordinator ID", "Location",
                "Start Date", "Start Time", "End Date", "End Time", "Status", "Action"
        };
        tableModel = new DefaultTableModel(columnNames, 0);
        serviceTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(serviceTable);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Populate the table with data from the database
        loadServicesFromDatabase();

        // Create adminDraftNotFinal.Service button logic
        createServiceButton.addActionListener(e -> createService());

        setVisible(true);
    }

    // Method to load services from the database
    private void loadServicesFromDatabase() {
        String query = "SELECT serviceID, serviceName, categoryID, coordinatorID, location, startDate, startTime, endDate, endTime, serviceStatus FROM services";

        try (Connection connection = MySQLConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            // Clear the existing data in the table
            tableModel.setRowCount(0);  // Ensure old data is removed before loading new data

            // Populate table with data from the database
            while (resultSet.next()) {
                String serviceId = resultSet.getString("serviceID");
                String serviceName = resultSet.getString("serviceName");
                int categoryId = resultSet.getInt("categoryID");
                int coordinatorId = resultSet.getInt("coordinatorID");
                String location = resultSet.getString("location");
                Date startDate = resultSet.getDate("startDate");
                String startTime = resultSet.getString("startTime");
                Date endDate = resultSet.getDate("endDate");
                String endTime = resultSet.getString("endTime");
                String serviceStatus = resultSet.getString("serviceStatus");

                // Add the data as a new row in the table model
                Object[] row = {serviceId, serviceName, categoryId, coordinatorId, location, startDate, startTime, endDate, endTime, serviceStatus, ""};
                tableModel.addRow(row);  // Add row to table model
                System.out.println(serviceId + " " + serviceName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to load services from the database.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method to create a new service
    private void createService() {
        JTextField serviceNameField = new JTextField(20);
        JTextField categoryIdField = new JTextField(20);
        JTextField coordinatorIdField = new JTextField(20);
        JTextField locationField = new JTextField(20);
        JTextField startDateField = new JTextField(20); // Format: YYYY-MM-DD
        JTextField startTimeField = new JTextField(20); // Format: HH:MM
        JTextField endDateField = new JTextField(20);   // Format: YYYY-MM-DD
        JTextField endTimeField = new JTextField(20);   // Format: HH:MM
        JTextField statusField = new JTextField(20);

        JPanel panel = new JPanel(new GridLayout(9, 2));
        panel.add(new JLabel("adminDraftNotFinal.Service Name:")); panel.add(serviceNameField);
        panel.add(new JLabel("Category ID:")); panel.add(categoryIdField);
        panel.add(new JLabel("Coordinator ID:")); panel.add(coordinatorIdField);
        panel.add(new JLabel("Location:")); panel.add(locationField);
        panel.add(new JLabel("Start Date (YYYY-MM-DD):")); panel.add(startDateField);
        panel.add(new JLabel("Start Time (HH:MM):")); panel.add(startTimeField);
        panel.add(new JLabel("End Date (YYYY-MM-DD):")); panel.add(endDateField);
        panel.add(new JLabel("End Time (HH:MM):")); panel.add(endTimeField);
        panel.add(new JLabel("Status:")); panel.add(statusField);

        int option = JOptionPane.showConfirmDialog(this, panel, "Enter adminDraftNotFinal.Service Details", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                String serviceName = serviceNameField.getText();
                int categoryId = Integer.parseInt(categoryIdField.getText());
                int coordinatorId = Integer.parseInt(coordinatorIdField.getText());
                String location = locationField.getText();
                Date startDate = Date.valueOf(startDateField.getText()); // java.sql.Date
                String startTime = startTimeField.getText();
                Date endDate = Date.valueOf(endDateField.getText());
                String endTime = endTimeField.getText();
                String status = statusField.getText();

                String insertQuery = "INSERT INTO services (serviceName, categoryID, coordinatorID, location, startDate, startTime, endDate, endTime, serviceStatus) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                try (Connection connection = MySQLConnection.getConnection();
                     PreparedStatement statement = connection.prepareStatement(insertQuery)) {

                    statement.setString(1, serviceName);
                    statement.setInt(2, categoryId);
                    statement.setInt(3, coordinatorId);
                    statement.setString(4, location);
                    statement.setDate(5, startDate);
                    statement.setString(6, startTime);
                    statement.setDate(7, endDate);
                    statement.setString(8, endTime);
                    statement.setString(9, status);

                    int rowsAffected = statement.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(this, "adminDraftNotFinal.Service created successfully.");
                        loadServicesFromDatabase();  // Reload services
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to create service.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Invalid input or database error.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public JButton getCreateServiceButton() {
        return createServiceButton;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdminView view = new AdminView();
            new AdminController(view);
        });
    }
}