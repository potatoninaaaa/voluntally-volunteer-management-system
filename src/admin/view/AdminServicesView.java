package admin.view;

import admin.controller.AdminServicesController;
import admin.model.Service;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.util.List;
import javax.swing.border.BevelBorder;

public class AdminServicesView extends JFrame {
    private JTable servicesTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchBtn, createServiceBtn, createCategoryBtn, logoutBtn;
    private JComboBox<String> sortComboBox;
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;

    public AdminServicesView(AdminServicesController controller) {
        setTitle("VolunTally - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Panel with branding and navigation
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

        servicesButton = createNavButton("Services", new Color(255, 203, 5));
        volunteersButton = createNavButton("Volunteers", Color.WHITE);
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

        // Action Panel with search and sort controls
        JPanel actionPanel = new JPanel(new BorderLayout());
        actionPanel.setBackground(new Color(245, 247, 242));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel sortLabel = new JLabel("Sort by:");
        sortLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        String[] sortOptions = {
                "Service ID Ascending",
                "Service ID Descending",
                "Service Name Ascending",
                "Service Name Descending"
        };

        sortComboBox = new JComboBox<>(sortOptions);
        sortComboBox.setFont(new Font("SansSerif", Font.PLAIN, 15));
        sortComboBox.setPreferredSize(new Dimension(220, 35));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPanel.setBackground(new Color(245, 247, 242));
        leftPanel.add(sortLabel);
        leftPanel.add(sortComboBox);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setBackground(new Color(245, 247, 242));

        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(220, 35));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.BLACK),
                        BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        searchField.setBackground(Color.WHITE);

        searchBtn = new JButton("🔍");
        searchBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        searchBtn.setPreferredSize(new Dimension(45, 35));
        searchBtn.setBackground(new Color(255, 203, 5));
        searchBtn.setBorder(BorderFactory.createEmptyBorder());
        searchBtn.setFocusPainted(false);
        searchBtn.setToolTipText("Search");

