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
import java.sql.Date;

public class AdminServicesView extends JFrame {
    private JTable servicesTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchBtn, createServiceBtn, createCategoryBtn;
    private JComboBox<String> sortComboBox;
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;

    public AdminServicesView(AdminServicesController controller) {
        setTitle("VolunTally - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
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

        JLabel subtitleLabel = new JLabel("Admin - Services");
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

        JLabel sortLabel = new JLabel("Listed Services:   Sort by:");
        sortLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        String[] sortOptions = {
                "Service ID Ascending",
                "Service ID Descending",
                "Service Name Ascending",
                "Service Name Descending",
                "Category Ascending",
                "Category Descending"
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
        searchField.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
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

        rightPanel.add(searchField);
        rightPanel.add(searchBtn);
        rightPanel.add(createServiceBtn);
        rightPanel.add(createCategoryBtn);

        actionPanel.add(leftPanel, BorderLayout.WEST);
        actionPanel.add(rightPanel, BorderLayout.EAST);

        // Table setup (enforce colored, modern style)
        String[] columns = { "Service ID", "Service Name", "Category", "Location", "Start Date", "End Date", "Status",
                "Action" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7; // Only Action column is editable for button
            }
        };
        servicesTable = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (column == 7)
                    return c; // Let button renderer handle
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? new Color(220, 235, 200) : new Color(245, 247, 242));
                } else {
                    c.setBackground(new Color(255, 255, 210));
                }
                if (c instanceof JLabel) {
                    ((JLabel) c).setBorder(null);
                }
                return c;
            }
        };
        servicesTable.setRowHeight(40);
        servicesTable.setFont(new Font("SansSerif", Font.PLAIN, 15));
        servicesTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        servicesTable.getTableHeader().setBackground(new Color(142, 180, 120));
        servicesTable.getTableHeader().setForeground(Color.WHITE);
        servicesTable.getTableHeader().setBorder(null);
        servicesTable.setSelectionBackground(new Color(255, 255, 210));
        servicesTable.setGridColor(Color.WHITE);
        servicesTable.setShowGrid(true);
        // Custom header renderer for solid green background and centered bold white
        // text
        class HeaderRenderer extends DefaultTableCellRenderer {
            public HeaderRenderer() {
                setOpaque(true);
                setBackground(new Color(142, 180, 120));
                setForeground(Color.WHITE);
                setFont(new Font("SansSerif", Font.BOLD, 16));
                setHorizontalAlignment(CENTER);
            }

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBackground(new Color(142, 180, 120));
                setForeground(Color.WHITE);
                setFont(new Font("SansSerif", Font.BOLD, 16));
                setHorizontalAlignment(CENTER);
                return this;
            }
        }
        for (int i = 0; i < servicesTable.getColumnCount(); i++) {
            servicesTable.getColumnModel().getColumn(i).setHeaderRenderer(new HeaderRenderer());
        }
        servicesTable.setShowHorizontalLines(true);
        servicesTable.setShowVerticalLines(false);
        servicesTable.setIntercellSpacing(new Dimension(0, 0));
        ((JComponent) servicesTable.getDefaultRenderer(Object.class)).setOpaque(true);
        // Action column button style
        TableColumn actionCol = servicesTable.getColumnModel().getColumn(7);
        actionCol.setCellRenderer(new ButtonRenderer());
        actionCol.setCellEditor(new ButtonEditor(new JCheckBox()));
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
        createServiceBtn.addActionListener(e -> new AServicesCreateServices(this).setVisible(true));
        createCategoryBtn.addActionListener(e -> new AServicesCreateCategory(this).setVisible(true));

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
                    service.getCategoryName(),
                    service.getLocation(),
                    service.getStartDate(),
                    service.getEndDate(),
                    service.getServiceStatus(),
                    "View Details"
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

    // ButtonRenderer for 'Manage' button
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setBackground(new Color(255, 203, 5)); // Yellow
            setForeground(new Color(63, 94, 56)); // Green
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setBorder(BorderFactory.createLineBorder(new Color(255, 203, 5), 1, true));
            setFocusPainted(false);
        }

        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            setText("View Details");
            setBackground(new Color(255, 203, 5));
            setForeground(new Color(63, 94, 56));
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setBorder(BorderFactory.createLineBorder(new Color(255, 203, 5), 1, true));
            setFocusPainted(false);
            return this;
        }
    }

    // ButtonEditor for 'Manage' button
    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private Service currentService;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton("View Details");
            button.setBackground(new Color(255, 203, 5));
            button.setForeground(new Color(63, 94, 56));
            button.setFont(new Font("SansSerif", Font.BOLD, 14));
            button.setBorder(BorderFactory.createLineBorder(new Color(255, 203, 5), 1, true));
            button.setFocusPainted(false);
            button.addActionListener(e -> {
                JOptionPane.showMessageDialog(button,
                        "View Details clicked for Service ID: " + currentService.getServiceID());
                if (currentService != null) {
                    new AdminServiceDetailsView(currentService).setVisible(true);
                }
                fireEditingStopped();
            });
        }

        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            int modelRow = table.convertRowIndexToModel(row);
            int serviceID = (int) table.getModel().getValueAt(modelRow, 0);
            String serviceName = (String) table.getModel().getValueAt(modelRow, 1);
            String categoryName = (String) table.getModel().getValueAt(modelRow, 2);
            String location = (String) table.getModel().getValueAt(modelRow, 3);
            Object startDateObj = table.getModel().getValueAt(modelRow, 4);
            Object endDateObj = table.getModel().getValueAt(modelRow, 5);
            String serviceStatus = (String) table.getModel().getValueAt(modelRow, 6);
            Date startDate = null;
            Date endDate = null;
            try {
                if (startDateObj != null && !startDateObj.toString().isEmpty()) {
                    startDate = Date.valueOf(startDateObj.toString());
                }
                if (endDateObj != null && !endDateObj.toString().isEmpty()) {
                    endDate = Date.valueOf(endDateObj.toString());
                }
            } catch (Exception ex) {
                // Ignore parse errors, keep as null
            }
            currentService = new Service(
                    serviceID,
                    serviceName,
                    categoryName,
                    0, // categoryID
                    0, // coordinatorID
                    location,
                    startDate,
                    null, // startTime
                    endDate,
                    null, // endTime
                    serviceStatus);
            return button;
        }

        public Object getCellEditorValue() {
            return "View Details";
        }
    }

    class AdminServiceDetailsView extends JFrame {
        public AdminServiceDetailsView(Service service) {
            setTitle("VolunTally - Service Details");
            setSize(900, 600);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLayout(new BorderLayout());

            JPanel topPanel = new JPanel(new BorderLayout());
            topPanel.setBackground(new Color(63, 94, 56));
            topPanel.setPreferredSize(new Dimension(900, 70));

            JLabel titleLabel = new JLabel(
                    "<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>");
            titleLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
            titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 0, 0));
            topPanel.add(titleLabel, BorderLayout.WEST);

            JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
            navPanel.setOpaque(false);
            String[] navs = { "Services", "Volunteers", "Coordinators", "Category", "Completion Report" };
            for (String nav : navs) {
                JLabel navLabel = new JLabel(nav);
                navLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
                navLabel.setForeground(nav.equals("Services") ? new Color(255, 203, 5) : Color.WHITE);
                navPanel.add(navLabel);
            }
            topPanel.add(navPanel, BorderLayout.EAST);
            add(topPanel, BorderLayout.NORTH);

            JPanel contentPanel = new JPanel(new GridBagLayout());
            contentPanel.setBackground(new Color(245, 247, 242));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(20, 20, 20, 20);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.NORTHWEST;

            // Go Back button
            JButton backBtn = new JButton("Go Back");
            backBtn.setBackground(new Color(63, 94, 56));
            backBtn.setForeground(Color.WHITE);
            backBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
            backBtn.setFocusPainted(false);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.WEST;
            contentPanel.add(backBtn, gbc);

            // Service Info Card
            JPanel infoCard = new JPanel();
            infoCard.setBackground(new Color(142, 180, 120));
            infoCard.setBorder(BorderFactory.createLineBorder(new Color(142, 180, 120), 16, true));
            infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));
            infoCard.setPreferredSize(new Dimension(380, 370));
            infoCard.setAlignmentY(Component.TOP_ALIGNMENT);

            JLabel nameLabel = new JLabel(service.getServiceName());
            nameLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
            nameLabel.setForeground(Color.WHITE);
            infoCard.add(nameLabel);

            JLabel statusLabel = new JLabel(service.getServiceStatus());
            statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
            statusLabel.setForeground(Color.WHITE);
            infoCard.add(statusLabel);

            infoCard.add(Box.createVerticalStrut(10));
            infoCard.add(new JLabel("<html><b>Service ID:</b> " + service.getServiceID() + "</html>"));
            infoCard.add(new JLabel("<html><b>Coordinator ID:</b> " + service.getCoordinatorID() + "</html>"));
            infoCard.add(new JLabel("<html><b>Category:</b> " + service.getCategoryName() + "</html>"));
            infoCard.add(new JLabel("<html><b>Location:</b> " + service.getLocation() + "</html>"));
            infoCard.add(Box.createVerticalStrut(8));
            infoCard.add(new JLabel("<html><b>START</b>"));
            infoCard.add(new JLabel("<html>Date: " + service.getStartDate() + "</html>"));
            infoCard.add(new JLabel("<html>Time: "
                    + (service.getStartTime() != null ? service.getStartTime().toString() : "N/A") + "</html>"));
            infoCard.add(new JLabel("<html><b>END</b>"));
            infoCard.add(new JLabel("<html>Date: " + service.getEndDate() + "</html>"));
            infoCard.add(new JLabel("<html>Time: "
                    + (service.getEndTime() != null ? service.getEndTime().toString() : "N/A") + "</html>"));
            infoCard.add(Box.createVerticalStrut(8));
            infoCard.add(new JLabel(
                    "<html><b>BENEFICIARIES:</b><br>1. Local School<br>2. Youth Center<br>3. Literacy Advocates</html>"));
            infoCard.add(Box.createVerticalStrut(8));
            infoCard.add(new JLabel("<html><b>Volunteers:</b> " + service.getVolunteerCount() + " persons</html>"));

            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.NORTHWEST;
            contentPanel.add(infoCard, gbc);

            // Actions Panel
            JPanel actionsPanel = new JPanel();
            actionsPanel.setBackground(new Color(245, 247, 242));
            actionsPanel.setLayout(new BoxLayout(actionsPanel, BoxLayout.Y_AXIS));
            actionsPanel.setPreferredSize(new Dimension(320, 370));
            actionsPanel.setAlignmentY(Component.TOP_ALIGNMENT);

            JLabel adminActionsLabel = new JLabel("Admin Actions:");
            adminActionsLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
            adminActionsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            actionsPanel.add(adminActionsLabel);
            actionsPanel.add(Box.createVerticalStrut(16));

            JButton viewVolunteersBtn = new JButton("View Volunteers");
            viewVolunteersBtn.setBackground(new Color(63, 94, 56));
            viewVolunteersBtn.setForeground(Color.WHITE);
            viewVolunteersBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
            viewVolunteersBtn.setFocusPainted(false);
            viewVolunteersBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            actionsPanel.add(viewVolunteersBtn);
            actionsPanel.add(Box.createVerticalStrut(16));

            JButton editBtn = new JButton("Edit Service Details");
            editBtn.setBackground(new Color(255, 203, 5));
            editBtn.setForeground(new Color(63, 94, 56));
            editBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
            editBtn.setFocusPainted(false);
            editBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            actionsPanel.add(editBtn);
            actionsPanel.add(Box.createVerticalStrut(16));

            JButton deleteBtn = new JButton("Delete Volunteering Service");
            deleteBtn.setBackground(new Color(200, 40, 40));
            deleteBtn.setForeground(Color.WHITE);
            deleteBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
            deleteBtn.setFocusPainted(false);
            deleteBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            actionsPanel.add(deleteBtn);
            actionsPanel.add(Box.createVerticalStrut(16));

            JButton reportBtn = new JButton("View Completion Report");
            reportBtn.setBackground(new Color(63, 94, 56));
            reportBtn.setForeground(Color.WHITE);
            reportBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
            reportBtn.setFocusPainted(false);
            reportBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            actionsPanel.add(reportBtn);

            gbc.gridx = 1;
            gbc.gridy = 1;
            gbc.anchor = GridBagConstraints.NORTH;
            contentPanel.add(actionsPanel, gbc);

            add(contentPanel, BorderLayout.CENTER);

            // Button actions (stub)
            viewVolunteersBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "View Volunteers clicked"));
            editBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Edit Service Details clicked"));
            deleteBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Delete Service clicked"));
            reportBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "View Completion Report clicked"));
            backBtn.addActionListener(e -> dispose());
        }
    }
}