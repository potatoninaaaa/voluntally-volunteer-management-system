package coordinator.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.border.LineBorder;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class CoordinatorCompletionReportView extends JFrame {
    public JTextField serviceIDField, coordinatorIDField, serviceNameField, categoryNameField;
    public JComboBox<String> statusComboBox;
    public JTextField endDateField, endTimeField;
    public JTextArea feedbackArea;
    public JButton addReportButton, goBackButton;

    public CoordinatorCompletionReportView() {
        setTitle("Completion Report");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 0, 0);

        // Left: Logo and VolunTally title/tagline top-aligned
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
        leftPanel.setAlignmentY(Component.TOP_ALIGNMENT);

        JLabel logoLabel = new JLabel(
                "<html><span style='color:#225F3C;font-size:48px;font-weight:700;font-family:sans-serif;'>Volun</span>"
                        + "<span style='color:#F7C948;font-size:48px;font-weight:700;font-family:sans-serif;'>Tally</span></html>");
        logoLabel.setFont(new Font("SansSerif", Font.BOLD, 44));
        logoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(logoLabel);
        JLabel tagline = new JLabel("Every hand counts");
        tagline.setFont(new Font("SansSerif", Font.BOLD, 22));
        tagline.setForeground(new Color(34, 97, 60));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(tagline);
        leftPanel.add(Box.createVerticalStrut(18));
        JLabel handLabel = new JLabel();
        try {
            BufferedImage handImg = ImageIO.read(new File("src/images/hand_logo.png"));
            Image scaled = handImg.getScaledInstance(220, 220, Image.SCALE_SMOOTH);
            handLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            handLabel.setText("");
        }
        handLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(handLabel);
        leftPanel.add(Box.createVerticalGlue());

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.weightx = 0.35;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(0, 0, 0, 0);
        add(leftPanel, gbc);

        // Right: Form panel with only GridBagLayout for full responsiveness
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 40));
        GridBagConstraints fg = new GridBagConstraints();
        fg.insets = new Insets(0, 0, 0, 0);
        fg.gridx = 0;
        fg.gridy = 0;
        fg.gridwidth = 3;
        fg.weightx = 1;
        fg.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("Completion Report");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        titleLabel.setForeground(new Color(34, 97, 60));
        titleLabel.setHorizontalAlignment(SwingConstants.LEFT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 24, 0));
        formPanel.add(titleLabel, fg);

        // Fields grid
        JPanel grid = new JPanel(new GridBagLayout());
        grid.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;

        // ServiceID
        addField(grid, g, "ServiceID", 0, 0);
        serviceIDField = createField(false);
        g.gridx = 0;
        g.gridy = 1;
        grid.add(serviceIDField, g);
        // CoordinatorID
        addField(grid, g, "CoordinatorID", 1, 0);
        coordinatorIDField = createField(false);
        g.gridx = 1;
        g.gridy = 1;
        grid.add(coordinatorIDField, g);
        // Service Name
        addField(grid, g, "Service Name", 0, 2);
        serviceNameField = createField(false);
        g.gridx = 0;
        g.gridy = 3;
        grid.add(serviceNameField, g);
        // CategoryID
        addField(grid, g, "CategoryID", 1, 2);
        categoryNameField = createField(false);
        g.gridx = 1;
        g.gridy = 3;
        grid.add(categoryNameField, g);
        // Service Status
        addField(grid, g, "Actual Service Status", 0, 4);
        String[] statuses = { "Pending", "Active", "Completed", "Cancelled" };
        statusComboBox = new JComboBox<>(statuses);
        statusComboBox.setFont(new Font("SansSerif", Font.PLAIN, 16));
        statusComboBox.setBackground(Color.WHITE);
        statusComboBox.setBorder(new LineBorder(new Color(34, 97, 60), 2, true));
        statusComboBox.setForeground(new Color(34, 97, 60));
        g.gridx = 0;
        g.gridy = 5;
        grid.add(statusComboBox, g);
        // End Date
        addField(grid, g, "Actual End Date", 1, 4);
        endDateField = createField(true);
        g.gridx = 1;
        g.gridy = 5;
        grid.add(endDateField, g);
        // End Time
        addField(grid, g, "Actual End Time", 2, 4);
        endTimeField = createField(true);
        g.gridx = 2;
        g.gridy = 5;
        grid.add(endTimeField, g);

        // Add the grid to the form panel
        fg.gridy = 1;
        fg.gridwidth = 3;
        fg.weightx = 1;
        fg.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(grid, fg);

        // Feedback
        feedbackArea = new JTextArea("Feedback (maximum of 30 words)");
        feedbackArea.setForeground(new Color(34, 97, 60));
        feedbackArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        feedbackArea.setBorder(new LineBorder(new Color(34, 97, 60), 2, true));
        feedbackArea.setBackground(Color.WHITE);
        feedbackArea.setMargin(new Insets(22, 22, 22, 22));
        feedbackArea.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (feedbackArea.getText().equals("Feedback (maximum of 30 words)")) {
                    feedbackArea.setText("");
                    feedbackArea.setForeground(new Color(34, 97, 60));
                }
            }

            public void focusLost(FocusEvent e) {
                if (feedbackArea.getText().isEmpty()) {
                    feedbackArea.setText("Feedback (maximum of 30 words)");
                    feedbackArea.setForeground(new Color(34, 97, 60));
                }
            }
        });
        feedbackArea.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void enforceWordLimit() {
                SwingUtilities.invokeLater(() -> {
                    while (true) {
                        String text = feedbackArea.getText().trim();
                        if (text.isEmpty())
                            break;
                        String[] words = text.split("\\s+");
                        if (words.length > 30) {
                            JOptionPane.showMessageDialog(
                                    feedbackArea,
                                    "Feedback is limited to 30 words. Please shorten your input.",
                                    "Word Limit Exceeded",
                                    JOptionPane.WARNING_MESSAGE);
                            // Trim to 30 words
                            StringBuilder sb = new StringBuilder();
                            for (int i = 0; i < 30; i++) {
                                sb.append(words[i]);
                                if (i < 29)
                                    sb.append(" ");
                            }
                            feedbackArea.setText(sb.toString());
                        } else {
                            break;
                        }
                    }
                });
            }

            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                enforceWordLimit();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
            }
        });
        JScrollPane scroll = new JScrollPane(feedbackArea,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setBorder(new LineBorder(new Color(34, 97, 60), 2, true));
        // Responsive feedback box
        fg.gridy = 2;
        fg.gridwidth = 3;
        fg.weightx = 1;
        fg.weighty = 1;
        fg.fill = GridBagConstraints.BOTH;
        formPanel.add(scroll, fg);

        // Buttons (side by side, right-aligned)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(18, 0, 0, 0));

        addReportButton = new JButton("Add Report");
        addReportButton.setBackground(new Color(34, 97, 60));
        addReportButton.setForeground(Color.WHITE);
        addReportButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        addReportButton.setBorder(new LineBorder(new Color(34, 97, 60), 2, true));
        addReportButton.setFocusPainted(false);
        addReportButton.setPreferredSize(new Dimension(120, 36));
        addReportButton.setMaximumSize(new Dimension(120, 36));
        addReportButton.setMinimumSize(new Dimension(120, 36));
        addReportButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addReportButton.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(34, 97, 60), 2, true),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)));

        goBackButton = new JButton("Go Back");
        goBackButton.setBackground(new Color(185, 50, 50));
        goBackButton.setForeground(Color.WHITE);
        goBackButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        goBackButton.setBorder(new LineBorder(new Color(185, 50, 50), 2, true));
        goBackButton.setFocusPainted(false);
        goBackButton.setPreferredSize(new Dimension(120, 36));
        goBackButton.setMaximumSize(new Dimension(120, 36));
        goBackButton.setMinimumSize(new Dimension(120, 36));
        goBackButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        goBackButton.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(185, 50, 50), 2, true),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)));

        buttonPanel.add(Box.createHorizontalGlue());
        buttonPanel.add(addReportButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(12, 0)));
        buttonPanel.add(goBackButton);

        fg.gridy = 3;
        fg.gridwidth = 3;
        fg.weightx = 1;
        fg.weighty = 0;
        fg.fill = GridBagConstraints.NONE;
        fg.anchor = GridBagConstraints.EAST;
        fg.insets = new Insets(40, 0, 0, 0);
        formPanel.add(buttonPanel, fg);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.weightx = 0.65;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(0, 0, 0, 0);
        add(formPanel, gbc);
        setVisible(true);
    }

    private void addField(JPanel panel, GridBagConstraints gbc, String labelText, int x, int y) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        label.setForeground(new Color(34, 97, 60));
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        gbc.gridx = x;
        gbc.gridy = y;
        panel.add(label, gbc);
    }

    private JTextField createField(boolean editable) {
        JTextField field = new JTextField();
        field.setEditable(editable);
        field.setFont(new Font("SansSerif", Font.PLAIN, 16));
        field.setForeground(new Color(34, 97, 60));
        field.setBackground(Color.WHITE);
        field.setBorder(new LineBorder(new Color(34, 97, 60), 2, true));
        field.setMargin(new Insets(10, 16, 10, 16));
        field.setPreferredSize(new Dimension(220, 40));
        return field;
    }
}
