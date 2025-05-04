package coordinator.view;

import coordinator.model.ServiceModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CoordinatorHistoryReportView extends JFrame {
    private JPanel historyPanel;
    private JComboBox<String> sortCategoryCombo;
    private Color primaryGreen = new Color(71, 117, 76);
    private Color primaryYellow = new Color(255, 204, 0);
    private Color cardGreen = new Color(167, 204, 153);
    public JButton servicesLink, logoutLink, history;

    public CoordinatorHistoryReportView() {
        setTitle("VolunTally - History Report");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel headerPanel = createHeader();
        add(headerPanel, BorderLayout.NORTH);

        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel titlePanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Service Completion Reports:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titlePanel.add(titleLabel, BorderLayout.WEST);

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sortCategoryCombo = new JComboBox<>(new String[] {"Sort by category", "Sort by date"});
        sortPanel.add(new JLabel("Sort: "));
        sortPanel.add(sortCategoryCombo);
        titlePanel.add(sortPanel, BorderLayout.EAST);

        mainContent.add(titlePanel, BorderLayout.NORTH);

        historyPanel = new JPanel();
        historyPanel.setLayout(new BoxLayout(historyPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(historyPanel);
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

        JLabel logo = new JLabel("VolunTally");
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);
        header.add(logo, BorderLayout.WEST);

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

    public void displayHistory(List<ServiceModel> completedServices) {
        historyPanel.removeAll();

        for (ServiceModel service : completedServices) {
            JPanel card = new JPanel();
            card.setBackground(cardGreen);
            card.setLayout(new BorderLayout());
            card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
            card.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel serviceTitle = new JLabel(service.getServiceName());
            serviceTitle.setFont(new Font("SansSerif", Font.BOLD, 20));

            JLabel serviceStatus = new JLabel(service.getServiceStatus());
            serviceStatus.setFont(new Font("SansSerif", Font.BOLD, 16));
            serviceStatus.setForeground(Color.WHITE);
            serviceStatus.setHorizontalAlignment(SwingConstants.RIGHT);

            JPanel header = new JPanel(new BorderLayout());
            header.setOpaque(false);
            header.add(serviceTitle, BorderLayout.WEST);
            header.add(serviceStatus, BorderLayout.EAST);

            JPanel center = new JPanel(new GridLayout(2, 2, 10, 5));
            center.setOpaque(false);
            center.add(new JLabel("<html><b>Service ID:</b> " + service.getServiceID() + "</html>"));
            center.add(new JLabel("<html><b>Location:</b> " + service.getLocation() + "</html>"));
            center.add(new JLabel("<html><b>Start:</b> " + service.getStartDate() + " " + service.getStartTime() + "</html>"));
            center.add(new JLabel("<html><b>End:</b> " + service.getEndDate() + " " + service.getEndTime() + "</html>"));

            JPanel bottom = new JPanel();
            bottom.setOpaque(false);
            bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
            bottom.add(new JLabel("<html><b>Beneficiaries:</b></html>"));
            int count = 1;
            for (String b : service.getBeneficiaries()) {
                bottom.add(new JLabel(count++ + ". " + b));
            }

            card.add(header, BorderLayout.NORTH);
            card.add(center, BorderLayout.CENTER);
            card.add(bottom, BorderLayout.SOUTH);

            historyPanel.add(card);
            historyPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        }

        historyPanel.revalidate();
        historyPanel.repaint();
    }

    public JComboBox<String> getSortCategoryCombo() {
        return sortCategoryCombo;
    }

    public void setServicesLinkListener(ActionListener listener) {
        servicesLink.addActionListener(listener);
    }

    public void setLogoutLinkListener(ActionListener listener) {
        logoutLink.addActionListener(listener);
    }

    public void setHistoryLinkListener(ActionListener listener) {
        history.addActionListener(listener);
    }
}
