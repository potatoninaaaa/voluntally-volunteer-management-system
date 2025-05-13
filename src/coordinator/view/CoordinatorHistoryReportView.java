package coordinator.view;

import coordinator.model.CompletionReport;
import coordinator.model.ServiceModel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.ArrayList;
import javax.swing.plaf.basic.BasicTextFieldUI;

public class CoordinatorHistoryReportView extends JFrame {
    private JPanel historyPanel;
    private JComboBox<String> sortCategoryCombo;
    private JTextField searchField;
    private JComboBox<String> searchByCombo;
    private JButton searchButton;
    private Color headerGreen = new Color(71, 117, 76); // #47754C
    private Color headerYellow = new Color(255, 204, 0); // #FFCC00
    private Color cardShadow = new Color(180, 200, 170, 80); // subtle shadow
    private Color mainBg = new Color(250, 252, 247); // almost white
    private Color sectionGray = new Color(120, 120, 120); // for section titles
    private Font poppinsBold = new Font("Arial", Font.BOLD, 22); // Use Arial as fallback
    private Font poppinsRegular = new Font("Arial", Font.PLAIN, 16);
    private Font poppinsSmall = new Font("Arial", Font.PLAIN, 13);
    public JButton servicesLink, logoutLink, history;
    private List<CompletionReport> allReports;

    // Font and color settings to match Services Assigned view
    private final Font titleFont = new Font("Arial", Font.BOLD, 20);
    private final Font labelFont = new Font("Arial", Font.BOLD, 14);
    private final Font valueFont = new Font("Arial", Font.PLAIN, 14);
    private final Color white = Color.WHITE;

    private Timer spinnerTimer;
    private int spinnerAngle = 0;
    private Icon defaultSearchIcon;

    public CoordinatorHistoryReportView() {
        setTitle("VolunTally - History Report");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        getContentPane().setBackground(mainBg);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);

