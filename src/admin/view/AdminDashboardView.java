package admin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class AdminDashboardView extends JFrame {
    private JTable serviceTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton createServiceBtn, createCategoryBtn, logoutButton;
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;

    public interface ServiceActionListener {
        void onActionClicked(int serviceId);
    }
    private List<ServiceActionListener> actionListeners = new ArrayList<>();

    public void addServiceActionListener(ServiceActionListener l) {
        actionListeners.add(l);
    }

    public AdminDashboardView() {
        setTitle("VolunTally - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        // ── Top Branding & Navigation ──
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        JLabel titleLabel = new JLabel(
                "<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>"
        );
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        JLabel subtitleLabel = new JLabel("Admin");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));
        branding.add(titleLabel);
        branding.add(subtitleLabel);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);
        servicesButton     = createNavButton("Services",          new Color(255, 203, 5));
        volunteersButton   = createNavButton("Volunteers",        Color.WHITE);
        coordinatorsButton = createNavButton("Coordinators",      Color.WHITE);
        categoryButton     = createNavButton("Category",          Color.WHITE);
        reportButton       = createNavButton("Completion Report", Color.WHITE);

        navPanel.add(servicesButton);
        navPanel.add(volunteersButton);
        navPanel.add(coordinatorsButton);
        navPanel.add(categoryButton);
        navPanel.add(reportButton);

        topPanel.add(branding, BorderLayout.WEST);
        topPanel.add(navPanel,   BorderLayout.EAST);

        // ── Action/Search Panel ──
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        actionPanel.setBackground(Color.WHITE);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JLabel sortLabel = new JLabel("Listed Services:   Sort by: Service ID ▼");
        sortLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(220, 35));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JButton searchBtn = new JButton("🔍 Search");
        searchBtn.setBackground(new Color(255, 235, 175));
        searchBtn.setFocusPainted(false);
        searchBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        createServiceBtn  = new JButton("Create Service");
        createServiceBtn.setBackground(new Color(63, 94, 56));
        createServiceBtn.setForeground(Color.WHITE);
        createCategoryBtn = new JButton("Create Category");
        createCategoryBtn.setBackground(new Color(63, 94, 56));
        createCategoryBtn.setForeground(Color.WHITE);

        logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(128, 0, 0)); // dark red
        logoutButton.setForeground(Color.WHITE);


        actionPanel.add(sortLabel);
        actionPanel.add(searchField);
        actionPanel.add(searchBtn);
        actionPanel.add(createServiceBtn);
        actionPanel.add(createCategoryBtn);
        actionPanel.add(logoutButton);

        // ── Table Panel ──
        String[] columns = {
                "Service ID", "Service Name", "Volunteers",
                "Service Duration", "Status", "Action"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5;
            }
        };
        serviceTable = new JTable(tableModel);
        serviceTable.setRowHeight(40);
        serviceTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        serviceTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        serviceTable.setSelectionBackground(new Color(220, 240, 220));
        serviceTable.getColumnModel().getColumn(5)
                .setCellRenderer(new ButtonRenderer());
        serviceTable.getColumnModel().getColumn(5)
                .setCellEditor(new ButtonEditor());

        JScrollPane scrollPane = new JScrollPane(serviceTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(actionPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane,   BorderLayout.CENTER);

        // ── Frame Layout ──
        setLayout(new BorderLayout());
        add(topPanel,    BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void notifyActionClicked(int serviceId) {
        actionListeners.forEach(l -> l.onActionClicked(serviceId));
    }

    private class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() { setOpaque(true); }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int col) {
            setText(value == null ? "" : value.toString());
            return this;
        }
    }

    private class ButtonEditor extends DefaultCellEditor {
        private JButton button = new JButton();
        private int serviceId;

        public ButtonEditor() {
            super(new JCheckBox());
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int col) {
            // grab the ID from column 0
            serviceId = Integer.parseInt(table.getValueAt(row, 0).toString());
            button.setText(value == null ? "" : value.toString());
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            // when the user clicks “Manage”, this is fired
            SwingUtilities.invokeLater(() -> notifyActionClicked(serviceId));
            return button.getText();
        }
    }

    private JButton createNavButton(String text, Color fg) {
        JButton btn = new JButton(text);
        btn.setForeground(fg);
        btn.setBackground(new Color(63, 94, 56));
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        return btn;
    }

    // ── Getters for Controller ──
    public JButton getServicesButton()    { return servicesButton; }
    public JButton getVolunteersButton()  { return volunteersButton; }
    public JButton getCoordinatorsButton(){ return coordinatorsButton; }
    public JButton getCategoryButton()    { return categoryButton; }
    public JButton getReportButton()      { return reportButton; }
    public JButton getCreateServiceBtn()  { return createServiceBtn; }
    public JButton getCreateCategoryBtn() { return createCategoryBtn; }
    public JTextField getSearchField()    { return searchField; }
    public JTable getServiceTable()       { return serviceTable; }

    // ── Helper to load data ──
    public void setServiceData(List<Object[]> data) {
        tableModel.setRowCount(0);
        data.forEach(tableModel::addRow);
    }

    public JButton getLogoutButton() { return logoutButton; }
}