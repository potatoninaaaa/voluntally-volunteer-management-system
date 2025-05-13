package admin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import java.awt.*;

public class AdminCategoryListView extends JFrame {
    private JTable categoryTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> sortCombo;
    private JTextField searchField;
    // Nav buttons
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;
    private JButton createCategoryBtn;

    public interface ViewDetailsListener {
        void onViewDetails(int rowIndex);
    }

    private ViewDetailsListener viewDetailsListener;

    public void setViewDetailsListener(ViewDetailsListener listener) {
        this.viewDetailsListener = listener;
        categoryTable.putClientProperty("viewDetailsListener", listener);
    }

    public JButton getCreateCategoryBtn() { return createCategoryBtn; }

    public AdminCategoryListView() {
        setTitle("VolunTally - Categories");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        // ── Top Branding & Navigation ──
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        JLabel titleLabel = new JLabel(
                "<html><span style='color:white;'>Volun</span>"
                        + "<span style='color:#FFCB05;'>Tally</span></html>");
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
        volunteersButton = createNavButton("Volunteers", Color.WHITE);
        coordinatorsButton = createNavButton("Coordinators", Color.WHITE);
        categoryButton = createNavButton("Category", new Color(255, 203, 5));
        reportButton = createNavButton("Completion Report", Color.WHITE);
        navPanel.add(servicesButton);
        navPanel.add(volunteersButton);
        navPanel.add(coordinatorsButton);
        navPanel.add(categoryButton);
        navPanel.add(reportButton);

        topPanel.add(branding, BorderLayout.WEST);
        topPanel.add(navPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Main background panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(245, 247, 242));
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        // Section title and search/sort
        JPanel sectionPanel = new JPanel(new BorderLayout());
        sectionPanel.setOpaque(false);
        sectionPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 10, 40));

        JLabel sectionTitle = new JLabel("All Service Categories:");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        sectionTitle.setForeground(new Color(63, 94, 56));
        sectionPanel.add(sectionTitle, BorderLayout.NORTH);

        JPanel sortSearchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        sortSearchPanel.setOpaque(false);

        searchField = new JTextField(18);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        searchField.setBackground(Color.WHITE);
        sortSearchPanel.add(searchField);

        JButton searchBtn = new JButton();
        searchBtn.setBackground(new Color(255, 203, 5));
        searchBtn.setPreferredSize(new Dimension(45, 35));
        searchBtn.setBorder(BorderFactory.createEmptyBorder());
        searchBtn.setFocusPainted(false);
        java.net.URL searchIconUrl = getClass().getResource("/admin/assets/search.png");
        if (searchIconUrl != null) {
            searchBtn.setIcon(new ImageIcon(new ImageIcon(
                    searchIconUrl).getImage().getScaledInstance(22, 22, Image.SCALE_SMOOTH)));
        } else {
            searchBtn.setText("🔍");
            searchBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        }
        sortSearchPanel.add(searchBtn);

        // Create Category Button
        createCategoryBtn = new JButton("Create Category");
        createCategoryBtn.setBackground(new Color(63, 94, 56));
        createCategoryBtn.setForeground(Color.WHITE);
        createCategoryBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        createCategoryBtn.setPreferredSize(new Dimension(160, 35));
        createCategoryBtn.setFocusPainted(false);
        sortSearchPanel.add(createCategoryBtn);

        sectionPanel.add(sortSearchPanel, BorderLayout.SOUTH);
        mainPanel.add(sectionPanel, BorderLayout.NORTH);

        // Table setup... (unchanged)
        String[] cols = { "Category ID", "Category Name", "Description", "Actions" };
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 3;
            }
        };
        categoryTable = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? new Color(220, 235, 200) : new Color(245, 247, 242));
                } else {
                    c.setBackground(new Color(255, 255, 210));
                }
                return c;
            }
        };
        categoryTable.setRowHeight(38);
        categoryTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        categoryTable.getTableHeader().setBackground(new Color(142, 180, 120));
        categoryTable.getTableHeader().setForeground(Color.WHITE);
        categoryTable.setFont(new Font("SansSerif", Font.PLAIN, 15));
        categoryTable.setSelectionBackground(new Color(255, 255, 210));
        categoryTable.setGridColor(Color.WHITE);
        categoryTable.setShowGrid(true);

        TableColumn actionCol = categoryTable.getColumnModel().getColumn(3);
        actionCol.setCellRenderer(new ButtonRenderer());
        actionCol.setCellEditor(new ButtonEditor(new JCheckBox()));
        actionCol.setPreferredWidth(120);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        categoryTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        categoryTable.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        categoryTable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(categoryTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 40, 30, 40));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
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

    // ── inner ButtonRenderer ──
    private class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setBackground(new Color(255, 203, 5));
            setForeground(new Color(63, 94, 56));
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            setText(value == null ? "" : value.toString());
            return this;
        }
    }

    // ── inner ButtonEditor ──
    private class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private String       label;
        private boolean      isPushed;
        private int          row;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.setFont(new Font("SansSerif", Font.BOLD, 14));
            button.setBackground(new Color(255, 203, 5));
            button.setForeground(new Color(63, 94, 56));
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            this.row = row;
            this.label = value == null ? "" : value.toString();
            button.setText(label);
            isPushed = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                Object o = categoryTable.getClientProperty("viewDetailsListener");
                if (o instanceof ViewDetailsListener l) {
                    l.onViewDetails(row);
                }
            }
            isPushed = false;
            return label;
        }

        @Override
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }

    public JTable getCategoryTable() { return categoryTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JComboBox<String> getSortComboBox() { return sortCombo; }
    public JTextField getSearchField() { return searchField; }
    public JButton getServicesButton() { return servicesButton; }
    public JButton getVolunteersButton() { return volunteersButton; }
    public JButton getCoordinatorsButton() { return coordinatorsButton; }
    public JButton getCategoryButton() { return categoryButton; }
    public JButton getReportButton() { return reportButton; }
}