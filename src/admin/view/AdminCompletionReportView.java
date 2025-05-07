package admin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminCompletionReportView extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JButton servicesButton, volunteersButton,
            coordinatorsButton, categoryButton, reportButton;

    public AdminCompletionReportView() {
        setTitle("VolunTally - Completion Reports");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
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
        categoryButton     = createNavButton("Category",          Color.WHITE);
        reportButton       = createNavButton("Completion Report", new Color(255, 203, 5));
        navPanel.add(servicesButton);
        navPanel.add(volunteersButton);
        navPanel.add(coordinatorsButton);
        navPanel.add(categoryButton);
        navPanel.add(reportButton);

        topPanel.add(branding,  BorderLayout.WEST);
        topPanel.add(navPanel,  BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel action = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        action.setBackground(Color.WHITE);
        action.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(action, BorderLayout.CENTER);

        JLabel lbl = new JLabel("Search Reports:");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));
        action.add(lbl);

        searchField = new JTextField(20);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        action.add(searchField);

        JButton searchBtn = new JButton("🔍 Search");
        searchBtn.setBackground(new Color(255, 235, 175));
        searchBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        searchBtn.setFocusPainted(false);
        action.add(searchBtn);

        String[] cols = {
                "Report ID", "Service Name", "Coordinator",
                "Status", "End Date", "End Time", "Feedback"
        };
        model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(35);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(220, 240, 220));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        add(scroll, BorderLayout.SOUTH);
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

    public JTable getTable()               { return table; }
    public DefaultTableModel getModel()    { return model; }
    public JTextField getSearchField()     { return searchField; }
    public JButton getServicesButton()     { return servicesButton; }
    public JButton getVolunteersButton()   { return volunteersButton; }
    public JButton getCoordinatorsButton() { return coordinatorsButton; }
    public JButton getCategoryButton()     { return categoryButton; }
    public JButton getReportButton()       { return reportButton; }

    public void setData(java.util.List<Object[]> rows) {
        model.setRowCount(0);
        rows.forEach(model::addRow);
    }
}