        JPanel headerPanel = createHeader();
        add(headerPanel, BorderLayout.NORTH);

        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(mainBg);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Remove old top area and replace with Services Assigned style search/sort bar
        JPanel topBar = new JPanel(new GridBagLayout());
        topBar.setBackground(mainBg);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 8, 0, 8);
        gbc.gridy = 0;

        // 'Services Completion Reports:' label
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel titleLabel = new JLabel("Services Completion Reports:");
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        titleLabel.setForeground(new Color(34, 34, 34));
        topBar.add(titleLabel, gbc);

        // Search field
        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(220, 32));
        searchField.setMaximumSize(new Dimension(220, 32));
        searchField.setMinimumSize(new Dimension(220, 32));
        searchField.setForeground(new Color(34, 34, 34));
        searchField.setToolTipText("Type to search by ID, Service Name, or Location");
        topBar.add(searchField, gbc);

        // Search button
        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchButton.setBackground(headerYellow);
        searchButton.setForeground(headerGreen);
        searchButton.setFocusPainted(false);
        topBar.add(searchButton, gbc);

        // Spacer
        gbc.gridx = 3;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        topBar.add(Box.createRigidArea(new Dimension(10, 0)), gbc);

        // 'Sort by:' label
        gbc.gridx = 4;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel sortLabel = new JLabel("Sort by:");
        sortLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        sortLabel.setForeground(new Color(80, 80, 80));
        String[] sortOptions = {
                "Service Status (Default)",
                "Service Status (Reverse)",
                "End Date (Newest)",
                "End Date (Oldest)",
                "Service Name (A–Z)",
                "Service Name (Z–A)"
        };
        sortCategoryCombo = new JComboBox<>(sortOptions);
        sortCategoryCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        sortCategoryCombo.setPreferredSize(new Dimension(220, 32));
        sortCategoryCombo.setBackground(Color.WHITE);
        sortCategoryCombo.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true));
        sortCategoryCombo.setToolTipText("Default order: Pending, Active, Completed, Cancelled");
        sortCategoryCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected,
                        cellHasFocus);
                label.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
                label.setFont(new Font("Arial", Font.PLAIN, 14));
                return label;
            }
        });
        topBar.add(sortLabel, gbc);

        // Sort dropdown
        gbc.gridx = 5;
        topBar.add(sortCategoryCombo, gbc);

        mainContent.add(topBar, BorderLayout.NORTH);

        historyPanel = new JPanel();
        historyPanel.setLayout(new BoxLayout(historyPanel, BoxLayout.Y_AXIS));
        historyPanel.setBackground(mainBg); // or any color you prefer
        JScrollPane scrollPane = new JScrollPane(historyPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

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
                        + "<span style='color:#FFCB05;'>Tally</span></html>");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        JLabel subtitleLabel = new JLabel("Coordinator");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setBorder(new EmptyBorder(0, 5, 0, 0));
        branding.add(titleLabel);
        branding.add(subtitleLabel);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);
        servicesLink = createNavButton("Services Assigned", Color.white);
        history = createNavButton("History", new Color(255, 203, 5));
        logoutLink = createNavButton("Logout", Color.WHITE);
        navPanel.add(servicesLink);
        navPanel.add(history);
        navPanel.add(logoutLink);

        topPanel.add(branding, BorderLayout.WEST);
        topPanel.add(navPanel, BorderLayout.EAST);
        return topPanel;
    }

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
        button.setFont(poppinsBold.deriveFont(16f));
        button.setForeground(isActive ? headerYellow : Color.WHITE);
    }

    public void displayHistory(List<CompletionReport> reports) {
        this.allReports = reports;
        if (searchField != null) {
            filterAndDisplayReports(searchField.getText());
        } else {
            filterAndDisplayReports("");
        }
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
            Color shadowColor = new Color(0, 0, 0, 40);
            int shadowOffset = 6;
            g2.setColor(shadowColor);
            g2.fillRoundRect(shadowOffset, shadowOffset, getWidth() - shadowOffset * 2, getHeight() - shadowOffset * 2,
                    cornerRadius, cornerRadius);
            GradientPaint gp = new GradientPaint(0, 0, bgColor.brighter(), 0, getHeight(), bgColor.darker());
            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, getWidth() - shadowOffset, getHeight() - shadowOffset, cornerRadius, cornerRadius);
            g2.dispose();
        }
    }

    private void filterAndDisplayReports(String searchText) {
        historyPanel.removeAll();
        if (allReports == null)
            return;

        for (CompletionReport r : allReports) {
            if ("Cancelled".equalsIgnoreCase(r.getServiceStatus()))
                continue;

            JPanel card = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(167, 204, 153));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                }
            };
            card.setLayout(new GridBagLayout());
            card.setOpaque(false);
            card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.BOTH;

            JLabel lblTitle = new JLabel(r.getServiceName());
            lblTitle.setFont(titleFont);
            lblTitle.setForeground(new Color(34, 34, 34));
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.weightx = 1;
            gbc.insets = new Insets(0, 0, 8, 0);
            card.add(lblTitle, gbc);

            JLabel lblStatus = new JLabel("Service status: " + r.getServiceStatus());
            lblStatus.setFont(labelFont);
            lblStatus.setForeground(new Color(34, 34, 34));
            lblStatus.setHorizontalAlignment(SwingConstants.RIGHT);
            gbc.gridx = 2;
            gbc.gridy = 0;
            gbc.weightx = 0;
            gbc.insets = new Insets(0, 0, 8, 0);
            card.add(lblStatus, gbc);

            JPanel info = new JPanel(new GridLayout(3, 2, 8, 4));
            info.setOpaque(false);
            JLabel idLabel = new JLabel("<html><b>Service ID:</b> " + r.getServiceID() + "</html>");
            idLabel.setForeground(new Color(34, 34, 34));
            info.add(idLabel);
            JLabel locLabel = new JLabel("<html><b>Location:</b> " + r.getLocation() + "</html>");
            locLabel.setForeground(new Color(34, 34, 34));
            info.add(locLabel);
            JLabel endDateLabel = new JLabel("<html><b>Actual End Date:</b> " + r.getEndDate() + "</html>");
            endDateLabel.setForeground(new Color(34, 34, 34));
            info.add(endDateLabel);
            JLabel endTimeLabel = new JLabel("<html><b>Actual End Time:</b> " + r.getEndTime() + "</html>");
            endTimeLabel.setForeground(new Color(34, 34, 34));
            info.add(endTimeLabel);
            JLabel feedbackLabel = new JLabel("<html><b>Feedback:</b> " + r.getFeedback() + "</html>");
            feedbackLabel.setForeground(new Color(34, 34, 34));
            info.add(feedbackLabel);
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.gridwidth = 3;
            gbc.insets = new Insets(0, 0, 0, 0);
            card.add(info, gbc);

            historyPanel.add(card);
            historyPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        }

        historyPanel.revalidate();
        historyPanel.repaint();
    }

    private JLabel makeStyledLabel(String label, String value) {
        JLabel lbl = new JLabel("<html><b>" + label + ":</b> <span style='font-weight:normal;'>"
                + value + "</span></html>");
        lbl.setFont(labelFont);
        lbl.setForeground(white);
        return lbl;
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
                String searchText = searchField.getText().toLowerCase();
                for (Component comp : historyPanel.getComponents()) {
                    if (comp instanceof JPanel) {
                        JPanel card = (JPanel) comp;
                        boolean visible = false;
                        for (Component innerComp : card.getComponents()) {
                            if (innerComp instanceof JLabel) {
                                JLabel label = (JLabel) innerComp;
                                String text = label.getText().toLowerCase();
                                if (text.contains(searchText)) {
                                    visible = true;
                                    break;
                                }
                            } else if (innerComp instanceof JPanel) {
                                for (Component subComp : ((JPanel) innerComp).getComponents()) {
                                    if (subComp instanceof JLabel) {
                                        JLabel label = (JLabel) subComp;
                                        String text = label.getText().toLowerCase();
                                        if (text.contains(searchText)) {
                                            visible = true;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (visible)
                                break;
                        }
                        card.setVisible(visible);
                    }
                }
                historyPanel.revalidate();
                historyPanel.repaint();
            }
        });
    }

    public JComboBox<String> getSearchByCombo() {
        return searchByCombo;
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getSearchButton() {
        return searchButton;
    }

    public void sortReports() {
        if (allReports == null)
            return;

        int sortIndex = sortCategoryCombo.getSelectedIndex();
        switch (sortIndex) {
            case 0: // Service Name (A-Z)
                allReports.sort((a, b) -> a.getServiceName().compareToIgnoreCase(b.getServiceName()));
                break;
            case 1: // Service Name (Z-A)
                allReports.sort((a, b) -> b.getServiceName().compareToIgnoreCase(a.getServiceName()));
                break;
            case 2: // End Date (Newest)
                allReports.sort((a, b) -> b.getEndDate().compareTo(a.getEndDate()));
                break;
            case 3: // End Date (Oldest)
                allReports.sort((a, b) -> a.getEndDate().compareTo(b.getEndDate()));
                break;
            case 4: // Service ID (A-Z)
                allReports.sort((a, b) -> Integer.compare(a.getServiceID(), b.getServiceID()));
                break;
            case 5: // Service ID (Z-A)
                allReports.sort((a, b) -> Integer.compare(b.getServiceID(), a.getServiceID()));
                break;
        }

        displayHistory(allReports);
    }

    public void setSearchLoading(boolean loading) {
        if (loading) {
            if (spinnerTimer == null) {
                spinnerTimer = new Timer(50, e -> {
                }); // No icon logic
            }
            spinnerTimer.start();
            searchButton.setText("Searching...");
        } else {
            if (spinnerTimer != null)
                spinnerTimer.stop();
            searchButton.setText("Search");
        }
    }

    // Helper class for rotating icon
    private static class RotatingIcon implements Icon {
        private final Icon icon;
        private final int angle;

        public RotatingIcon(Icon icon, int angle) {
            this.icon = icon;
            this.angle = angle;
        }

        public int getIconWidth() {
            return icon.getIconWidth();
        }

        public int getIconHeight() {
            return icon.getIconHeight();
        }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            int cx = x + icon.getIconWidth() / 2;
            int cy = y + icon.getIconHeight() / 2;
            g2.rotate(Math.toRadians(angle), cx, cy);
            icon.paintIcon(c, g2, x, y);
            g2.dispose();
        }
    }

}