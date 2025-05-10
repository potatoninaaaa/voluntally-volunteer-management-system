package admin.view;

import admin.controller.AdminVolunteersController;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;

public class AdminVolunteersView extends JFrame {
    private JTable volunteerTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchBtn;
    private JComboBox<String> sortComboBox;
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;
    private AdminVolunteersController controller;

    public AdminVolunteersView(AdminVolunteersController controller) {
        this.controller = controller;
        setTitle("VolunTally - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header and navigation buttons code (unchanged)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JLabel titleLabel = new JLabel(
                "<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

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

        // Action panel with sort and search fields
        JPanel actionPanel = new JPanel(new BorderLayout());
        actionPanel.setBackground(new Color(245, 247, 242));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel sortLabel = new JLabel("All Registered Volunteers:");
        sortLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        // Sort options
        String[] sortOptions = {
                "Volunteer ID Ascending",
                "Volunteer ID Descending",
                "Volunteer Name Ascending",
                "Volunteer Name Descending"
        };

        sortComboBox = new JComboBox<>(sortOptions);
        sortComboBox.setFont(new Font("SansSerif", Font.PLAIN, 15));
        sortComboBox.setPreferredSize(new Dimension(220, 35));
        sortComboBox.addActionListener(e -> controller.sortVolunteers(sortComboBox.getSelectedIndex()));

        // LEFT side: label + combo box
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPanel.setBackground(new Color(245, 247, 242));
        leftPanel.add(sortLabel);
        leftPanel.add(sortComboBox);

        // RIGHT side: search field + button
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setBackground(new Color(245, 247, 242));

        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(220, 35));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        searchField.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        searchField.setBackground(Color.WHITE);

        searchBtn = new JButton("🔍");
        searchBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        searchBtn.setPreferredSize(new Dimension(45, 35));
        searchBtn.setBackground(new Color(255, 203, 5));
        searchBtn.setBorder(BorderFactory.createEmptyBorder());
        searchBtn.setFocusPainted(false);
        searchBtn.setToolTipText("Search");

        rightPanel.add(searchField);
        rightPanel.add(searchBtn);

        actionPanel.add(leftPanel, BorderLayout.WEST);
        actionPanel.add(rightPanel, BorderLayout.EAST);

        String[] columns = { "Volunteer ID", "Name", "Contact Info", "Age", "Gender", "Address", "Password" };
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        volunteerTable = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? new Color(220, 235, 200) : new Color(245, 247, 242));
                } else {
                    c.setBackground(new Color(255, 255, 210));
                }
                return c;
            }
        };
        volunteerTable.setRowHeight(40);
        volunteerTable.setFont(new Font("SansSerif", Font.PLAIN, 15));
        volunteerTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        volunteerTable.getTableHeader().setBackground(new Color(142, 180, 120));
        volunteerTable.getTableHeader().setForeground(Color.WHITE);
        volunteerTable.setSelectionBackground(new Color(255, 255, 210));
        volunteerTable.setGridColor(Color.WHITE);
        volunteerTable.setShowGrid(true);

        JScrollPane scrollPane = new JScrollPane(volunteerTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 40, 30, 40));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.setBackground(new Color(245, 247, 242));

        centerPanel.add(actionPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);

        // Search functionality (Live filtering)
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        volunteerTable.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void update() {
                String text = searchField.getText().trim();
                if (text.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                update();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                update();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                update();
            }
        });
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

    public void addVolunteerToTable(Object[] rowData) {
        tableModel.addRow(rowData);
    }

    public void clearTable() {
        tableModel.setRowCount(0);
    }

    public JTable getVolunteerTable() {
        return volunteerTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getSearchBtn() {
        return searchBtn;
    }

    public JButton getServicesButton() {
        return servicesButton;
    }

    public JButton getVolunteersButton() {
        return volunteersButton;
    }

    public JButton getCoordinatorsButton() {
        return coordinatorsButton;
    }

    public JButton getCategoryButton() {
        return categoryButton;
    }

    public JComboBox<String> getSortComboBox() {
        return sortComboBox;
    }

    public JButton getReportButton() {
        return reportButton;
    }
}
