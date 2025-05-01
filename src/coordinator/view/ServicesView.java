package coordinator.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class ServicesView extends JFrame {
    private JPanel servicesPanel;
    private JComboBox<String> sortCategoryCombo;
    private Color primaryGreen = new Color(71, 117, 76);
    private Color primaryYellow = new Color(255, 204, 0);
    private Color cardGreen = new Color(144, 190, 144);

    public ServicesView() {
        setTitle("VolunTally");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Create main layout
        setLayout(new BorderLayout());

        // Create header
        JPanel headerPanel = createHeader();
        add(headerPanel, BorderLayout.NORTH);

        // Create main content
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Services section title and sort
        JPanel titlePanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Services You Lead:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titlePanel.add(titleLabel, BorderLayout.WEST);

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sortCategoryCombo = new JComboBox<>(new String[] { "Sort per category" });
        sortPanel.add(new JLabel("Sort: "));
        sortPanel.add(sortCategoryCombo);
        titlePanel.add(sortPanel, BorderLayout.EAST);

        mainContent.add(titlePanel, BorderLayout.NORTH);

        // Services panel with scroll
        servicesPanel = new JPanel();
        servicesPanel.setLayout(new BoxLayout(servicesPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(servicesPanel);
        scrollPane.setBorder(null);
        mainContent.add(scrollPane, BorderLayout.CENTER);

        add(mainContent, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(primaryGreen);
        header.setPreferredSize(new Dimension(getWidth(), 60));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Logo
        JLabel logo = new JLabel("VolunTally");
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);
        header.add(logo, BorderLayout.WEST);

        // Navigation
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        nav.setBackground(primaryGreen);

        JLabel servicesLink = new JLabel("Services Assigned");
        servicesLink.setForeground(primaryYellow);
        servicesLink.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel logoutLink = new JLabel("Logout");
        logoutLink.setForeground(Color.WHITE);
        logoutLink.setFont(new Font("Arial", Font.BOLD, 14));

        nav.add(servicesLink);
        nav.add(Box.createHorizontalStrut(20));
        nav.add(logoutLink);

        header.add(nav, BorderLayout.EAST);
        return header;
    }

    public void addServiceCard(String serviceId, String serviceName, String category,
            String location, String startDate, String startTime,
            String endDate, String endTime, String status,
            List<String> beneficiaries) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(cardGreen);
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        card.setMaximumSize(new Dimension(900, 150));

        // Left side - Service info
        JPanel leftPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        leftPanel.setBackground(cardGreen);

        // Title and status
        JPanel titleStatusPanel = new JPanel(new BorderLayout());
        titleStatusPanel.setBackground(cardGreen);
        JLabel nameLabel = new JLabel(serviceName);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleStatusPanel.add(nameLabel, BorderLayout.WEST);
        JLabel statusLabel = new JLabel(status);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleStatusPanel.add(statusLabel, BorderLayout.EAST);

        // Service details
        JPanel detailsPanel = new JPanel(new GridLayout(3, 2, 10, 5));
        detailsPanel.setBackground(cardGreen);
        detailsPanel.add(new JLabel("Service ID: " + serviceId));
        detailsPanel.add(new JLabel("Category: " + category));
        detailsPanel.add(new JLabel("Location: " + location));
        detailsPanel.add(new JLabel("START"));
        detailsPanel.add(new JLabel("Date: " + startDate));
        detailsPanel.add(new JLabel("Time: " + startTime));
        detailsPanel.add(new JLabel("END"));
        detailsPanel.add(new JLabel("Date: " + endDate));
        detailsPanel.add(new JLabel("Time: " + endTime));

        leftPanel.add(titleStatusPanel);
        leftPanel.add(detailsPanel);

        // Right side - Beneficiaries and buttons
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(cardGreen);

        // Beneficiaries
        JPanel beneficiariesPanel = new JPanel();
        beneficiariesPanel.setLayout(new BoxLayout(beneficiariesPanel, BoxLayout.Y_AXIS));
        beneficiariesPanel.setBackground(cardGreen);
        JLabel benefLabel = new JLabel("BENEFICIARIES:");
        beneficiariesPanel.add(benefLabel);
        for (String beneficiary : beneficiaries) {
            beneficiariesPanel.add(new JLabel(beneficiary));
        }

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(cardGreen);
        JButton volunteersBtn = createStyledButton("Volunteers");
        JButton reportBtn = createStyledButton("Completion Report");
        buttonPanel.add(volunteersBtn);
        buttonPanel.add(reportBtn);

        rightPanel.add(beneficiariesPanel, BorderLayout.CENTER);
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);

        card.add(leftPanel, BorderLayout.CENTER);
        card.add(rightPanel, BorderLayout.EAST);

        servicesPanel.add(card);
        servicesPanel.add(Box.createVerticalStrut(10));
        revalidate();
        repaint();
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(primaryYellow);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        return button;
    }

    public void addLogoutListener(ActionListener listener) {
        // TODO: Add logout functionality
    }

    public void addVolunteersListener(ActionListener listener) {
        // TODO: Add volunteers button functionality
    }

    public void addReportListener(ActionListener listener) {
        // TODO: Add report button functionality
    }
}