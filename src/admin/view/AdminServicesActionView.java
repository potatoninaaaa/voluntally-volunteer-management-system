package admin.view;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;

public class AdminServicesActionView extends JFrame {
    // Left panel components
    private JButton goBackButton;
    private JLabel titleLabel, statusLabel;
    private JLabel serviceIdLabel, coordinatorIdLabel, categoryLabel, locationLabel;
    private JLabel startDateLabel, startTimeLabel, endDateLabel, endTimeLabel;
    private JTextArea beneficiariesArea;
    private JLabel durationLabel, volunteersCountLabel;

    // Right panel buttons
    private JButton viewVolunteersBtn, addBeneficiaryBtn, editServiceBtn, deleteServiceBtn, viewReportBtn;
    // Nav bar buttons
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;

    public AdminServicesActionView() {
        setTitle("VolunTally - Service Details");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ── Top: Go Back + Nav Bar ──
        initTopPanel();

        // ── Left detail panel ──
        JPanel detailPanel = createDetailPanel();

        // ── Right action panel ──
        JPanel buttonPanel = createActionPanel();

        // ── Assemble main ──
        JPanel main = new JPanel(new BorderLayout());
        main.add(detailPanel, BorderLayout.CENTER);
        main.add(buttonPanel, BorderLayout.EAST);

        add(main, BorderLayout.CENTER);
        setVisible(true);
    }

    private JPanel createDetailPanel() {
        JPanel detailPanel = new JPanel(new GridBagLayout());
        detailPanel.setBackground(new Color(230, 240, 230));
        detailPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(63,94,56), 2),
                new EmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(8,8,8,8);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;

