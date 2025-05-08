package admin.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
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
    private JButton viewVolunteersBtn, editServiceBtn, deleteServiceBtn, viewReportBtn;
    // Nav bar buttons
    private JButton servicesButton, volunteersButton, coordinatorsButton, categoryButton, reportButton;

    public AdminServicesActionView() {
        setTitle("VolunTally - Service Details");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ── Top: Go Back + Nav Bar ──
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

        // ── Left detail panel ──
        JPanel detailPanel = new JPanel(new GridBagLayout());
        detailPanel.setBackground(new Color(160, 210, 150));
        detailPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5,5,5,5);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;

        titleLabel = new JLabel("Service Title");
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 24f));
        detailPanel.add(titleLabel, gbc);

        gbc.gridy++;
        statusLabel = new JLabel("Status: ");
        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.ITALIC, 14f));
        detailPanel.add(statusLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("Service ID:"), gbc);
        gbc.gridx = 1;
        serviceIdLabel = new JLabel();
        detailPanel.add(serviceIdLabel, gbc);

        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("Coordinator ID:"), gbc);
        gbc.gridx = 1;
        coordinatorIdLabel = new JLabel();
        detailPanel.add(coordinatorIdLabel, gbc);

        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        categoryLabel = new JLabel();
        detailPanel.add(categoryLabel, gbc);

        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("Location:"), gbc);
        gbc.gridx = 1;
        locationLabel = new JLabel();
        detailPanel.add(locationLabel, gbc);

        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("START Date:"), gbc);
        gbc.gridx = 1;
        startDateLabel = new JLabel();
        detailPanel.add(startDateLabel, gbc);

        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("START Time:"), gbc);
        gbc.gridx = 1;
        startTimeLabel = new JLabel();
        detailPanel.add(startTimeLabel, gbc);

        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("END   Date:"), gbc);
        gbc.gridx = 1;
        endDateLabel = new JLabel();
        detailPanel.add(endDateLabel, gbc);

        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("END   Time:"), gbc);
        gbc.gridx = 1;
        endTimeLabel = new JLabel();
        detailPanel.add(endTimeLabel, gbc);

        gbc.gridy++; gbc.gridx = 0; gbc.gridwidth = 2;
        detailPanel.add(new JLabel("Beneficiaries:"), gbc);

        gbc.gridy++;
        beneficiariesArea = new JTextArea(4, 20);
        beneficiariesArea.setEditable(false);
        beneficiariesArea.setLineWrap(true);
        beneficiariesArea.setWrapStyleWord(true);
        beneficiariesArea.setBackground(detailPanel.getBackground());
        detailPanel.add(new JScrollPane(beneficiariesArea), gbc);

        gbc.gridy++; gbc.gridwidth = 1; gbc.gridx = 0;
        detailPanel.add(new JLabel("Service Duration:"), gbc);
        gbc.gridx = 1;
        durationLabel = new JLabel();
        detailPanel.add(durationLabel, gbc);

        gbc.gridy++; gbc.gridx = 0;
        detailPanel.add(new JLabel("Volunteers:"), gbc);
        gbc.gridx = 1;
        volunteersCountLabel = new JLabel();
        detailPanel.add(volunteersCountLabel, gbc);

        // ── Right action panel ──
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(new EmptyBorder(50, 20, 20, 20));

        JLabel actionsTitle = new JLabel("Admin Actions:");
        actionsTitle.setFont(actionsTitle.getFont().deriveFont(Font.BOLD, 18f));
        actionsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        viewVolunteersBtn = createActionButton("View Volunteers", new Color(63,94,56));
        editServiceBtn    = createActionButton("Edit Service Details", new Color(255,203,5));
        deleteServiceBtn  = createActionButton("Delete Service", new Color(192, 0, 0));
        viewReportBtn     = createActionButton("View Completion Report", new Color(63,94,56));

        buttonPanel.add(actionsTitle);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,20)));
        buttonPanel.add(viewVolunteersBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,15)));
        buttonPanel.add(editServiceBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,15)));
        buttonPanel.add(deleteServiceBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(0,15)));
        buttonPanel.add(viewReportBtn);

        // ── Assemble main ──
        JPanel main = new JPanel(new BorderLayout());
        main.add(detailPanel, BorderLayout.CENTER);
        main.add(buttonPanel, BorderLayout.EAST);

        add(main, BorderLayout.CENTER);
        setVisible(true);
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
        statusLabel.setText(status);
        serviceIdLabel.setText(String.valueOf(serviceId));
        coordinatorIdLabel.setText(String.valueOf(coordinatorId));
        categoryLabel.setText(category);
        locationLabel.setText(location);
        startDateLabel.setText(startDate);
        startTimeLabel.setText(startTime);
        endDateLabel.setText(endDate);
        endTimeLabel.setText(endTime);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < beneficiaries.size(); i++) {
            sb.append(i + 1).append(". ").append(beneficiaries.get(i)).append("\n");
        }
        beneficiariesArea.setText(sb.toString());

        durationLabel.setText(duration);
        volunteersCountLabel.setText(volunteerCount + " persons");
    }
}