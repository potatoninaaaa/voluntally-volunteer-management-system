package admin.view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.border.Border;

public class AdminCreateServiceView extends JDialog {
    private JTextField nameField, locationField;
    private JComboBox<String> coordinatorCombo, statusCombo, categoryCombo;
    private JFormattedTextField startDateField, endDateField, startTimeField, endTimeField;
    private List<JTextField> beneficiaryFields = new ArrayList<>();
    private JPanel beneficiariesPanel;
    private JButton addBeneficiaryBtn, removeBeneficiaryBtn;
    private JButton submitBtn, cancelBtn;

    public AdminCreateServiceView(JFrame parent) {
        super(parent, "Create New Service Listing", true);
        setSize(900, 540);
        setLocationRelativeTo(parent);
        setUndecorated(false);
        setBackground(new Color(245, 247, 242));

        // Main background panel
        JPanel bgPanel = new JPanel(new GridBagLayout());
        bgPanel.setBackground(new Color(245, 247, 242));
        GridBagConstraints bgGbc = new GridBagConstraints();
        bgGbc.gridx = 0;
        bgGbc.gridy = 0;
        bgGbc.anchor = GridBagConstraints.CENTER;
        bgGbc.insets = new Insets(0, 0, 0, 0);

        // Card panel (centered white rounded + drop shadow)
        JPanel cardPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(0, 0, 0, 30));
                g2.fillRoundRect(8, 8, getWidth() - 16, getHeight() - 16, 32, 32);
                g2.dispose();
            }
        };
        cardPanel.setOpaque(false);
        JPanel cardContent = new JPanel(new BorderLayout());
        cardContent.setBackground(Color.WHITE);
        cardContent.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 235, 200), 2, true),
                BorderFactory.createEmptyBorder(32, 32, 32, 32)));
        cardContent.setPreferredSize(new Dimension(760, 420));

        // Left: Logo
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(Color.WHITE);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setPreferredSize(new Dimension(180, 360));
        JLabel logo = new JLabel();
        java.net.URL logoUrl = getClass().getResource("/images/hand_logo.png");
        if (logoUrl != null) {
            logo.setIcon(new ImageIcon(logoUrl));
        } else {
            logo.setText("Logo");
            logo.setFont(new Font("SansSerif", Font.BOLD, 24));
            logo.setForeground(new Color(63, 94, 56));
        }
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoPanel.add(Box.createVerticalGlue());
        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalGlue());

        // Right: Form (vertical stack, compact)
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(0, 32, 0, 0));

        // Branding
        JLabel title = new JLabel(
                "<html><span style='color:#3F5E38;font-weight:bold;'>Volun</span><span style='color:#FFCB05;font-weight:bold;'>Tally</span></html>");
        title.setFont(new Font("SansSerif", Font.BOLD, 36));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel subtitle = new JLabel("Every hand counts");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitle.setForeground(new Color(63, 94, 56));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(title);
        formPanel.add(subtitle);
        formPanel.add(Box.createVerticalStrut(18));

        JLabel formTitle = new JLabel("Create New Service Listing:");
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(formTitle);
        formPanel.add(Box.createVerticalStrut(16));

        // Modern input style
        Font inputFont = new Font("SansSerif", Font.PLAIN, 15);
        Border inputBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(6, 12, 6, 12));
        Dimension inputSize = new Dimension(180, 32);

        // Form fields in a two-column grid
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // Row 1: Service Name, Coordinator, Status
        gbc.gridy = 0;
        gbc.gridx = 0;
        fieldsPanel.add(new JLabel("Service Name"), gbc);
        gbc.gridx = 1;
        fieldsPanel.add(new JLabel("Coordinator"), gbc);
        gbc.gridx = 2;
        fieldsPanel.add(new JLabel("Status"), gbc);
        gbc.gridy++;
        gbc.gridx = 0;
        nameField = new JTextField();
        nameField.setPreferredSize(inputSize);
        nameField.setFont(inputFont);
        nameField.setBorder(inputBorder);
        fieldsPanel.add(nameField, gbc);
        gbc.gridx = 1;
        coordinatorCombo = new JComboBox<>(new String[] { "Coordinator 1" });
        coordinatorCombo.setPreferredSize(inputSize);
        coordinatorCombo.setFont(inputFont);
        coordinatorCombo.setBorder(inputBorder);
        fieldsPanel.add(coordinatorCombo, gbc);
        gbc.gridx = 2;
        statusCombo = new JComboBox<>(new String[] { "Pending", "Active", "Inactive" });
        statusCombo.setPreferredSize(inputSize);
        statusCombo.setFont(inputFont);
        statusCombo.setBorder(inputBorder);
        fieldsPanel.add(statusCombo, gbc);

        // Row 2: Category, Start Date, Start Time
        gbc.gridy++;
        gbc.gridx = 0;
        fieldsPanel.add(new JLabel("Category"), gbc);
        gbc.gridx = 1;
        fieldsPanel.add(new JLabel("Start Date"), gbc);
        gbc.gridx = 2;
        fieldsPanel.add(new JLabel("Start Time"), gbc);
        gbc.gridy++;
        gbc.gridx = 0;
        categoryCombo = new JComboBox<>(new String[] { "Education" });
        categoryCombo.setPreferredSize(inputSize);
        categoryCombo.setFont(inputFont);
        categoryCombo.setBorder(inputBorder);
        fieldsPanel.add(categoryCombo, gbc);
        gbc.gridx = 1;
        startDateField = new JFormattedTextField();
        startDateField.setPreferredSize(inputSize);
        startDateField.setFont(inputFont);
        startDateField.setBorder(inputBorder);
        fieldsPanel.add(startDateField, gbc);
        gbc.gridx = 2;
        startTimeField = new JFormattedTextField();
        startTimeField.setPreferredSize(inputSize);
        startTimeField.setFont(inputFont);
        startTimeField.setBorder(inputBorder);
        fieldsPanel.add(startTimeField, gbc);

        // Row 3: Location, End Date, End Time
        gbc.gridy++;
        gbc.gridx = 0;
        fieldsPanel.add(new JLabel("Location"), gbc);
        gbc.gridx = 1;
        fieldsPanel.add(new JLabel("End Date"), gbc);
        gbc.gridx = 2;
        fieldsPanel.add(new JLabel("End Time"), gbc);
        gbc.gridy++;
        gbc.gridx = 0;
        locationField = new JTextField();
        locationField.setPreferredSize(inputSize);
        locationField.setFont(inputFont);
        locationField.setBorder(inputBorder);
        fieldsPanel.add(locationField, gbc);
        gbc.gridx = 1;
        endDateField = new JFormattedTextField();
        endDateField.setPreferredSize(inputSize);
        endDateField.setFont(inputFont);
        endDateField.setBorder(inputBorder);
        fieldsPanel.add(endDateField, gbc);
        gbc.gridx = 2;
        endTimeField = new JFormattedTextField();
        endTimeField.setPreferredSize(inputSize);
        endTimeField.setFont(inputFont);
        endTimeField.setBorder(inputBorder);
        fieldsPanel.add(endTimeField, gbc);

        // Row 4: Beneficiaries (grouped with add/remove)
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 3;
        JPanel benRow = new JPanel();
        benRow.setLayout(new BoxLayout(benRow, BoxLayout.X_AXIS));
        benRow.setOpaque(false);
        JLabel beneficiariesLabel = new JLabel("Beneficiaries:");
        beneficiariesLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        benRow.add(beneficiariesLabel);
        benRow.add(Box.createHorizontalStrut(12));
        beneficiariesPanel = new JPanel();
        beneficiariesPanel.setLayout(new BoxLayout(beneficiariesPanel, BoxLayout.X_AXIS));
        beneficiariesPanel.setOpaque(false);
        addBeneficiaryField();
        addBeneficiaryField();
        benRow.add(beneficiariesPanel);
        benRow.add(Box.createHorizontalStrut(8));
        addBeneficiaryBtn = new JButton("+");
        removeBeneficiaryBtn = new JButton("-");
        addBeneficiaryBtn.setPreferredSize(new Dimension(32, 32));
        removeBeneficiaryBtn.setPreferredSize(new Dimension(32, 32));
        benRow.add(addBeneficiaryBtn);
        benRow.add(Box.createHorizontalStrut(4));
        benRow.add(removeBeneficiaryBtn);
        fieldsPanel.add(benRow, gbc);
        gbc.gridwidth = 1;

        formPanel.add(fieldsPanel);
        formPanel.add(Box.createVerticalStrut(18));

        // Buttons (centered)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        submitBtn = new JButton("Add Service");
        submitBtn.setBackground(new Color(63, 94, 56));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        submitBtn.setFocusPainted(false);
        submitBtn.setPreferredSize(new Dimension(180, 40));
        cancelBtn = new JButton("Go Back");
        cancelBtn.setBackground(new Color(200, 40, 40));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        cancelBtn.setFocusPainted(false);
        cancelBtn.setPreferredSize(new Dimension(180, 40));
        buttonPanel.add(submitBtn);
        buttonPanel.add(Box.createHorizontalStrut(16));
        buttonPanel.add(cancelBtn);
        formPanel.add(buttonPanel);

        // Add listeners for beneficiaries
        addBeneficiaryBtn.addActionListener(e -> {
            if (beneficiaryFields.size() < 5) {
                addBeneficiaryField();
            }
        });
        removeBeneficiaryBtn.addActionListener(e -> {
            if (beneficiaryFields.size() > 1) {
                JTextField last = beneficiaryFields.remove(beneficiaryFields.size() - 1);
                beneficiariesPanel.remove(last);
                beneficiariesPanel.revalidate();
                beneficiariesPanel.repaint();
            }
        });

        // Add logo and form to card
        cardContent.add(logoPanel, BorderLayout.WEST);
        cardContent.add(formPanel, BorderLayout.CENTER);
        cardPanel.add(cardContent, BorderLayout.CENTER);
        bgPanel.add(cardPanel, bgGbc);
        setContentPane(bgPanel);
    }

    private void addBeneficiaryField() {
        JTextField benField = new JTextField();
        benField.setMaximumSize(new Dimension(180, 32));
        benField.setPreferredSize(new Dimension(180, 32));
        benField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        benField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));
        beneficiaryFields.add(benField);
        beneficiariesPanel.add(benField);
        beneficiariesPanel.revalidate();
        beneficiariesPanel.repaint();
    }

    // Getters for controller (add as needed)
    public JButton getSubmitBtn() {
        return submitBtn;
    }

    public JButton getCancelBtn() {
        return cancelBtn;
    }

    public JComboBox<String> getCategoryComboBox() {
        return categoryCombo;
    }

    public List<String> getBeneficiaries() {
        List<String> names = new ArrayList<>();
        for (JTextField field : beneficiaryFields) {
            String val = field.getText().trim();
            if (!val.isEmpty())
                names.add(val);
        }
        return names;
    }

    public String getServiceName() {
        return nameField.getText().trim();
    }

    public java.util.Date getStartDate() {
        return (java.util.Date) startDateField.getValue();
    }

    public java.util.Date getEndDate() {
        return (java.util.Date) endDateField.getValue();
    }
    // ... add more as needed
}