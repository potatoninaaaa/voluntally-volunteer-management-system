package coordinator.view;

import coordinator.model.CompletionReport;
import coordinator.model.ServiceModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.ArrayList;

public class CoordinatorHistoryReportView extends JFrame {
    private JPanel historyPanel;
    private JComboBox<String> sortCategoryCombo;
    private JTextField searchField;
    private Color primaryGreen = new Color(71, 117, 76);
    private Color primaryYellow = new Color(255, 204, 0);
    private Color cardGreen = new Color(167, 204, 153);
    public JButton servicesLink, logoutLink, history;
    private List<CompletionReport> allReports;

    // Font and color settings to match Services Assigned view
    private final Font titleFont = new Font("Arial", Font.BOLD, 20);
    private final Font labelFont = new Font("Arial", Font.BOLD, 14);
    private final Font valueFont = new Font("Arial", Font.PLAIN, 14);
    private final Color white = Color.WHITE;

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
        mainContent.setBackground(new Color(250, 252, 247));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(250, 252, 247));
        JLabel titleLabel = new JLabel("Service Completion Reports:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 15));
        titleLabel.setForeground(new Color(120, 120, 120));
        titlePanel.add(titleLabel, BorderLayout.WEST);

        // Add search field
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(new Color(250, 252, 247));
        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(250, 30));
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.putClientProperty("JTextField.placeholderText",
                "Search by title, service, location, date, time...");
        searchPanel.add(new JLabel("Search: ")).setFont(new Font("Arial", Font.BOLD, 14));
        searchPanel.add(searchField);
        titlePanel.add(searchPanel, BorderLayout.CENTER);

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sortPanel.setBackground(new Color(250, 252, 247));
        sortCategoryCombo = new JComboBox<>(new String[] {
                "Sort by category (A-Z)",
                "Sort by category (Z-A)",
                "Sort by end date (Newest first)",
                "Sort by end date (Oldest first)",
                "Sort by service name (A-Z)",
                "Sort by service name (Z-A)"
        });
        sortPanel.add(new JLabel("Sort: ")).setFont(new Font("Arial", Font.PLAIN, 14));
        sortPanel.add(sortCategoryCombo);
        titlePanel.add(sortPanel, BorderLayout.EAST);

        mainContent.add(titlePanel, BorderLayout.NORTH);

        historyPanel = new JPanel();
        historyPanel.setLayout(new BoxLayout(historyPanel, BoxLayout.Y_AXIS));
        historyPanel.setBackground(new Color(250, 252, 247));
        JScrollPane scrollPane = new JScrollPane(historyPanel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(new Color(250, 252, 247));
        mainContent.add(scrollPane, BorderLayout.CENTER);

        add(mainContent, BorderLayout.CENTER);
        setMinimumSize(new Dimension(700, 400));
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
        this.allReports = reports;
        filterAndDisplayReports("");
    }

    private static class RoundedPanel extends JPanel {
        private final int cornerRadius;
        private final Color bgColor;

        public RoundedPanel(int radius, Color bgColor) {
            super();
            this.cornerRadius = radius;
            this.bgColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            // Draw drop shadow
            Color shadowColor = new Color(0, 0, 0, 40);
            int shadowOffset = 6;
            g2.setColor(shadowColor);
            g2.fillRoundRect(shadowOffset, shadowOffset, getWidth() - shadowOffset * 2, getHeight() - shadowOffset * 2,
                    cornerRadius, cornerRadius);
            // Draw gradient background
            GradientPaint gp = new GradientPaint(0, 0, bgColor.brighter(), 0, getHeight(), bgColor.darker());
            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, getWidth() - shadowOffset, getHeight() - shadowOffset, cornerRadius, cornerRadius);
            g2.dispose();
        }
    }

    private void filterAndDisplayReports(String searchText) {
        historyPanel.removeAll();
        searchText = searchText.toLowerCase();

        for (CompletionReport report : allReports) {
            if ("Cancelled".equalsIgnoreCase(report.getServiceStatus())) {
                continue;
            }

            boolean matches = searchText.isEmpty() ||
                    report.getServiceName().toLowerCase().contains(searchText) ||
                    String.valueOf(report.getServiceID()).toLowerCase().contains(searchText) ||
                    report.getLocation().toLowerCase().contains(searchText) ||
                    report.getEndDate().toLowerCase().contains(searchText) ||
                    report.getEndTime().toLowerCase().contains(searchText);

            if (!matches) {
                continue;
            }

            JPanel card = new RoundedPanel(32, cardGreen);
            card.setLayout(new GridBagLayout());
            card.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 240));
            card.setOpaque(false);

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.BOTH;

            // Title
            JLabel serviceTitle = new JLabel(report.getServiceName());
            serviceTitle.setFont(titleFont);
            serviceTitle.setForeground(white);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 1;
            gbc.weightx = 1;
            gbc.anchor = GridBagConstraints.NORTHWEST;
            gbc.insets = new Insets(0, 0, 8, 0);
            card.add(serviceTitle, gbc);

            // Status (top right)
            JLabel serviceStatus = new JLabel(report.getServiceStatus());
            serviceStatus.setFont(new Font("Arial", Font.BOLD, 18));
            serviceStatus.setForeground(white);
            serviceStatus.setHorizontalAlignment(SwingConstants.CENTER);
            serviceStatus.setOpaque(false);
            gbc.gridx = 1;
            gbc.gridy = 0;
            gbc.gridwidth = 1;
            gbc.weightx = 1;
            gbc.anchor = GridBagConstraints.NORTH;
            gbc.insets = new Insets(0, 0, 8, 0);
            card.add(serviceStatus, gbc);

            // Info left
            JPanel infoPanel = new JPanel();
            infoPanel.setOpaque(false);
            infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
            infoPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
            JLabel idLabel = new JLabel("<html><b>Service ID:</b> <span style='font-weight:normal;'>"
                    + report.getServiceID() + "</span></html>");
            idLabel.setFont(labelFont);
            idLabel.setForeground(white);
            infoPanel.add(idLabel);
            JLabel locLabel = new JLabel("<html><b>Location:</b> <span style='font-weight:normal;'>"
                    + report.getLocation() + "</span></html>");
            locLabel.setFont(labelFont);
            locLabel.setForeground(white);
            infoPanel.add(locLabel);
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.gridwidth = 1;
            gbc.weightx = 1;
            gbc.anchor = GridBagConstraints.NORTHWEST;
            gbc.insets = new Insets(0, 0, 12, 24);
            card.add(infoPanel, gbc);

            // Info right
            JPanel rightPanel = new JPanel();
            rightPanel.setOpaque(false);
            rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
            rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
            JLabel endDateLabel = new JLabel("<html><b>End Date:</b> <span style='font-weight:normal;'>"
                    + report.getEndDate() + "</span></html>");
            endDateLabel.setFont(labelFont);
            endDateLabel.setForeground(white);
            rightPanel.add(endDateLabel);
            JLabel endTimeLabel = new JLabel("<html><b>End Time:</b> <span style='font-weight:normal;'>"
                    + report.getEndTime() + "</span></html>");
            endTimeLabel.setFont(labelFont);
            endTimeLabel.setForeground(white);
            rightPanel.add(endTimeLabel);
            gbc.gridx = 1;
            gbc.gridy = 1;
            gbc.gridwidth = 1;
            gbc.weightx = 1;
            gbc.anchor = GridBagConstraints.NORTH;
            gbc.insets = new Insets(0, 24, 12, 0);
            card.add(rightPanel, gbc);

            // Feedback (bottom, spanning both columns)
            JLabel feedbackLabel = new JLabel("<html><b>Feedback:</b> <span style='font-weight:normal;'>"
                    + report.getFeedback() + "</span></html>");
            feedbackLabel.setFont(labelFont);
            feedbackLabel.setForeground(white);
            gbc.gridx = 0;
            gbc.gridy = 2;
            gbc.gridwidth = 2;
            gbc.weightx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.insets = new Insets(0, 0, 0, 0);
            card.add(feedbackLabel, gbc);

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

    public void setSearchListener() {
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filterAndDisplayReports(searchField.getText());
            }
        });
    }
}
