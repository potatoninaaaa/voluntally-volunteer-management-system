package admin.view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AdminCreateServiceView extends JFrame {
    private final JTextField nameField, locationField, startDateField, startTimeField, endDateField, endTimeField;
    private final JComboBox<String> categoryCombo, coordinatorCombo, statusCombo;
    private final JButton addBeneficiaryBtn, removeBeneficiaryBtn, saveBtn, cancelBtn;
    private final JPanel beneficiaryPanel;
    private final List<JComboBox<String>> beneficiaryFields = new ArrayList<>();

    // Navigation buttons
    private final JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;

    public AdminCreateServiceView() {
        setTitle("VolunTally - Create New Service");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Panel with branding and navigation
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(63, 94, 56));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JLabel titleLabel = new JLabel("<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitleLabel = new JLabel("Admin");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));

        branding.add(titleLabel);
        branding.add(subtitleLabel);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);

        servicesButton = createNavButton("Services", new Color(255, 203, 5));
        volunteersButton = createNavButton("Volunteers", Color.WHITE);
        coordinatorsButton = createNavButton("Coordinators", Color.WHITE);
        categoryButton = createNavButton("Category", Color.WHITE);
        reportButton = createNavButton("Completion Report", Color.WHITE);

        navPanel.add(servicesButton);
        navPanel.add(volunteersButton);
        navPanel.add(coordinatorsButton);
        navPanel.add(categoryButton);
        navPanel.add(reportButton);

        topPanel.add(branding, BorderLayout.WEST);
        topPanel.add(navPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Scrollable Form Center
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        nameField = createLabeledTextField("Service Name:", formPanel);
        locationField = createLabeledTextField("Location:", formPanel);
        startDateField = createLabeledTextField("Start Date (YYYY-MM-DD):", formPanel);
        startTimeField = createLabeledTextField("Start Time (HH:MM):", formPanel);
        endDateField = createLabeledTextField("End Date (YYYY-MM-DD):", formPanel);
        endTimeField = createLabeledTextField("End Time (HH:MM):", formPanel);

        categoryCombo = createLabeledComboBox("Category:", formPanel);
        coordinatorCombo = createLabeledComboBox("Coordinator:", formPanel);
        statusCombo = createLabeledComboBox("Status:", formPanel);

        // Beneficiary Section
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(new JLabel("Beneficiaries:"));
        beneficiaryPanel = new JPanel();
        beneficiaryPanel.setLayout(new BoxLayout(beneficiaryPanel, BoxLayout.Y_AXIS));
        formPanel.add(beneficiaryPanel);

        addBeneficiaryBtn = new JButton("+ Add Beneficiary");
        removeBeneficiaryBtn = new JButton("− Remove Beneficiary");
        JPanel benBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        benBtnPanel.add(addBeneficiaryBtn);
        benBtnPanel.add(removeBeneficiaryBtn);
        formPanel.add(benBtnPanel);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        saveBtn = new JButton("Save");
        cancelBtn = new JButton("Cancel");
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(buttonPanel);

        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private JTextField createLabeledTextField(String label, JPanel parent) {
        JLabel jLabel = new JLabel(label);
        JTextField textField = new JTextField(30);
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(jLabel);
        panel.add(textField);
        parent.add(panel);
        return textField;
    }

    private JComboBox<String> createLabeledComboBox(String label, JPanel parent) {
        JLabel jLabel = new JLabel(label);
        JComboBox<String> comboBox = new JComboBox<>();
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(jLabel);
        panel.add(comboBox);
        parent.add(panel);
        return comboBox;
    }

    private JButton createNavButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setForeground(color);
        button.setBackground(new Color(63, 94, 56));
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        return button;
    }

    public JTextField getNameField() { return nameField; }
    public JTextField getLocationField() { return locationField; }
    public JTextField getStartDateField() { return startDateField; }
    public JTextField getStartTimeField() { return startTimeField; }
    public JTextField getEndDateField() { return endDateField; }
    public JTextField getEndTimeField() { return endTimeField; }
    public JComboBox<String> getCategoryCombo() { return categoryCombo; }
    public JComboBox<String> getCoordinatorCombo() { return coordinatorCombo; }
    public JComboBox<String> getStatusCombo() { return statusCombo; }
    public JButton getAddBeneficiaryBtn() { return addBeneficiaryBtn; }
    public JButton getRemoveBeneficiaryBtn() { return removeBeneficiaryBtn; }
    public JButton getSaveBtn() { return saveBtn; }
    public JButton getCancelBtn() { return cancelBtn; }
    public JButton getServicesButton() { return servicesButton; }
    public JButton getVolunteersButton() { return volunteersButton; }
    public JButton getCoordinatorsButton() { return coordinatorsButton; }
    public JButton getCategoryButton() { return categoryButton; }
    public JButton getReportButton() { return reportButton; }

    public List<JComboBox<String>> getBeneficiaryFields() { return beneficiaryFields; }

    public void addBeneficiaryField(List<String> allBeneficiaries) {
        JComboBox<String> comboBox = new JComboBox<>();
        allBeneficiaries.forEach(comboBox::addItem);
        beneficiaryFields.add(comboBox);
        beneficiaryPanel.add(comboBox);
        beneficiaryPanel.revalidate();
        beneficiaryPanel.repaint();
    }

    public void removeBeneficiaryField(int index) {
        if (index >= 0 && index < beneficiaryFields.size()) {
            JComboBox<String> toRemove = beneficiaryFields.remove(index);
            beneficiaryPanel.remove(toRemove);
            beneficiaryPanel.revalidate();
            beneficiaryPanel.repaint();
        }
    }
}