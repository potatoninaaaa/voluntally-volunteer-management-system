package coordinator.view;

import coordinator.model.ServiceModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CoordinatorServicesAssignedView extends JFrame {
    private JPanel servicesPanel;
    private JComboBox<String> sortCategoryCombo;
    private Color primaryGreen = new Color(71, 117, 76);
    private Color primaryYellow = new Color(255, 204, 0);
    private Color cardGreen = new Color(144, 190, 144);
    public JButton servicesLink, logoutLink, history;
    private int selectedServiceIndex = -1;
    private List<JButton> volunteerButtons = new ArrayList<>();
    private List<JButton> reportButtons = new ArrayList<>();

    private ActionListener volunteersButtonListener;
    private ActionListener reportButtonListener;

    public CoordinatorServicesAssignedView() {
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
        sortCategoryCombo = new JComboBox<>(new String[] {
                "Sort by category (A-Z)",
                "Sort by category (Z-A)",
                "Sort by start date (Newest first)",
                "Sort by start date (Oldest first)",
                "Sort by service name (A-Z)",
                "Sort by service name (Z-A)"
        });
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

        setVisible(true);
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

        servicesLink = new JButton("Services Assigned");
        styleHeaderButton(servicesLink, true);

        history = new JButton("History");
        styleHeaderButton(history, false);

        logoutLink = new JButton("Logout");
        styleHeaderButton(logoutLink, false);

        nav.add(servicesLink);
        nav.add(history);
        nav.add(logoutLink);

        header.add(nav, BorderLayout.EAST);
        return header;
    }

    private void styleHeaderButton(JButton button, boolean isActive) {
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(isActive ? primaryYellow : Color.WHITE);
    }

    public void displayServices(List<ServiceModel> services) {
        selectedServiceIndex = -1; // reset
        servicesPanel.removeAll();
        volunteerButtons.clear();
        reportButtons.clear();

        if (services == null || services.isEmpty()) {
            displayNoServicesMessage();
            return;
        }

        for (int i = 0; i < services.size(); i++) {
            JPanel card = createServiceCard(services.get(i), i);
            servicesPanel.add(card);
            servicesPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        }
        servicesPanel.revalidate();
        servicesPanel.repaint();
    }

    private void displayNoServicesMessage() {
        servicesPanel.setLayout(new GridBagLayout()); // Center the message vertically and horizontally
        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
        messagePanel.setBackground(new Color(235, 245, 235)); // Slightly lighter green
        messagePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 200, 170), 2),
                BorderFactory.createEmptyBorder(40, 40, 40, 40)));
        messagePanel.setMaximumSize(new Dimension(500, 250));
        messagePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel iconLabel = new JLabel("\uD83D\uDCCB"); // 📋 emoji
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 48));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        iconLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JLabel titleLabel = new JLabel("No Services Assigned");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel messageLabel = new JLabel(
                "<html><div style='text-align: center; line-height: 1.7;'>"
                        + "You have not been assigned to any services yet.<br>"
                        + "Please wait for an administrator to assign services to you."
                        + "</div></html>");
        messageLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        messagePanel.add(iconLabel);
        messagePanel.add(titleLabel);
        messagePanel.add(messageLabel);

        servicesPanel.removeAll();
        servicesPanel.add(messagePanel, new GridBagConstraints());
        servicesPanel.revalidate();
        servicesPanel.repaint();
    }

    private JPanel createServiceCard(ServiceModel service, int index) {
        JPanel card = new JPanel();
        card.setBackground(new Color(215, 232, 212)); // Soft green
        card.setLayout(new BorderLayout(10, 10));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 200, 170), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 230));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel(service.getServiceName());
        title.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel status = new JLabel(service.getServiceStatus().toUpperCase());
        status.setOpaque(true);
        status.setBackground(new Color(85, 160, 90)); // Green for "Completed"
        status.setForeground(Color.WHITE);
        status.setFont(new Font("SansSerif", Font.BOLD, 13));
        status.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        status.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(title, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        // CENTER
        JPanel infoGrid = new JPanel(new GridLayout(3, 2, 10, 8));
        infoGrid.setOpaque(false);
        infoGrid.add(new JLabel("<html><b>Service ID:</b> " + service.getServiceID() + "</html>"));
        infoGrid.add(new JLabel("<html><b>Category:</b> " + service.getCategoryName() + "</html>")); // Replace with
                                                                                                     // category name if
                                                                                                     // possible
        infoGrid.add(new JLabel("<html><b>Location:</b> " + service.getLocation() + "</html>"));
        infoGrid.add(
                new JLabel("<html><b>Start:</b> " + service.getStartDate() + " " + service.getStartTime() + "</html>"));
        infoGrid.add(new JLabel("<html><b>End:</b> " + service.getEndDate() + " " + service.getEndTime() + "</html>"));

        // BENEFICIARIES
        JPanel beneficiariesPanel = new JPanel();
        beneficiariesPanel.setLayout(new BoxLayout(beneficiariesPanel, BoxLayout.Y_AXIS));
        beneficiariesPanel.setOpaque(false);

        beneficiariesPanel.add(new JLabel("<html><b>Beneficiaries:</b></html>"));
        int count = 1;
        for (String b : service.getBeneficiaries()) {
            beneficiariesPanel.add(new JLabel("  " + (count++) + ". " + b));
        }

        // BUTTONS
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);

        JButton volunteersBtn = new JButton("Volunteers");
        volunteersBtn.setBackground(new Color(255, 214, 80));
        volunteersBtn.setFocusPainted(false);
        volunteersBtn.setActionCommand(String.valueOf(index));
        if (volunteersButtonListener != null)
            volunteersBtn.addActionListener(volunteersButtonListener);
        volunteerButtons.add(volunteersBtn);

        JButton reportBtn = new JButton("Completion Report");
        reportBtn.setBackground(new Color(255, 214, 80));
        reportBtn.setFocusPainted(false);
        reportBtn.setActionCommand(String.valueOf(index));
        if (reportButtonListener != null)
            reportBtn.addActionListener(reportButtonListener);
        reportButtons.add(reportBtn);

        buttonPanel.add(volunteersBtn);
        buttonPanel.add(reportBtn);

        // COMBINED CENTER & FOOTER
        JPanel contentArea = new JPanel(new BorderLayout());
        contentArea.setOpaque(false);
        contentArea.add(infoGrid, BorderLayout.NORTH);
        contentArea.add(beneficiariesPanel, BorderLayout.CENTER);
        contentArea.add(buttonPanel, BorderLayout.SOUTH);

        // ASSEMBLE CARD
        card.add(header, BorderLayout.NORTH);
        card.add(contentArea, BorderLayout.CENTER);

        return card;
    }

    public void setVolunteersButtonListener(ActionListener listener) {
        this.volunteersButtonListener = listener;
        for (JButton btn : volunteerButtons) {
            btn.addActionListener(listener);
        }
    }

    public void setReportButtonListener(ActionListener listener) {
        this.reportButtonListener = e -> {
            // Set the selected index from the button's action command
            selectedServiceIndex = Integer.parseInt(e.getActionCommand());
            listener.actionPerformed(e);
        };

        // Apply to existing buttons
        for (JButton btn : reportButtons) {
            btn.addActionListener(reportButtonListener);
        }
    }

    public void setSortListener(ActionListener listener) {
        sortCategoryCombo.addActionListener(listener);
    }

    public int getSortIndex() {
        return sortCategoryCombo.getSelectedIndex();
    }
}