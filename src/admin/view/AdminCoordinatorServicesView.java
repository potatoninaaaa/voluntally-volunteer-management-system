package admin.view;

import admin.model.Service;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import javax.swing.border.EmptyBorder;

public class AdminCoordinatorServicesView extends JFrame {
    private JTable servicesTable;
    private JButton backButton;
    private JTextField searchField;
    private JLabel nameLabel;
    private JLabel idLabel;

    public AdminCoordinatorServicesView(String coordinatorName, int coordinatorId) {
        setTitle("VolunTally - Coordinator Details");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel with green background
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(241, 242, 241));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(63, 94, 56));
        JLabel logo = new JLabel(
                "<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>");
        logo.setFont(new Font("SansSerif", Font.BOLD, 32));
        logo.setBorder(new EmptyBorder(10, 10, 0, 0));
        headerPanel.add(logo, BorderLayout.WEST);

        // Navigation (dummy, for look)
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);
        String[] navs = { "Services", "Volunteers", "Coordinators", "Category" };
        for (String nav : navs) {
            JLabel navLabel = new JLabel(nav);
            navLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
            navLabel.setForeground(nav.equals("Coordinators") ? new Color(255, 203, 5) : Color.WHITE);
            navPanel.add(navLabel);
        }
        headerPanel.add(navPanel, BorderLayout.EAST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Coordinator name and ID
        JPanel infoPanel = new JPanel();
        infoPanel.setBackground(new Color(241, 242, 241));
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        nameLabel = new JLabel(coordinatorName);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        nameLabel.setForeground(new Color(63, 94, 56));
        idLabel = new JLabel(String.valueOf(coordinatorId));
        idLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        idLabel.setForeground(new Color(63, 94, 56));
        infoPanel.add(nameLabel);
        infoPanel.add(idLabel);

        // Search bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(new Color(241, 242, 241));
        searchField = new JTextField(20);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        searchField.setPreferredSize(new Dimension(250, 35));
        JButton searchBtn = new JButton("\uD83D\uDD0D Search");
        searchBtn.setBackground(new Color(255, 235, 175));
        searchBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        searchBtn.setFocusPainted(false);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        JPanel infoSearchPanel = new JPanel(new BorderLayout());
        infoSearchPanel.setBackground(new Color(241, 242, 241));
        infoSearchPanel.add(infoPanel, BorderLayout.WEST);
        infoSearchPanel.add(searchPanel, BorderLayout.EAST);
        infoSearchPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        mainPanel.add(infoSearchPanel, BorderLayout.BEFORE_FIRST_LINE);

        // Table
        String[] columns = { "Service ID", "Service Name" };
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        servicesTable = new JTable(model);
        servicesTable.setRowHeight(35);
        servicesTable.setFont(new Font("SansSerif", Font.PLAIN, 16));
        servicesTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        servicesTable.getTableHeader().setBackground(new Color(144, 190, 144));
        servicesTable.getTableHeader().setForeground(Color.WHITE);
        servicesTable.setShowGrid(false);
        servicesTable.setIntercellSpacing(new Dimension(0, 0));
        JScrollPane scrollPane = new JScrollPane(servicesTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(new Color(241, 242, 241));
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // Back button
        backButton = new JButton("Back");
        backButton.setBackground(new Color(255, 203, 5));
        backButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        backButton.setFocusPainted(false);
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backPanel.setBackground(new Color(241, 242, 241));
        backPanel.add(backButton);
        mainPanel.add(backPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    public void loadServices(List<Service> services) { // Use java.util.List
        DefaultTableModel model = (DefaultTableModel) servicesTable.getModel();
        model.setRowCount(0);

        for (Service service : services) {
            Object[] row = {
                    service.getServiceID(),
                    service.getServiceName(),
                    service.getCategoryID(),
                    service.getLocation(),
                    service.getStartDate(),
                    service.getEndDate(),
                    service.getServiceStatus()
            };
            model.addRow(row);
        }
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JTable getServicesTable() {
        return servicesTable;
    }

    public JTextField getSearchField() {
        return searchField;
    }
}