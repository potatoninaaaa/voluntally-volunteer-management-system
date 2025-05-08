package admin.view;

import admin.controller.AdminViewVolunteerByServiceController;
import admin.model.Volunteers;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;
import java.util.List;

public class AdminViewVolunteerView extends JFrame {
    private JTable volunteerTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchBtn;
    private JComboBox<String> sortByComboBox;
    private TableRowSorter<DefaultTableModel> sorter;
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;
    private AdminViewVolunteerByServiceController controller;

    public AdminViewVolunteerView(AdminViewVolunteerByServiceController controller) {
        this.controller = controller;
        setTitle("VolunTally - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top branding and navigation
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JLabel titleLabel = new JLabel("<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(255, 215, 0));

        JLabel subtitleLabel = new JLabel("Admin");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));

        branding.add(titleLabel);
        branding.add(subtitleLabel);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);

        servicesButton = createNavButton("Services", Color.WHITE);
        volunteersButton = createNavButton("Volunteers", new Color(255, 203, 5));
        coordinatorsButton = createNavButton("Coordinators", Color.WHITE);
        categoryButton = createNavButton("Category", Color.WHITE);
        reportButton = createNavButton("Completion Report", Color.WHITE);

        navPanel.add(servicesButton);
        navPanel.add(volunteersButton);
        navPanel.add(coordinatorsButton);
        navPanel.add(categoryButton);
        navPanel.add(reportButton);

        topPanel.add(branding, BorderLayout.WEST);
        topPanel.add(navPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Action panel with sort & search
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        actionPanel.setBackground(Color.WHITE);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel heading = new JLabel("Registered Volunteers on the Specific Service:");
        heading.setFont(new Font("SansSerif", Font.BOLD, 18));
        actionPanel.add(heading);

        JLabel sortLabel = new JLabel("Sort by: ");
        sortLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        actionPanel.add(sortLabel);

        sortByComboBox = new JComboBox<>(new String[]{"Volunteer ID", "First Name", "Last Name"});
        sortByComboBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        sortByComboBox.addActionListener(e -> updateSortOrder());
        actionPanel.add(sortByComboBox);

        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(220, 35));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        actionPanel.add(searchField);

        searchBtn = new JButton("\uD83D\uDD0D Search");
        searchBtn.setBackground(new Color(255, 235, 175));
        searchBtn.setFocusPainted(false);
        searchBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        actionPanel.add(searchBtn);

        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(actionPanel, BorderLayout.NORTH);

        // Table setup
        String[] columns = {"Volunteer ID", "Volunteer Name", "Email Address", "Age", "Gender", "Address"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        volunteerTable = new JTable(tableModel);
        volunteerTable.setRowHeight(40);
        volunteerTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        volunteerTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        // Center align ID and numeric columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        volunteerTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        volunteerTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(volunteerTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);

        // Initialize sorter for table filtering & sorting
        sorter = new TableRowSorter<>(tableModel);
        volunteerTable.setRowSorter(sorter);

        // Search button action for filtering
        searchBtn.addActionListener(e -> {
            String text = searchField.getText();
            if (text.trim().length() == 0) {
                sorter.setRowFilter(null);
            } else {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
            }
        });

        setVisible(true);
    }

    private void updateSortOrder() {
        sorter.setComparator(0, Comparator.comparingInt(o -> Integer.parseInt(o.toString())));
        sorter.sort();
    }

    private JButton createNavButton(String text, Color foreground) {
        JButton button = new JButton(text);
        button.setForeground(foreground);
        button.setBackground(new Color(63, 94, 56));
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        return button;
    }

    // Public getters for controller wiring
    public JTable getVolunteerTable() { return volunteerTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JTextField getSearchField() { return searchField; }
    public JButton getSearchBtn() { return searchBtn; }
    public JComboBox<String> getSortByComboBox() { return sortByComboBox; }
    public JButton getServicesButton() { return servicesButton; }
    public JButton getVolunteersButton() { return volunteersButton; }
    public JButton getCoordinatorsButton() { return coordinatorsButton; }
    public JButton getCategoryButton() { return categoryButton; }
    public JButton getReportButton() { return reportButton; }

    // Method to load volunteers into table
    public void loadVolunteers(List<Volunteers> volunteersList) {
        tableModel.setRowCount(0);
        for (Volunteers v : volunteersList) {
            tableModel.addRow(new Object[]{
                    v.getVolunteerID(),
                    v.getVolunteerName(),
                    v.getAddress(),
                    v.getAge(),
                    v.getGender(),
                    v.getAddress()
            });
        }
    }
}