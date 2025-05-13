package coordinator.view;

import coordinator.model.ServiceModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicTextFieldUI;

public class CoordinatorServicesAssignedView extends JFrame {
    private JPanel servicesPanel;
    private JComboBox<String> sortCategoryCombo;
    public JButton servicesLink, logoutLink, history;
    private List<JButton> volunteerButtons = new ArrayList<>();
    private List<JButton> reportButtons = new ArrayList<>();

    private ActionListener volunteersButtonListener;
    private ActionListener reportButtonListener;

    private JTextField searchField;
    private JButton searchButton;

    private Color headerGreen = new Color(71, 117, 76); // #47754C
    private Color headerYellow = new Color(255, 204, 0); // #FFCC00
    private Color cardShadow = new Color(180, 200, 170, 80); // subtle shadow
    private Color mainBg = new Color(250, 252, 247); // almost white
    private Color sectionGray = new Color(120, 120, 120); // for section titles
    private Font poppinsBold = new Font("Arial", Font.BOLD, 22); // Use Arial as fallback
    private Font poppinsRegular = new Font("Arial", Font.PLAIN, 16);
    private Font poppinsSmall = new Font("Arial", Font.PLAIN, 13);

    private Timer spinnerTimer;
    private int spinnerAngle = 0;
    private Icon defaultSearchIcon;

    public CoordinatorServicesAssignedView() {
        setTitle("VolunTally");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        getContentPane().setBackground(mainBg);
        setLayout(new BorderLayout());
        JPanel headerPanel = createHeader();
        add(headerPanel, BorderLayout.NORTH);
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(mainBg);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JPanel topBar = new JPanel(new GridBagLayout());
        topBar.setBackground(mainBg);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 8, 0, 8);
        gbc.gridy = 0;

        // 'Services You Lead:' label
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel titleLabel = new JLabel("Services You Lead:");
        titleLabel.setFont(poppinsRegular.deriveFont(Font.PLAIN, 15f));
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

