package admin.view;

import admin.model.Service;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminServicesView extends JFrame {
    private JTable servicesTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchBtn, createServiceBtn;
    private JComboBox<String> sortComboBox;

    public AdminServicesView() {
        setTitle("VolunTally - Services");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Header Panel (consistent with other views)
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Action Panel
        JPanel actionPanel = new JPanel(new BorderLayout());
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Sort components
        String[] sortOptions = {"Service ID", "Name", "Category", "Status"};
        sortComboBox = new JComboBox<>(sortOptions);

        // Search components
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");

        // Create Service button
        createServiceBtn = new JButton("Create New Service");

        // Table setup
        String[] columns = {"ID", "Service Name", "Category", "Location", "Start Date", "End Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        servicesTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(servicesTable);

        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(63, 94, 56));
        panel.setPreferredSize(new Dimension(1100, 70));

        // Branding (same as other views)
        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JLabel titleLabel = new JLabel("<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitleLabel = new JLabel("Admin - Services");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(Color.WHITE);
        branding.add(titleLabel);
        branding.add(subtitleLabel);

        panel.add(branding, BorderLayout.WEST);
        return panel;
    }

    // Getters for controller access
    public JButton getCreateServiceBtn() { return createServiceBtn; }
    public JTextField getSearchField() { return searchField; }
    public JButton getSearchBtn() { return searchBtn; }
    public JComboBox<String> getSortComboBox() { return sortComboBox; }

    // Update table data
    public void loadServices(List<Service> services) {
        tableModel.setRowCount(0);

        for (Service service : services) {
            Object[] row = {
                    service.getServiceID(),
                    service.getServiceName(),
                    service.getCategoryName(),
                    service.getLocation(),
                    service.getStartDate(),
                    service.getEndDate(),
                    service.getServiceStatus()
            };
            tableModel.addRow(row);
        }
    }
}
