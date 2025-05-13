package volunteer.view;

import volunteer.model.Beneficiary;
import volunteer.model.Services;

import javax.swing.*;
import java.awt.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class VolunteerServicesView extends JDialog {
    public JButton btnServices, btnManage, btnLogout, volunteerButton, backButton;
    public JCheckBox agreeBox;
    public JLabel volunteerCountLabel;
    private Services currentService;

    public VolunteerServicesView(JFrame parent, Services service, List<Beneficiary> beneficiaries) {
        super(parent, "Service Details", true);
        this.currentService = service;
        setSize(700, 550);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(87, 120, 82));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(87, 120, 82));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

        JLabel voluntallyTitle = new JLabel(
                "<html><span style='color:white;'>Volun</span><span style='color:#FFD700;'>Tally</span></html>");
        voluntallyTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        voluntallyTitle.setForeground(new Color(255, 215, 0));

        JLabel slogan = new JLabel("Every hand counts");
        slogan.setFont(new Font("SansSerif", Font.PLAIN, 12));
        slogan.setForeground(Color.WHITE);

        branding.add(voluntallyTitle);
        branding.add(slogan);
        header.add(branding, BorderLayout.WEST);

        // Navigation buttons (right side)
        JPanel navButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        navButtons.setBackground(new Color(87, 120, 82));

        btnServices = new JButton("Services");
        btnManage = new JButton("Manage");
        btnLogout = new JButton("Logout");

        // Shared button style
        for (JButton btn : new JButton[] { btnServices, btnManage, btnLogout }) {
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFont(new Font("SansSerif", Font.BOLD, 14));
            btn.setForeground(Color.WHITE);
        }

        btnServices.setForeground(new Color(255, 215, 0));

        navButtons.add(btnServices);
        navButtons.add(btnManage);
        navButtons.add(btnLogout);

        header.add(navButtons, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Color.WHITE);

        JPanel details = new JPanel(new GridBagLayout());
        details.setBackground(new Color(200, 230, 200));
        details.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel title = new JLabel("<html><b>" + service.getServiceName().toUpperCase() + "</b></html>");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel id = new JLabel("<html><b>Service ID:</b> " + "<span style='font-weight:normal;'>"
                + service.getServiceID() + "</span></html>");
        JLabel category = new JLabel("<html><b>Category:</b> " + "<span style='font-weight:normal;'>"
                + service.getCategoryName() + "</span></html>");
        JLabel location = new JLabel("<html><b>Location:</b> " + "<span style='font-weight:normal;'>"
                + service.getLocation() + "</span></html>");

        JLabel start = new JLabel(
                "<html><b>Start</b><br><b>Date:</b> " + "<span style='font-weight:normal;'>" + service.getStartDate() +
                        "</span><br><b>Time:</b> " + "<span style='font-weight:normal;'>" + service.getStartTime()
                        + "</span></html>");

        JLabel end = new JLabel(
                "<html><b>End</b><br><b>Date:</b> " + "<span style='font-weight:normal;'>" + service.getEndDate() +
                        "</span><br><b>Time:</b> " + "<span style='font-weight:normal;'>" + service.getEndTime()
                        + "</span></html>");

        JPanel datePanel = new JPanel(new GridLayout(1, 2, 20, 0));
        datePanel.setBackground(new Color(200, 230, 200));
        datePanel.add(start);
        datePanel.add(end);

        StringBuilder beneficiaryList = new StringBuilder("<html><b>Beneficiaries:</b><br>");
        for (int i = 0; i < beneficiaries.size(); i++) {
            beneficiaryList.append((i + 1)).append(". ")
                    .append("<span style='font-weight:normal;'>").append(beneficiaries.get(i).getBeneficiaryName())
                    .append("</span><br>");
        }
        beneficiaryList.append("</html>");
        JLabel beneficiariesLabel = new JLabel(beneficiaryList.toString());

        String duration = calculateFormattedDuration(service.getStartDate(), service.getEndDate(),
                service.getStartTime(), service.getEndTime());
        JLabel durationLabel = new JLabel(
                "<html><b>Service Duration:</b> <span style='font-weight:normal;'>" + duration + "</span></html>");

        volunteerCountLabel = new JLabel();

        agreeBox = new JCheckBox("I agree to the terms and conditions of this volunteer service.");
        agreeBox.setBackground(new Color(200, 230, 200));

        backButton = new JButton("Go Back");
        backButton.setBackground(new Color(204, 0, 0));
        backButton.setForeground(Color.WHITE);

        volunteerButton = new JButton("I Volunteer!");
        volunteerButton.setBackground(new Color(255, 204, 0));
        volunteerButton.setForeground(Color.BLACK);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(new Color(200, 230, 200));
        buttonPanel.add(backButton);
        buttonPanel.add(volunteerButton);

        int y = 0;
        gbc.insets = new Insets(4, 0, 4, 0);
        details.add(title, setGbcY(gbc, y++));
        details.add(id, setGbcY(gbc, y++));
        details.add(category, setGbcY(gbc, y++));
        details.add(location, setGbcY(gbc, y++));
        details.add(datePanel, setGbcY(gbc, y++));
        details.add(beneficiariesLabel, setGbcY(gbc, y++));
        details.add(durationLabel, setGbcY(gbc, y++));
        details.add(volunteerCountLabel, setGbcY(gbc, y++));
        details.add(agreeBox, setGbcY(gbc, y++));
        details.add(buttonPanel, setGbcY(gbc, y++));

        JScrollPane scrollPane = new JScrollPane(details);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        body.add(scrollPane, BorderLayout.CENTER);
        add(body, BorderLayout.CENTER);
    }

    private GridBagConstraints setGbcY(GridBagConstraints gbc, int y) {
        gbc.gridy = y;
        return gbc;
    }

    public static String calculateFormattedDuration(String startDate, String endDate, String startTime,
            String endTime) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss"); // <- Updated here

        LocalDate startD = LocalDate.parse(startDate, dateFormatter);
        LocalDate endD = LocalDate.parse(endDate, dateFormatter);
        LocalTime startT = LocalTime.parse(startTime, timeFormatter);
        LocalTime endT = LocalTime.parse(endTime, timeFormatter);

        LocalDateTime start = LocalDateTime.of(startD, startT);
        LocalDateTime end = LocalDateTime.of(endD, endT);

        Duration duration = Duration.between(start, end);
        long days = duration.toDays();
        duration = duration.minusDays(days);
        long hours = duration.toHours();
        duration = duration.minusHours(hours);
        long minutes = duration.toMinutes();

        StringBuilder sb = new StringBuilder();
        if (days > 0)
            sb.append(days).append(" day").append(days > 1 ? "s" : "");
        if (hours > 0) {
            if (sb.length() > 0)
                sb.append(", ");
            sb.append(hours).append(" hour").append(hours > 1 ? "s" : "");
        }
        if (minutes > 0) {
            if (sb.length() > 0)
                sb.append(", ");
            sb.append(minutes).append(" minute").append(minutes > 1 ? "s" : "");
        }

        return sb.length() > 0 ? sb.toString() : "Less than a minute";
    }

    public JButton getVolunteerButton() {
        return volunteerButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JCheckBox getAgreeCheckBox() {
        return agreeBox;
    }

    public JLabel getVolunteerCountLabel() {
        return volunteerCountLabel;
    }

    public Services getCurrentService() {
        return currentService;
    }
}