        createServiceBtn = new JButton("Create Service");
        createServiceBtn.setBackground(new Color(63, 94, 56));
        createServiceBtn.setForeground(Color.WHITE);
        createServiceBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        createServiceBtn.setFocusPainted(false);
        createServiceBtn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));

        createCategoryBtn = new JButton("Create Category");
        createCategoryBtn.setBackground(new Color(63, 94, 56));
        createCategoryBtn.setForeground(Color.WHITE);
        createCategoryBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        createCategoryBtn.setFocusPainted(false);
        createCategoryBtn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));

        logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(new Color(192, 57, 43));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));

        rightPanel.add(searchField);
        rightPanel.add(searchBtn);
        rightPanel.add(createServiceBtn);
        rightPanel.add(createCategoryBtn);
        rightPanel.add(logoutBtn);

        actionPanel.add(leftPanel, BorderLayout.WEST);
        actionPanel.add(rightPanel, BorderLayout.EAST);

        // Table setup (enforce colored, modern style)
        String[] columns = { "Service ID", "Service Name", "Volunteers", "Service Duration", "Status", "Action" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5;
            }
        };
        servicesTable = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (column == 5)
                    return c; // Let button renderer handle
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? new Color(232, 242, 220) : Color.WHITE);
                } else {
                    c.setBackground(new Color(255, 255, 210));
                }
                if (c instanceof JLabel) {
                    ((JLabel) c).setBorder(null);
                }
                return c;
            }
        };
        servicesTable.setRowHeight(32);
        servicesTable.setFont(new Font("SansSerif", Font.PLAIN, 15));
        servicesTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        servicesTable.getTableHeader().setBackground(new Color(63, 94, 56));
        servicesTable.getTableHeader().setForeground(Color.WHITE);
        servicesTable.getTableHeader().setBorder(null);
        servicesTable.setSelectionBackground(new Color(255, 255, 210));
        servicesTable.setShowGrid(false);

        class HeaderRenderer extends DefaultTableCellRenderer {
            public HeaderRenderer() {
                setOpaque(true);
                setBackground(new Color(63, 94, 56));
                setForeground(Color.WHITE);
                setFont(new Font("SansSerif", Font.BOLD, 16));
                setHorizontalAlignment(CENTER);
            }

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBackground(new Color(63, 94, 56));
                setForeground(Color.WHITE);
                setFont(new Font("SansSerif", Font.BOLD, 16));
                setHorizontalAlignment(CENTER);
                return this;
            }
        }
        for (int i = 0; i < servicesTable.getColumnCount(); i++) {
            servicesTable.getColumnModel().getColumn(i).setHeaderRenderer(new HeaderRenderer());
        }
        servicesTable.setShowHorizontalLines(false);
        servicesTable.setShowVerticalLines(false);
        servicesTable.setIntercellSpacing(new Dimension(0, 0));
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int col = 0; col < servicesTable.getColumnCount(); col++) {
            if (col != 5) {
                servicesTable.getColumnModel()
                        .getColumn(col)
                        .setCellRenderer(centerRenderer);
            }
        }

        ((JComponent) servicesTable.getDefaultRenderer(Object.class)).setOpaque(true);
        // Action column button style
        TableColumn actionCol = servicesTable.getColumnModel().getColumn(5);
        actionCol.setCellRenderer(new ManageButtonRenderer());
        actionCol.setCellEditor(new ManageButtonEditor(this, controller));
        actionCol.setPreferredWidth(120);

        JScrollPane scrollPane = new JScrollPane(servicesTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 40, 30, 40));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(245, 247, 242));
        centerPanel.add(actionPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // Adjust actionPanel border for consistent spacing
        actionPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Add action listeners
        createServiceBtn.addActionListener(e -> controller.showCreateServiceDialog());
        createCategoryBtn.addActionListener(e -> new AdminCreateCategoryView().setVisible(true));

        setVisible(true);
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

    public void loadServices(List<Service> services) {
        tableModel.setRowCount(0);
        for (Service service : services) {
            Object[] row = {
                    service.getServiceID(),
                    service.getServiceName(),
                    service.getVolunteerCount(),
                    service.getServiceDuration(),
                    service.getServiceStatus(),
                    "Manage"
            };
            tableModel.addRow(row);
        }
    }

    // Getters for controller access
    public JButton getCreateServiceBtn() {
        return createServiceBtn;
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getSearchBtn() {
        return searchBtn;
    }

    public JComboBox<String> getSortComboBox() {
        return sortComboBox;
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

    public JButton getReportButton() {
        return reportButton;
    }
    public JButton getLogoutBtn() {return logoutBtn;}

    // ButtonRenderer for 'Manage' button
    class ManageButtonRenderer extends JButton implements TableCellRenderer {
        public ManageButtonRenderer() {
            setOpaque(true);
            setBackground(new Color(63, 94, 56)); // Green like header
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 15));
            setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED)); // 3D effect
            setFocusPainted(false);
            setContentAreaFilled(true);
            setVisible(true);
        }

        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            setText("Manage");
            setBackground(new Color(63, 94, 56));
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 15));
            setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED));
            setFocusPainted(false);
            setContentAreaFilled(true);
            setVisible(true);
            return this;
        }
    }

    // ButtonEditor for 'Manage' button
    class ManageButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private final AdminServicesController controller;
        private int serviceId;

        public ManageButtonEditor(AdminServicesView parent, AdminServicesController controller) {
            super(new JCheckBox());
            this.controller = controller;
            button = new JButton("Manage");
            button.setBackground(new Color(63, 94, 56));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("SansSerif", Font.BOLD, 15));
            button.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED));
            button.setFocusPainted(false);
            button.setContentAreaFilled(true);

            // when clicked, tell controller to open action UI
            button.addActionListener(e -> {
                fireEditingStopped();
                controller.openServiceAction(serviceId);
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            serviceId = (int) table.getModel().getValueAt(table.convertRowIndexToModel(row), 0);
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return "Manage";
        }
    }
}