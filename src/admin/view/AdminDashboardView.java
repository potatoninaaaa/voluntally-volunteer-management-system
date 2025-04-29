package admin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminDashboardView extends JFrame {

    private JTable serviceTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton createServiceBtn, createCategoryBtn, servicesButton, volunteersButton, coordinatorsButton, categoryButton;

    public AdminDashboardView() {
        setTitle("VolunTally - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JLabel titleLabel = new JLabel("<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(255, 215, 0)); // Yellowish

        JLabel subtitleLabel = new JLabel("Admin");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));

        branding.add(titleLabel);
        branding.add(subtitleLabel);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);

        servicesButton = createNavButton("Services");
        volunteersButton = createNavButton("Volunteers");
        coordinatorsButton = createNavButton("Coordinators");
        categoryButton = createNavButton("Category");

        navPanel.add(servicesButton);
        navPanel.add(volunteersButton);
        navPanel.add(coordinatorsButton);
        navPanel.add(categoryButton);


        topPanel.add(branding, BorderLayout.WEST);
        topPanel.add(navPanel, BorderLayout.EAST);

        // Action/Search Panel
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

        createServiceBtn = new JButton("Create Service");
        createServiceBtn.setBackground(new Color(63, 94, 56));
        createServiceBtn.setForeground(Color.WHITE);
        createServiceBtn.setFocusPainted(false);

        createCategoryBtn = new JButton("Create Category");
        createCategoryBtn.setBackground(new Color(63, 94, 56));
        createCategoryBtn.setForeground(Color.WHITE);
        createCategoryBtn.setFocusPainted(false);

        actionPanel.add(sortLabel);
        actionPanel.add(searchField);
        actionPanel.add(searchBtn);
        actionPanel.add(createServiceBtn);
        actionPanel.add(createCategoryBtn);


        // Table Panel
        String[] columns = {"Service ID", "Service Name", "Volunteers", "Service Duration", "Status", "Action"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // non-editable
            }
        };

        serviceTable = new JTable(tableModel);
        serviceTable.setRowHeight(40);
        serviceTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        serviceTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        serviceTable.setSelectionBackground(new Color(220, 240, 220));

        JScrollPane scrollPane = new JScrollPane(serviceTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(actionPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private JButton createNavButton(String text) {
        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(63, 94, 56));
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        return button;
    }


    // For controller access
    public void setServiceData(List<Object[]> serviceData) {
        tableModel.setRowCount(0);
        for (Object[] row : serviceData) {
            tableModel.addRow(row);
        }
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getCreateServiceBtn() {
        return createServiceBtn;
    }

    public JButton getCreateCategoryBtn() {
        return createCategoryBtn;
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


    //for testing..
    //to remove if model and controller is oki na HAUSHDHAHAHh
    public static void main(String[] args) {
        SwingUtilities.invokeLater(AdminDashboardView::new);
    }
}