        // 'Sort by:' label
        gbc.gridx = 4;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel sortLabel = new JLabel("Sort by:");
        sortLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        sortLabel.setForeground(new Color(80, 80, 80));
        String[] sortOptions = {
                "Category (A–Z)",
                "Category (Z–A)",
                "Start Date (Newest)",
                "Start Date (Oldest)",
                "Service Name (A–Z)",
                "Service Name (Z–A)"
        };
        sortCategoryCombo = new JComboBox<>(sortOptions);
        sortCategoryCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        sortCategoryCombo.setPreferredSize(new Dimension(200, 32));
        sortCategoryCombo.setBackground(Color.WHITE);
        sortCategoryCombo.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true));
        sortCategoryCombo.setToolTipText("Sort the list by category, date, or name");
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
        servicesPanel = new JPanel();
        servicesPanel.setLayout(new BoxLayout(servicesPanel, BoxLayout.Y_AXIS));
        servicesPanel.setBackground(mainBg);
        JScrollPane scrollPane = new JScrollPane(servicesPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(mainBg);
        scrollPane.setFocusable(true);
        servicesPanel.setFocusable(true);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // smoother scrolling
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        mainContent.add(scrollPane, BorderLayout.CENTER);
        // Request focus so keyboard navigation works
        SwingUtilities.invokeLater(() -> scrollPane.requestFocusInWindow());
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
        servicesLink = createNavButton("Services Assigned", new Color(255, 203, 5));
        history = createNavButton("History", Color.WHITE);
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

    public void displayServices(List<ServiceModel> services) {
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
        // messagePanel.setMaximumSize(new Dimension(500, 250));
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

    // Add this custom panel for 3D effect
    private static class RoundedPanel extends JPanel {
        private final int cornerRadius = 16;
        private final Color bgColor;

        public RoundedPanel(Color bgColor) {
            super();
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

    private JPanel createServiceCard(ServiceModel service, int index) {
        Color cardBg = new Color(172, 202, 151);
        Color statusBg = new Color(120, 180, 100);
        Color buttonYellow = new Color(255, 211, 79);
        Color white = Color.WHITE;
        Font titleFont = new Font("Arial", Font.BOLD, 20);
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font valueFont = new Font("Arial", Font.PLAIN, 14);

        JPanel card = new RoundedPanel(cardBg);
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 240));
        card.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;

        JLabel title = new JLabel(service.getServiceName());
        title.setFont(titleFont);
        title.setForeground(new Color(34, 34, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(0, 0, 8, 0);
        card.add(title, gbc);

        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(statusBg);
        statusPanel.setBorder(BorderFactory.createEmptyBorder(14, 0, 14, 0));
        statusPanel.setPreferredSize(new Dimension(200, 50)); // Set fixed width
        JLabel statusLabel = new JLabel("Completed", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusLabel.setForeground(new Color(34, 34, 34));
        statusPanel.add(statusLabel, BorderLayout.CENTER);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3; // Adjust weight to maintain symmetry
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(0, 0, 8, 0);
        card.add(statusPanel, gbc);

        // Service info (left, aligned with title)
        JPanel infoPanel = new JPanel();
        infoPanel.setOpaque(false);
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        JLabel idLabel = new JLabel("<html><b>Service ID:</b> <span style='font-weight:normal;'>"
                + service.getServiceID() + "</span></html>");
        idLabel.setFont(labelFont);
        idLabel.setForeground(new Color(34, 34, 34));
        infoPanel.add(idLabel);
        JLabel catLabel = new JLabel("<html><b>Category:</b> <span style='font-weight:normal;'>"
                + service.getCategoryName() + "</span></html>");
        catLabel.setFont(labelFont);
        catLabel.setForeground(new Color(34, 34, 34));
        infoPanel.add(catLabel);
        JLabel locLabel = new JLabel(
                "<html><b>Location:</b> <span style='font-weight:normal;'>" + service.getLocation() + "</span></html>");
        locLabel.setFont(labelFont);
        locLabel.setForeground(new Color(34, 34, 34));
        infoPanel.add(locLabel);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(0, 0, 12, 24);
        card.add(infoPanel, gbc);

        JPanel rightPanel = new JPanel();
        rightPanel.setOpaque(false);
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        JLabel benTitle = new JLabel("BENEFICIARIES:");
        benTitle.setFont(labelFont);
        benTitle.setForeground(new Color(34, 34, 34));
        benTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        rightPanel.add(benTitle);
        int count = 1;
        for (String b : service.getBeneficiaries()) {
            JLabel ben = new JLabel(count++ + ". " + b);
            ben.setFont(valueFont);
            ben.setForeground(new Color(34, 34, 34));
            ben.setAlignmentX(Component.LEFT_ALIGNMENT);
            rightPanel.add(ben);
        }
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(0, 24, 12, 0);
        card.add(rightPanel, gbc);

        JPanel startEndPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        startEndPanel.setOpaque(false);
        JPanel startPanel = new JPanel();
        startPanel.setBackground(new Color(151, 186, 120));
        startPanel.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        startPanel.setLayout(new BoxLayout(startPanel, BoxLayout.Y_AXIS));
        JLabel startLabel = new JLabel("START");
        startLabel.setFont(labelFont);
        startLabel.setForeground(new Color(34, 34, 34));
        startPanel.add(startLabel);
        JLabel startDate = new JLabel(
                "<html><b>Date:</b> <span style='font-weight:normal;'>" + service.getStartDate() + "</span></html>");
        startDate.setFont(valueFont);
        startDate.setForeground(new Color(34, 34, 34));
        startPanel.add(startDate);
        JLabel startTime = new JLabel(
                "<html><b>Time:</b> <span style='font-weight:normal;'>" + service.getStartTime() + "</span></html>");
        startTime.setFont(valueFont);
        startTime.setForeground(new Color(34, 34, 34));
        startPanel.add(startTime);
        JPanel endPanel = new JPanel();
        endPanel.setBackground(new Color(151, 186, 120));
        endPanel.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        endPanel.setLayout(new BoxLayout(endPanel, BoxLayout.Y_AXIS));
        JLabel endLabel = new JLabel("END");
        endLabel.setFont(labelFont);
        endLabel.setForeground(new Color(34, 34, 34));
        endPanel.add(endLabel);
        JLabel endDate = new JLabel(
                "<html><b>Date:</b> <span style='font-weight:normal;'>" + service.getEndDate() + "</span></html>");
        endDate.setFont(valueFont);
        endDate.setForeground(new Color(34, 34, 34));
        endPanel.add(endDate);
        JLabel endTime = new JLabel(
                "<html><b>Time:</b> <span style='font-weight:normal;'>" + service.getEndTime() + "</span></html>");
        endTime.setFont(valueFont);
        endTime.setForeground(new Color(34, 34, 34));
        endPanel.add(endTime);
        startEndPanel.add(startPanel);
        startEndPanel.add(endPanel);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(0, 0, 0, 24);
        card.add(startEndPanel, gbc);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 18, 0));
        JButton volunteersBtn = new JButton("Volunteers");
        volunteersBtn.setBackground(buttonYellow);
        volunteersBtn.setForeground(new Color(71, 117, 76));
        volunteersBtn.setFont(new Font("Arial", Font.BOLD, 15));
        volunteersBtn.setFocusPainted(false);
        volunteersBtn.setBorder(BorderFactory.createEmptyBorder(16, 60, 16, 60));
        volunteersBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        volunteersBtn.setBorder(BorderFactory.createLineBorder(buttonYellow, 2, true));
        volunteersBtn.setActionCommand(String.valueOf(index));
        if (volunteersButtonListener != null)
            volunteersBtn.addActionListener(volunteersButtonListener);
        volunteerButtons.add(volunteersBtn);
        JButton reportBtn = new JButton("Completion Report");
        reportBtn.setBackground(buttonYellow);
        reportBtn.setForeground(new Color(71, 117, 76));
        reportBtn.setFont(new Font("Arial", Font.BOLD, 15));
        reportBtn.setFocusPainted(false);
        reportBtn.setBorder(BorderFactory.createEmptyBorder(16, 60, 16, 60));
        reportBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        reportBtn.setBorder(BorderFactory.createLineBorder(buttonYellow, 2, true));
        reportBtn.setActionCommand(String.valueOf(service.getServiceId()));
        if (reportButtonListener != null)
            reportBtn.addActionListener(reportButtonListener);
        reportButtons.add(reportBtn);
        buttonPanel.add(volunteersBtn);
        buttonPanel.add(reportBtn);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(0, 24, 0, 0);
        card.add(buttonPanel, gbc);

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
            listener.actionPerformed(e);
        };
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

    public JComboBox<String> getSearchByCombo() {
        return null;
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getSearchButton() {
        return searchButton;
    }

    public void setSearchListener() {
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String searchText = searchField.getText().toLowerCase();
                for (Component comp : servicesPanel.getComponents()) {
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
                                // Check inner panels for labels (e.g., infoPanel, rightPanel)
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
                servicesPanel.revalidate();
                servicesPanel.repaint();
            }
        });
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