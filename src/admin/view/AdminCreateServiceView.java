package admin.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AdminCreateServiceView extends JFrame {
    // Top nav
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;
    // Form fields
    private JComboBox<String> categoryCombo;
    private JComboBox<String> coordinatorCombo;
    private JComboBox<String> statusCombo;
    private JTextField nameField;
    private JTextField locationField;
    private JFormattedTextField startDateField, endDateField, startTimeField, endTimeField;

    // Beneficiary panel
    private JPanel beneficiariesPanel;
    private List<JComboBox<String>> beneficiaryFields = new ArrayList<>();

    // Buttons
    private JButton addBeneficiaryBtn, removeBeneficiaryBtn;
    private JButton saveBtn, cancelBtn;

    public AdminCreateServiceView() {
        setTitle("VolunTally - Create New Service");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ——— Top Navigation ———
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        // Branding
        JPanel branding = new JPanel();
        branding.setOpaque(false);
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        JLabel titleLabel = new JLabel(
                "<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>"
        );
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        JLabel subtitleLabel = new JLabel("Admin");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(Color.WHITE);
        branding.add(titleLabel);
        branding.add(subtitleLabel);

        // Nav Buttons
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);
        servicesButton = createNavButton("Services", Color.WHITE);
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

        // ——— Main Form ———
        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // Row 1
        gbc.gridy=0; gbc.gridx=0; content.add(new JLabel("Category:"), gbc);
        gbc.gridx=1; categoryCombo = new JComboBox<>(); content.add(categoryCombo, gbc);
        gbc.gridx=2; content.add(new JLabel("Coordinator:"), gbc);
        gbc.gridx=3; coordinatorCombo = new JComboBox<>(); content.add(coordinatorCombo, gbc);
        gbc.gridx=4; content.add(new JLabel("Status:"), gbc);
        gbc.gridx=5; statusCombo = new JComboBox<>(); content.add(statusCombo, gbc);

        // Row 2
        gbc.gridy++; gbc.gridx=0; content.add(new JLabel("Service Name:"), gbc);
        gbc.gridx=1; gbc.gridwidth=3;
        nameField = new JTextField(); content.add(nameField, gbc);
        gbc.gridwidth=1; gbc.gridx=4; content.add(new JLabel("Start Date:"), gbc);
        gbc.gridx=5; startDateField = new JFormattedTextField(); content.add(startDateField, gbc);
        gbc.gridx=6; content.add(new JLabel("Start Time:"), gbc);
        gbc.gridx=7; startTimeField = new JFormattedTextField(); content.add(startTimeField, gbc);

        // Row 3
        gbc.gridy++; gbc.gridx=0; content.add(new JLabel("Location:"), gbc);
        gbc.gridx=1; gbc.gridwidth=3;
        locationField = new JTextField(); content.add(locationField, gbc);
        gbc.gridwidth=1; gbc.gridx=4; content.add(new JLabel("End Date:"), gbc);
        gbc.gridx=5; endDateField = new JFormattedTextField(); content.add(endDateField, gbc);
        gbc.gridx=6; content.add(new JLabel("End Time:"), gbc);
        gbc.gridx=7; endTimeField = new JFormattedTextField(); content.add(endTimeField, gbc);

        // Row 4 — Beneficiaries
        gbc.gridy++; gbc.gridx=0; content.add(new JLabel("Beneficiaries:"), gbc);
        gbc.gridx=1; gbc.gridwidth=5;
        beneficiariesPanel = new JPanel();
        beneficiariesPanel.setLayout(new BoxLayout(beneficiariesPanel, BoxLayout.Y_AXIS));
        JScrollPane scroll = new JScrollPane(beneficiariesPanel);
        scroll.setPreferredSize(new Dimension(400,200));
        content.add(scroll, gbc);

        gbc.gridwidth=1; gbc.gridx=6;
        addBeneficiaryBtn = new JButton("+");
        addBeneficiaryBtn.setPreferredSize(new Dimension(40,30));
        content.add(addBeneficiaryBtn, gbc);

        gbc.gridx=7;
        removeBeneficiaryBtn = new JButton("-");
        removeBeneficiaryBtn.setPreferredSize(new Dimension(40,30));
        content.add(removeBeneficiaryBtn, gbc);

        // Row 5 — Save / Cancel
        gbc.gridy++; gbc.gridx=5; gbc.gridwidth=1;
        saveBtn = new JButton("Create Service");
        saveBtn.setBackground(new Color(63,94,56));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setPreferredSize(new Dimension(150,40));
        content.add(saveBtn, gbc);

        gbc.gridx=7;
        cancelBtn = new JButton("Cancel");
        cancelBtn.setBackground(new Color(200,40,40));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setPreferredSize(new Dimension(150,40));
        content.add(cancelBtn, gbc);

        add(content, BorderLayout.CENTER);
        setVisible(true);
    }

    public void addBeneficiaryField(List<String> masterList) {
        JComboBox<String> cb = new JComboBox<>(masterList.toArray(new String[0]));
        cb.setPreferredSize(new Dimension(300, 100));
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        wrapper.add(cb);
        beneficiaryFields.add(cb);
        beneficiariesPanel.add(wrapper);
        beneficiariesPanel.revalidate();
        beneficiariesPanel.repaint();
    }

    public void removeBeneficiaryField(int index) {
        if (index >= 0 && index < beneficiaryFields.size()) {
            beneficiariesPanel.remove(beneficiaryFields.get(index));
            beneficiaryFields.remove(index);
            beneficiariesPanel.revalidate();
            beneficiariesPanel.repaint();
        }
    }

    private JButton createNavButton(String text, Color fg) {
        JButton b = new JButton(text);
        b.setForeground(fg);
        b.setBackground(new Color(63, 94, 56));
        b.setFont(new Font("SansSerif", Font.BOLD, 16));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        return b;
    }

    // Getters
    public JComboBox<String> getCategoryCombo() { return categoryCombo; }
    public JComboBox<String> getCoordinatorCombo() { return coordinatorCombo; }
    public JComboBox<String> getStatusCombo() { return statusCombo; }
    public JTextField getNameField() { return nameField; }
    public JTextField getLocationField() { return locationField; }
    public JFormattedTextField getStartDateField() { return startDateField; }
    public JFormattedTextField getStartTimeField() { return startTimeField; }
    public JFormattedTextField getEndDateField() { return endDateField; }
    public JFormattedTextField getEndTimeField() { return endTimeField; }
    public JButton getAddBeneficiaryBtn() { return addBeneficiaryBtn; }
    public JButton getRemoveBeneficiaryBtn() { return removeBeneficiaryBtn; }
    public JButton getSaveBtn() { return saveBtn; }
    public JButton getCancelBtn() { return cancelBtn; }
    public List<JComboBox<String>> getBeneficiaryFields() { return beneficiaryFields; }
    public JButton getServicesButton() { return servicesButton; }
    public JButton getVolunteersButton() { return volunteersButton; }
    public JButton getCoordinatorsButton() { return coordinatorsButton; }
    public JButton getCategoryButton() { return categoryButton; }
    public JButton getReportButton() { return reportButton; }
}