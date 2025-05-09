package coordinator.view;

import coordinator.model.CompletionReport;
import coordinator.model.ServiceModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.border.EmptyBorder;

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
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(getWidth(), 70));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(new EmptyBorder(0, 20, 0, 0));
        JLabel titleLabel = new JLabel(
                "<html><span style='color:white;'>Volun</span>"
                        + "<span style='color:#FFCB05;'>Tally</span></html>"
        );
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        JLabel subtitleLabel = new JLabel("Coordinator");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setBorder(new EmptyBorder(0, 5, 0, 0));
        branding.add(titleLabel);
        branding.add(subtitleLabel);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);
        servicesLink = createNavButton("Services Assigned",   Color.WHITE);
        history      = createNavButton("History",             new Color(255, 203, 5));
        logoutLink   = createNavButton("Logout",              Color.WHITE);
        navPanel.add(servicesLink);
        navPanel.add(history);
        navPanel.add(logoutLink);

        topPanel.add(branding, BorderLayout.WEST);
        topPanel.add(navPanel, BorderLayout.EAST);
        return topPanel;
    }

    // reuse the same helper
    private JButton createNavButton(String text, Color fg) {
        JButton btn = new JButton(text);
        btn.setForeground(fg);
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn.setBackground(new Color(63, 94, 56));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        return btn;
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

            JPanel card = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D)g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
                    // fill rounded rect
                    g2.setColor(cardGreen);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                    g2.dispose();
                }
            };
            card.setOpaque(false);
            card.setLayout(new BorderLayout());
            card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
            card.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel serviceTitle = new JLabel(report.getServiceName());
            serviceTitle.setFont(new Font("SansSerif", Font.BOLD, 20));

            JLabel serviceStatus = new JLabel(
                    "SERVICE STATUS: " + report.getServiceStatus().toUpperCase()
            );
            serviceStatus.setFont(new Font("SansSerif", Font.BOLD, 16));
            serviceStatus.setForeground(Color.WHITE);

            JPanel header = new JPanel(new BorderLayout());
            header.setOpaque(false);
            header.add(serviceTitle, BorderLayout.WEST);
            header.add(serviceStatus, BorderLayout.EAST);

            // ── Body ──
            JPanel center = new JPanel(new GridLayout(3, 2, 10, 5));
            center.setOpaque(false);
            center.add(new JLabel("<html><b>Service ID:</b> " + report.getServiceID() + "</html>"));
            center.add(new JLabel("<html><b>Location:</b> "   + report.getLocation() + "</html>"));
            center.add(new JLabel("<html><b>Actual End Date:</b> " + report.getEndDate() + "</html>"));
            center.add(new JLabel("<html><b>Actual End Time:</b> " + report.getEndTime() + "</html>"));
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
