package coordinator.view;

import coordinator.model.CompletionReport;
import coordinator.model.ServiceModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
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
        sortCategoryCombo = new JComboBox<>(new String[] {
                "Sort by category (A-Z)",
                "Sort by category (Z-A)",
                "Sort by end date (Newest first)",
                "Sort by end date (Oldest first)",
                "Sort by service name (A-Z)",
                "Sort by service name (Z-A)"
        });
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
        styleHeaderButton(servicesLink, false);

        history = new JButton("History");
        styleHeaderButton(history, true);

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

    public void displayHistory(List<CompletionReport> reports) {
        historyPanel.removeAll();

        for (CompletionReport report : reports) {
            if ("Cancelled".equalsIgnoreCase(report.getServiceStatus())) {
                continue;
            }

            JPanel card = new JPanel();
            card.setBackground(cardGreen);
            card.setLayout(new BorderLayout());
            card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
            card.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel serviceTitle = new JLabel(report.getServiceName());
            serviceTitle.setFont(new Font("SansSerif", Font.BOLD, 20));

            JLabel serviceStatus = new JLabel(report.getServiceStatus());
            serviceStatus.setFont(new Font("SansSerif", Font.BOLD, 16));
            serviceStatus.setForeground(Color.WHITE);
            serviceStatus.setHorizontalAlignment(SwingConstants.RIGHT);

            JPanel header = new JPanel(new BorderLayout());
            header.setOpaque(false);
            header.add(serviceTitle, BorderLayout.WEST);
            header.add(serviceStatus, BorderLayout.EAST);

            JPanel center = new JPanel(new GridLayout(3, 2, 10, 5));
            center.setOpaque(false);
            center.add(new JLabel("<html><b>Service ID:</b> " + report.getServiceID() + "</html>"));
            center.add(new JLabel("<html><b>Location:</b> " + report.getLocation() + "</html>"));
            center.add(new JLabel("<html><b>End Date:</b> " + report.getEndDate() + "</html>"));
            center.add(new JLabel("<html><b>End Time:</b> " + report.getEndTime() + "</html>"));
            center.add(new JLabel("<html><b>Feedback:</b> " + report.getFeedback() + "</html>"));

            card.add(header, BorderLayout.NORTH);
            card.add(center, BorderLayout.CENTER);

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

    public void setSortListener(ActionListener listener) {
        sortCategoryCombo.addActionListener(listener);
    }

    public int getSortIndex() {
        return sortCategoryCombo.getSelectedIndex();
    }
}
