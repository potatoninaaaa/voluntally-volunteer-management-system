package admin.view;

import admin.controller.AdminCoordinatorsController;
import admin.model.Coordinators;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;
import java.util.List;

public class AdminCoordinatorsView extends JFrame {
    private JTable coordinatorTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addCoordinatorBtn, searchBtn;
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;
    private AdminCoordinatorsController controller;
    private JComboBox<String> sortByComboBox;
    private JButton sortToggleBtn;
    private boolean ascendingOrder = true;
    private TableRowSorter<DefaultTableModel> sorter;

    public AdminCoordinatorsView(AdminCoordinatorsController controller) {
        this.controller = controller;
        setTitle("VolunTally - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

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
        volunteersButton = createNavButton("Volunteers", Color.WHITE);
        coordinatorsButton = createNavButton("Coordinators", new Color(255, 203, 5));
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

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        actionPanel.setBackground(new Color(245, 247, 242));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Sorting panel with combo box
        JLabel sortLabel = new JLabel("All Coordinators:   Sort by: ");
        sortLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        // ComboBox for sort options (ID and Email)
        sortByComboBox = new JComboBox<>(new String[] { "Coordinator ID", "Coordinator Email" });
        sortByComboBox.setFont(new Font("SansSerif", Font.PLAIN, 15));
        sortByComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateSortOrder();
            }
        });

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

        addCoordinatorBtn = new JButton("Add Coordinator");
        addCoordinatorBtn.setBackground(new Color(63, 94, 56));
        addCoordinatorBtn.setForeground(Color.WHITE);
        addCoordinatorBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        addCoordinatorBtn.setFocusPainted(false);
        addCoordinatorBtn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));

        actionPanel.add(sortLabel);
        actionPanel.add(sortByComboBox);
        actionPanel.add(searchField);
        actionPanel.add(searchBtn);
        actionPanel.add(addCoordinatorBtn);

        // Create a main content panel that will hold both actionPanel and table
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(245, 247, 242));
        contentPanel.add(actionPanel, BorderLayout.NORTH);

        String[] columns = { "Coordinator ID", "Coordinator Name", "Coordinator Email", "Coordinator Password",
                "Action" };
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
        };

        coordinatorTable = new JTable(tableModel) {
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
        coordinatorTable.setRowHeight(40);
        coordinatorTable.setFont(new Font("SansSerif", Font.PLAIN, 15));
        coordinatorTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        coordinatorTable.getTableHeader().setBackground(new Color(142, 180, 120));
        coordinatorTable.getTableHeader().setForeground(Color.WHITE);
        coordinatorTable.setSelectionBackground(new Color(255, 255, 210));
        coordinatorTable.setGridColor(Color.WHITE);
        coordinatorTable.setShowGrid(true);
        coordinatorTable.getColumn("Action").setCellRenderer(new ButtonRenderer());
        coordinatorTable.getColumn("Action").setCellEditor(new ButtonEditor(new JCheckBox(), controller));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        coordinatorTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        coordinatorTable.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        coordinatorTable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        coordinatorTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(coordinatorTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 40, 30, 40));
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        // Add the combined content panel to the frame
        add(contentPanel, BorderLayout.CENTER);

        setVisible(true);

        // Initialize sorter
        sorter = new TableRowSorter<>(tableModel);
        coordinatorTable.setRowSorter(sorter);
    }

    private void updateSortOrder() {
        String selectedSortOption = (String) sortByComboBox.getSelectedItem();
        if ("Coordinator ID".equals(selectedSortOption)) {
            sorter.setComparator(0, Comparator.comparingInt(o -> (int) tableModel.getValueAt((int) o, 0)));
        } else if ("Coordinator Email".equals(selectedSortOption)) {
            sorter.setComparator(2, Comparator.comparing(o -> (String) tableModel.getValueAt((int) o, 2)));
        }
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

    public JTable getCoordinatorTable() {
        return coordinatorTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getAddCoordinatorBtn() {
        return addCoordinatorBtn;
    }

    public JButton getSearchBtn() {
        return searchBtn;
    }

    public JButton getServicesButton() {
        return servicesButton;
    }

    public JButton getCoordinatorsButton() {
        return coordinatorsButton;
    }

    public JButton getCategoryButton() {
        return categoryButton;
    }

    public JButton getVolunteersButton() {
        return volunteersButton;
    }

    public JButton getReportButton() {
        return reportButton;
    }

    public void loadCoordinators(List<Coordinators> coordinatorsList) {
        tableModel.setRowCount(0); // Clear existing rows
        for (Coordinators coordinator : coordinatorsList) {
            Object[] rowData = {
                    coordinator.getCoordinatorID(),
                    coordinator.getCoordinatorName(),
                    coordinator.getCoordEmail(),
                    coordinator.getCoordPassword(),
                    "View Details"
            };
            tableModel.addRow(rowData);
        }
    }

    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
                int row, int column) {
            setText((value == null) ? "View Services" : value.toString());
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean isPushed;

        public ButtonEditor(JCheckBox checkBox, AdminCoordinatorsController controller) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            label = (value == null) ? "View Services" : value.toString();
            button.setText(label);
            isPushed = true;
            return button;
        }

        public Object getCellEditorValue() {
            if (isPushed) {
                int selectedRow = coordinatorTable.getSelectedRow();
                if (selectedRow != -1) {
                    int id = (int) coordinatorTable.getValueAt(selectedRow, 0);
                    String name = (String) coordinatorTable.getValueAt(selectedRow, 1);
                    controller.handleViewDetails(id, name);
                }
            }
            isPushed = false;
            return label;
        }
    }
}