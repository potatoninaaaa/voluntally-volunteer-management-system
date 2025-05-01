package coordinator.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CompletionReportView extends JFrame {
    private JTextField serviceIdField;
    private JTextField coordinatorIdField;
    private JTextField serviceNameField;
    private JTextField categoryIdField;
    private JComboBox<String> serviceStatusCombo;
    private JComboBox<String> endDateCombo;
    private JComboBox<String> endTimeCombo;
    private JTextArea feedbackArea;
    private JButton addReportButton;
    private JButton goBackButton;
    private Color primaryGreen = new Color(71, 117, 76);
    private Color primaryYellow = new Color(255, 204, 0);

    public CompletionReportView() {
        setTitle("VolunTally");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Logo Panel
        JPanel logoPanel = createLogoPanel();
        add(logoPanel, BorderLayout.NORTH);

        // Main Form Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Title
        JLabel titleLabel = new JLabel("Completion Report");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Form Fields
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Service ID and Coordinator ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(createFormField("ServiceID", serviceIdField = createTextField()), gbc);

        gbc.gridx = 1;
        formPanel.add(createFormField("CoordinatorID", coordinatorIdField = createTextField()), gbc);

        // Service Name and Category
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(createFormField("Service Name", serviceNameField = createTextField()), gbc);

        gbc.gridx = 1;
        formPanel.add(createFormField("CategoryID", categoryIdField = createTextField()), gbc);

        // Service Status
        gbc.gridx = 0;
        gbc.gridy = 2;
        serviceStatusCombo = new JComboBox<>(new String[] { "Service Status" });
        formPanel.add(createFormField("Service Status", serviceStatusCombo), gbc);

        // End Date and Time
        gbc.gridx = 1;
        JPanel dateTimePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        endDateCombo = new JComboBox<>(new String[] { "2025-03-15" });
        endTimeCombo = new JComboBox<>(new String[] { "15:00:00" });
        dateTimePanel.add(endDateCombo);
        dateTimePanel.add(endTimeCombo);
        formPanel.add(createFormField("End Date/Time", dateTimePanel), gbc);

        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Feedback Area
        JLabel feedbackLabel = new JLabel("Feedback (maximum of 30 words)");
        feedbackLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(feedbackLabel);

        feedbackArea = new JTextArea(4, 40);
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        feedbackArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollPane = new JScrollPane(feedbackArea);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(scrollPane);
        mainPanel.add(Box.createVerticalStrut(20));

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        addReportButton = new JButton("Add Report");
        addReportButton.setBackground(primaryGreen);
        addReportButton.setForeground(Color.WHITE);
        addReportButton.setFocusPainted(false);

        goBackButton = new JButton("Go Back");
        goBackButton.setBackground(new Color(220, 53, 69));
        goBackButton.setForeground(Color.WHITE);
        goBackButton.setFocusPainted(false);

        buttonPanel.add(addReportButton);
        buttonPanel.add(goBackButton);
        mainPanel.add(buttonPanel);

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createLogoPanel() {
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        JLabel logoText = new JLabel("VolunTally");
        logoText.setFont(new Font("Arial", Font.BOLD, 40));
        logoText.setForeground(primaryGreen);
        JLabel tagline = new JLabel("Every hand counts");
        tagline.setFont(new Font("Arial", Font.ITALIC, 20));
        tagline.setForeground(primaryGreen);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.add(logoText);
        textPanel.add(tagline);
        logoPanel.add(textPanel);
        return logoPanel;
    }

    private JPanel createFormField(String label, JComponent field) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(new JLabel(label), BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(200, 30));
        return field;
    }

    public void setServiceData(String serviceId, String coordinatorId, String serviceName,
            String categoryId, String status, String endDate, String endTime) {
        serviceIdField.setText(serviceId);
        coordinatorIdField.setText(coordinatorId);
        serviceNameField.setText(serviceName);
        categoryIdField.setText(categoryId);
        serviceStatusCombo.setSelectedItem(status);
        endDateCombo.setSelectedItem(endDate);
        endTimeCombo.setSelectedItem(endTime);
    }

    public void addSubmitListener(ActionListener listener) {
        addReportButton.addActionListener(listener);
    }

    public void addBackListener(ActionListener listener) {
        goBackButton.addActionListener(listener);
    }

    public String getFeedback() {
        return feedbackArea.getText();
    }
}