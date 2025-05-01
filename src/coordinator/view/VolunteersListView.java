package coordinator.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class VolunteersListView extends JFrame {
    private JTable volunteersTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> sortByCombo;
    private JTextField searchField;
    private Color primaryGreen = new Color(71, 117, 76);
    private Color primaryYellow = new Color(255, 204, 0);

    public VolunteersListView(String serviceId, String serviceName) {
        setTitle("VolunTally");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        // Create main layout
        setLayout(new BorderLayout());

        // Create header
        JPanel headerPanel = createHeader();
        add(headerPanel, BorderLayout.NORTH);

        // Main content
        JPanel mainContent = new JPanel(new BorderLayout(20, 20));
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title and controls
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Registered Volunteers on the Specific Service:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(titleLabel, BorderLayout.WEST);

        // Search and sort panel
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sortByCombo = new JComboBox<>(new String[] { "Sort by: Volunteer ID" });
        searchField = new JTextField(20);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        JButton searchButton = new JButton("Search");
        searchButton.setBackground(primaryYellow);
        searchButton.setFocusPainted(false);

        controlsPanel.add(sortByCombo);
        controlsPanel.add(Box.createHorizontalStrut(10));
        controlsPanel.add(searchField);
        controlsPanel.add(searchButton);
        topPanel.add(controlsPanel, BorderLayout.EAST);

        mainContent.add(topPanel, BorderLayout.NORTH);

        // Table
        String[] columns = { "Volunteer ID", "VolunteerName", "Email Address", "Age", "Gender", "Address" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        volunteersTable = new JTable(tableModel);
        volunteersTable.setRowHeight(35);
        volunteersTable.setBackground(new Color(144, 190, 144));
        volunteersTable.setGridColor(Color.WHITE);
        volunteersTable.getTableHeader().setBackground(primaryGreen);
        volunteersTable.getTableHeader().setForeground(Color.WHITE);
        volunteersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(volunteersTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        mainContent.add(scrollPane, BorderLayout.CENTER);

        add(mainContent, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(primaryGreen);
        header.setPreferredSize(new Dimension(getWidth(), 60));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Logo
        JLabel logo = new JLabel("VolunTally");
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);
        header.add(logo, BorderLayout.WEST);

        // Navigation
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        nav.setBackground(primaryGreen);

        JLabel servicesLink = new JLabel("Services Assigned");
        servicesLink.setForeground(Color.WHITE);
        servicesLink.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel logoutLink = new JLabel("Logout");
        logoutLink.setForeground(Color.WHITE);
        logoutLink.setFont(new Font("Arial", Font.BOLD, 14));

        nav.add(servicesLink);
        nav.add(Box.createHorizontalStrut(20));
        nav.add(logoutLink);

        header.add(nav, BorderLayout.EAST);
        return header;
    }

    public void addVolunteer(String id, String name, String email, int age, String gender, String address) {
        tableModel.addRow(new Object[] { id, name, email, age, gender, address });
    }

    public void addSearchListener(ActionListener listener) {
        // TODO: Implement search functionality
    }

    public void addSortListener(ActionListener listener) {
        // TODO: Implement sort functionality
    }

    public String getSearchQuery() {
        return searchField.getText();
    }
}