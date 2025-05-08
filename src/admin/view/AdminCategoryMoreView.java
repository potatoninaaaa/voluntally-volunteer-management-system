package admin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminCategoryMoreView extends JFrame {
    private JTable serviceTable;
    private DefaultTableModel tableModel;
    // Nav buttons
    private JButton servicesButton, volunteersButton,
            coordinatorsButton, categoryButton, reportButton;
    private String categoryName;
    private int categoryID;
    private String description;
    private JTextField searchField;
    private JButton backButton;

    public AdminCategoryMoreView(String categoryName, int categoryID, String description) {
        this.categoryName = categoryName;
        this.categoryID = categoryID;
        this.description = description;
        setTitle("VolunTally - Services in “" + categoryName + "”");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        setLayout(new BorderLayout());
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

        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        // Back button
        backButton = new JButton("← Back");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 17));
        backButton.setBackground(new Color(255, 203, 5));
        backButton.setForeground(new Color(63, 94, 56));
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        backPanel.setOpaque(false);
        backPanel.add(backButton);
        contentPanel.add(backPanel);

        contentPanel.add(Box.createVerticalStrut(18));

        // Left: Category info
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(18, 0, 18, 0));
        JLabel nameLabel = new JLabel(categoryName);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 36));
        nameLabel.setForeground(new Color(63, 94, 56));
        JLabel idLabel = new JLabel("Category ID: " + categoryID);
        idLabel.setFont(new Font("SansSerif", Font.PLAIN, 20));
        idLabel.setForeground(new Color(63, 94, 56));
        JLabel descLabel = new JLabel("Description: " + description);
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 20));
        descLabel.setForeground(new Color(63, 94, 56));
        infoPanel.add(nameLabel);
        infoPanel.add(Box.createVerticalStrut(8));
        infoPanel.add(idLabel);
        infoPanel.add(Box.createVerticalStrut(8));
        infoPanel.add(descLabel);

        contentPanel.add(infoPanel);
        contentPanel.add(Box.createVerticalStrut(30));

        // Table: Service ID, Service Name
        String[] cols = { "Service ID", "Service Name" };
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        serviceTable = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                c.setBackground(new Color(142, 180, 120));
                c.setForeground(Color.WHITE);
                setRowHeight(44);
                return c;
            }
        };
        serviceTable.setFont(new Font("SansSerif", Font.PLAIN, 20));
        serviceTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 22));
        serviceTable.getTableHeader().setBackground(new Color(142, 180, 120));
        serviceTable.getTableHeader().setForeground(Color.WHITE);
        serviceTable.setShowGrid(true);
        serviceTable.setGridColor(Color.WHITE);
        serviceTable.setRowHeight(44);
        serviceTable.setIntercellSpacing(new Dimension(0, 0));
        serviceTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(serviceTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(40, 200, 0, 200));
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);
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

    public JTable getServiceTable() {
        return serviceTable;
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

    public JButton getBackButton() {
        return backButton;
    }

    public void setServiceData(List<Object[]> rows) {
        tableModel.setRowCount(0);
        for (Object[] row : rows) {
            // Only add Service ID and Service Name
            Object[] newRow = { row[0], row[1] };
            tableModel.addRow(newRow);
        }
    }
}
