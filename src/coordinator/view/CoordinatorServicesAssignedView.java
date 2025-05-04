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
        servicesLink.setForeground(primaryYellow);
        servicesLink.setFont(new Font("Arial", Font.BOLD, 14));

        history = new JButton("History");
        history.setForeground(primaryYellow);
        history.setFont(new Font("Arial", Font.BOLD, 14));


        logoutLink = new JButton("Logout");
        logoutLink.setForeground(Color.WHITE);
        logoutLink.setFont(new Font("Arial", Font.BOLD, 14));

        nav.add(servicesLink);
        nav.add(history);
        nav.add(logoutLink);

        header.add(nav, BorderLayout.EAST);
        return header;
    }

    public void displayServices(List<ServiceModel> services) {
        selectedServiceIndex = -1; // reset
        servicesPanel.removeAll();
        volunteerButtons.clear();
        reportButtons.clear();
        for (int i = 0; i < services.size(); i++) {
            JPanel card = createServiceCard(services.get(i), i);
            servicesPanel.add(card);
            servicesPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        }
        servicesPanel.revalidate();
        servicesPanel.repaint();
    }

    private JPanel createServiceCard(ServiceModel service, int index) {
        JPanel card = new JPanel();
        card.setBackground(new Color(167, 204, 153));
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Header with title and status
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel(service.getServiceName());
        title.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel status = new JLabel(service.getServiceStatus());
        status.setFont(new Font("SansSerif", Font.BOLD, 16));
        status.setForeground(new Color(255, 255, 255));
        status.setHorizontalAlignment(SwingConstants.RIGHT);

        header.add(title, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        // Center info (location, date/time, category)
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(2, 2, 10, 5));
        center.setOpaque(false);

        center.add(new JLabel("<html><b>Service ID:</b> " + service.getServiceID() + "</html>"));
//        center.add(new JLabel("<html><b>Category:</b> " + service.getCategoryID() + "</html>")); // to fix.. to be category name.. to b e fix in the query
        center.add(new JLabel("<html><b>Location:</b> " + service.getLocation() + "</html>"));
        center.add(new JLabel("<html><b>Start:</b> " + service.getStartDate() + " " + service.getStartTime() + "</html>"));
        center.add(new JLabel("<html><b>End:</b> " + service.getEndDate() + " " + service.getEndTime() + "</html>"));

        // Beneficiaries list
        JPanel beneficiariesPanel = new JPanel();
        beneficiariesPanel.setLayout(new BoxLayout(beneficiariesPanel, BoxLayout.Y_AXIS));
        beneficiariesPanel.setOpaque(false);

        beneficiariesPanel.add(new JLabel("<html><b>Beneficiaries:</b></html>"));
        int count = 1;
        for (String b : service.getBeneficiaries()) {
            beneficiariesPanel.add(new JLabel(count++ + ". " + b));
        }

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);

        JButton volunteersBtn = new JButton("Volunteers");
        volunteersBtn.setBackground(new Color(255, 214, 80));
        volunteersBtn.setFocusPainted(false);

        volunteersBtn.setActionCommand(String.valueOf(index));
        if (volunteersButtonListener != null) {
            volunteersBtn.addActionListener(volunteersButtonListener);
        }

        volunteerButtons.add(volunteersBtn);

        JButton reportBtn = new JButton("Completion Report");
        reportBtn.setBackground(new Color(255, 214, 80));
        reportBtn.setFocusPainted(false);

        reportBtn.setActionCommand(String.valueOf(index)); // Important for identifying which service
        if (reportButtonListener != null) {
            reportBtn.addActionListener(reportButtonListener);
        }

        reportButtons.add(reportBtn);

        buttonPanel.add(volunteersBtn);
        buttonPanel.add(reportBtn);

        // Add all sections to card
        card.add(header, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(beneficiariesPanel, BorderLayout.WEST);
        bottom.add(buttonPanel, BorderLayout.EAST);

        card.add(bottom, BorderLayout.SOUTH);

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
}