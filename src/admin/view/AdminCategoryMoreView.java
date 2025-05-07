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

    public AdminCategoryMoreView(String categoryName) {
        setTitle("VolunTally - Services in “" + categoryName + "”");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        initComponents(categoryName);
        setVisible(true);
    }

    private void initComponents(String categoryName) {
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        JLabel titleLabel = new JLabel(
                "<html><span style='color:white;'>Volun</span>"
                        + "<span style='color:#FFCB05;'>Tally</span></html>"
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
        servicesButton     = createNavButton("Services",          Color.WHITE);
        volunteersButton   = createNavButton("Volunteers",        Color.WHITE);
        coordinatorsButton = createNavButton("Coordinators",      Color.WHITE);
        categoryButton     = createNavButton("Category",          new Color(255, 203, 5));
        reportButton       = createNavButton("Completion Report", Color.WHITE);
        navPanel.add(servicesButton);
        navPanel.add(volunteersButton);
        navPanel.add(coordinatorsButton);
        navPanel.add(categoryButton);
        navPanel.add(reportButton);

        topPanel.add(branding,   BorderLayout.WEST);
        topPanel.add(navPanel,   BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER));
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 0, 10));
        JLabel headerLabel = new JLabel("Services in \"" + categoryName + "\"");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.add(headerLabel);
        add(header, BorderLayout.CENTER);

        String[] cols = {"Service ID", "Service Name", "Location", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        serviceTable = new JTable(tableModel);
        serviceTable.setRowHeight(35);
        serviceTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        serviceTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        serviceTable.setSelectionBackground(new Color(220, 240, 220));

        JScrollPane scrollPane = new JScrollPane(serviceTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        add(scrollPane, BorderLayout.SOUTH);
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

    public JTable getServiceTable()        { return serviceTable; }
    public JButton getServicesButton()     { return servicesButton; }
    public JButton getVolunteersButton()   { return volunteersButton; }
    public JButton getCoordinatorsButton() { return coordinatorsButton; }
    public JButton getCategoryButton()     { return categoryButton; }
    public JButton getReportButton()       { return reportButton; }

    public void setServiceData(List<Object[]> rows) {
        tableModel.setRowCount(0);
        rows.forEach(tableModel::addRow);
    }
}