        // Title
        titleLabel = new JLabel("Service Title");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(31, 56, 33));
        detailPanel.add(titleLabel, gbc);

        // Status (larger)
        gbc.gridy++;
        statusLabel = new JLabel("Status: ");
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        statusLabel.setForeground(new Color(80, 80, 80));
        detailPanel.add(statusLabel, gbc);

        // Labels and Values
        gbc.gridwidth = 1;
        Font labelFont = new Font("SansSerif", Font.BOLD, 16);
        Font valueFont = new Font("SansSerif", Font.PLAIN, 16);

        String[] labels = {"Service ID:", "Coordinator ID:", "Category:", "Location:",
                "Start Date:", "Start Time:", "End Date:", "End Time:",
                "Service Duration:", "Volunteers:"};
        JLabel[] valueLabels = new JLabel[labels.length];
        for (int i = 0; i < labels.length; i++) {
            gbc.gridy = 2 + i; gbc.gridx = 0;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(labelFont);
            lbl.setForeground(new Color(56, 77, 54));
            detailPanel.add(lbl, gbc);

            gbc.gridx = 1;
            valueLabels[i] = new JLabel();
            valueLabels[i].setFont(valueFont);
            valueLabels[i].setForeground(new Color(31, 56, 33));
            detailPanel.add(valueLabels[i], gbc);
        }
        serviceIdLabel       = valueLabels[0];
        coordinatorIdLabel   = valueLabels[1];
        categoryLabel        = valueLabels[2];
        locationLabel        = valueLabels[3];
        startDateLabel       = valueLabels[4];
        startTimeLabel       = valueLabels[5];
        endDateLabel         = valueLabels[6];
        endTimeLabel         = valueLabels[7];
        durationLabel        = valueLabels[8];
        volunteersCountLabel = valueLabels[9];

        // Beneficiaries Section: right side, title above
        gbc.gridx = 2; gbc.gridy = 2; gbc.gridwidth = 1; gbc.gridheight = 1;
        JLabel benTitle = new JLabel("Beneficiaries:");
        benTitle.setFont(labelFont);
        benTitle.setForeground(new Color(56, 77, 54));
        detailPanel.add(benTitle, gbc);

        gbc.gridy = 3; gbc.gridheight = labels.length - 1;
        beneficiariesArea = new JTextArea(labels.length, 20);
        beneficiariesArea.setEditable(false);
        beneficiariesArea.setLineWrap(true);
        beneficiariesArea.setWrapStyleWord(true);
        beneficiariesArea.setFont(valueFont);
        beneficiariesArea.setForeground(new Color(31, 56, 33));
        beneficiariesArea.setBackground(new Color(245, 250, 245));
        beneficiariesArea.setBorder(new LineBorder(new Color(200, 220, 200), 1));
        JScrollPane scroll = new JScrollPane(beneficiariesArea);
        scroll.setBorder(null);
        gbc.fill = GridBagConstraints.BOTH;
        detailPanel.add(scroll, gbc);

        return detailPanel;
    }

    private void initTopPanel() {
        goBackButton = new JButton("←  Go Back");
        goBackButton.setBackground(new Color(63, 94, 56));
        goBackButton.setForeground(Color.WHITE);
        goBackButton.setFont(goBackButton.getFont().deriveFont(Font.BOLD, 14f));
        goBackButton.setFocusPainted(false);
        goBackButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(1100, 70));

        JPanel leftTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        leftTop.setOpaque(false);
        leftTop.add(goBackButton);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);
        servicesButton      = createNavButton("Services",      new Color(255, 203, 5));
        volunteersButton    = createNavButton("Volunteers",    Color.WHITE);
        coordinatorsButton  = createNavButton("Coordinators",  Color.WHITE);
        categoryButton      = createNavButton("Category",      Color.WHITE);
        reportButton        = createNavButton("Completion Report", Color.WHITE);
        navPanel.add(servicesButton);
        navPanel.add(volunteersButton);
        navPanel.add(coordinatorsButton);
        navPanel.add(categoryButton);
        navPanel.add(reportButton);

        topPanel.add(leftTop, BorderLayout.WEST);
        topPanel.add(navPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);
    }

    private JPanel createActionPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(new EmptyBorder(50, 20, 20, 20));

        JLabel actionsTitle = new JLabel("Admin Actions:");
        actionsTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        actionsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Action buttons
        viewVolunteersBtn    = createActionButton("View Volunteers", new Color(63,94,56));
        addBeneficiaryBtn    = createActionButton("Create Beneficiary", new Color(2, 62, 138));
        editServiceBtn       = createActionButton("Edit Service Details", new Color(255,203,5));
        deleteServiceBtn     = createActionButton("Delete Service", new Color(192, 0, 0));
        viewReportBtn        = createActionButton("View Completion Report", new Color(63,94,56));

        buttonPanel.add(actionsTitle);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,20)));
        buttonPanel.add(viewVolunteersBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,15)));
        buttonPanel.add(addBeneficiaryBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,15)));
        buttonPanel.add(editServiceBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,15)));
        buttonPanel.add(deleteServiceBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,15)));
        buttonPanel.add(viewReportBtn);
        return buttonPanel;
    }

    private JButton createNavButton(String text, Color fg) {
        JButton btn = new JButton(text);
        btn.setForeground(fg);
        btn.setBackground(new Color(63, 94, 56));
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        return btn;
    }

    private JButton createActionButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(250, 40));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(b.getFont().deriveFont(Font.BOLD, 14f));
        return b;
    }

    // ── Getters for controller ──
    public JButton getGoBackButton()             { return goBackButton; }
    public JButton getViewVolunteersBtn()        { return viewVolunteersBtn; }
    public JButton getAddBeneficiaryBtn()        { return addBeneficiaryBtn; }
    public JButton getEditServiceBtn()           { return editServiceBtn; }
    public JButton getDeleteServiceBtn()         { return deleteServiceBtn; }
    public JButton getViewReportBtn()            { return viewReportBtn; }

    public JButton getServicesButton()     { return servicesButton; }
    public JButton getVolunteersButton()   { return volunteersButton; }
    public JButton getCoordinatorsButton() { return coordinatorsButton; }
    public JButton getCategoryButton()     { return categoryButton; }
    public JButton getReportButton()       { return reportButton; }

    public void setServiceDetails(
            int serviceId,
            String name,
            String status,
            int coordinatorId,
            String category,
            String location,
            String startDate, String startTime,
            String endDate,   String endTime,
            List<String> beneficiaries,
            String duration,
            int volunteerCount
    ) {
        titleLabel.setText(name);
        statusLabel.setText("Status: " + status);
        serviceIdLabel.setText(String.valueOf(serviceId));
        coordinatorIdLabel.setText(String.valueOf(coordinatorId));
        categoryLabel.setText(category);
        locationLabel.setText(location);
        startDateLabel.setText(startDate);
        startTimeLabel.setText(startTime);
        endDateLabel.setText(endDate);
        endTimeLabel.setText(endTime);

        StringBuilder sb = new StringBuilder();
        for (String ben : beneficiaries) {
            sb.append("• ").append(ben).append("\n");
        }
        beneficiariesArea.setText(sb.toString());

        durationLabel.setText(duration);
        volunteersCountLabel.setText(volunteerCount + " persons");
    }
}