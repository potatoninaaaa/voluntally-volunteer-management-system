package coordinator.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class CoordinatorVolunteersListView extends JFrame {
    private JTable volunteersTable;
    public DefaultTableModel tableModel;
    private JComboBox<String> sortByCombo;
    private JTextField searchField;
    private Color primaryGreen = new Color(71, 117, 76);
    private Color primaryYellow = new Color(255, 204, 0);
    public JButton servicesLink, logoutLink, history;
    private JButton backButton;
    private JButton searchButton;

    public CoordinatorVolunteersListView() {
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
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sortByCombo = new JComboBox<>(new String[] {
                "Sort by: Volunteer ID (A-Z)",
                "Sort by: Volunteer ID (Z-A)",
                "Sort by: Name (A-Z)",
                "Sort by: Name (Z-A)",
                "Sort by: Age (Youngest first)",
                "Sort by: Age (Oldest first)",
                "Sort by: Gender (A-Z)",
                "Sort by: Address (A-Z)"
        });
        searchField = new JTextField(20);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        searchButton = new JButton("Search");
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
        volunteersTable.setForeground(Color.WHITE);
        volunteersTable.setFont(new Font("Arial", Font.PLAIN, 14));
        volunteersTable.getTableHeader().setBackground(primaryGreen);
        volunteersTable.getTableHeader().setForeground(Color.WHITE);
        volunteersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(volunteersTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        // Back button below title and controls
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        backButton = new JButton("Back");
        backButton.setBackground(primaryYellow);
        backButton.setFocusPainted(false);
        backPanel.add(backButton);
        backPanel.setOpaque(false);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane.setPreferredSize(new Dimension(900, 300));
        mainContent.add(scrollPane, BorderLayout.CENTER);
        mainContent.add(backPanel, BorderLayout.SOUTH);

        add(mainContent, BorderLayout.CENTER);
        setVisible(true);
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

        servicesLink = new JButton("Services Assigned");
        styleHeaderButton(servicesLink, true);

        history = new JButton("History");
        styleHeaderButton(history, false);

        logoutLink = new JButton("Logout");
        styleHeaderButton(logoutLink, false);

        nav.add(servicesLink);
        nav.add(history);
        nav.add(Box.createHorizontalStrut(20));
        nav.add(logoutLink);

        header.add(nav, BorderLayout.EAST);
        return header;
    }

    private void styleHeaderButton(JButton button, boolean isActive) {
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(isActive ? primaryYellow : Color.WHITE);
    }

    public JComboBox<String> getSortByCombo() {
        return sortByCombo;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getSearchButton() {
        return searchButton;
    }

    public JTextField getSearchField() {
        return searchField;
    }
}