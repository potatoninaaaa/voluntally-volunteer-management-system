package view;

import model.Beneficiary;
import model.Services;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VolunteerServicesOpportunitiesView extends JDialog {

    public VolunteerServicesOpportunitiesView(JFrame parent, Services service, List<Beneficiary> beneficiaries) {
        super(parent, "Service Details", true);
        setSize(950, 620);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(79, 107, 72));
        header.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        JLabel logo = new JLabel("Volun");
        logo.setFont(new Font("SansSerif", Font.BOLD, 28));
        logo.setForeground(Color.WHITE);

        JLabel logoTail = new JLabel("Tally");
        logoTail.setFont(new Font("SansSerif", Font.BOLD, 28));
        logoTail.setForeground(new Color(255, 204, 0));

        JLabel tagline = new JLabel("Every hand counts");
        tagline.setForeground(Color.WHITE);
        tagline.setFont(new Font("SansSerif", Font.ITALIC, 13));

        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        logoPanel.setBackground(new Color(79, 107, 72));
        logoPanel.add(logo);
        logoPanel.add(logoTail);

        JPanel leftHeader = new JPanel();
        leftHeader.setLayout(new BoxLayout(leftHeader, BoxLayout.Y_AXIS));
        leftHeader.setBackground(new Color(79, 107, 72));
        leftHeader.add(logoPanel);
        leftHeader.add(tagline);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        navPanel.setBackground(new Color(79, 107, 72));
        String[] navItems = {"Services", "Manage", "Logout"};
        for (String item : navItems) {
            JLabel label = new JLabel(item);
            label.setForeground(item.equals("Services") ? new Color(255, 204, 0) : Color.WHITE);
            label.setFont(new Font("SansSerif", Font.BOLD, 16));
            navPanel.add(label);
        }

        header.add(leftHeader, BorderLayout.WEST);
        header.add(navPanel, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Body
        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Color.WHITE);

        // Image
        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(getClass().getResource("/view/hand_logo.png")));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(450, 450));
        body.add(imageLabel, BorderLayout.WEST);

        // Service Details Panel
        JPanel details = new JPanel();
        details.setBackground(new Color(207, 232, 207));
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        details.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel(service.getServiceName());
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel id = new JLabel("Service ID: " + service.getServiceID());
        JLabel category = new JLabel("Category: " + service.getCategoryName());
        JLabel location = new JLabel("Location: " + service.getLocation());

        JLabel start = new JLabel("<html><b>START</b><br>Date: " + service.getStartDate() + "<br>Time: " + service.getStartTime() + "</html>");
        JLabel end = new JLabel("<html><b>END</b><br>Date: " + service.getEndDate() + "<br>Time: " + service.getEndTime() + "</html>");

        JPanel datePanel = new JPanel(new GridLayout(1, 2, 30, 0));
        datePanel.setBackground(new Color(207, 232, 207));
        datePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        datePanel.add(start);
        datePanel.add(end);

        // Beneficiaries
        StringBuilder beneficiaryList = new StringBuilder("<html><b>BENEFICIARIES:</b><br>");
        for (int i = 0; i < beneficiaries.size(); i++) {
            beneficiaryList.append((i + 1)).append(". ").append(beneficiaries.get(i).getBeneficiaryName()).append("<br>");
        }
        beneficiaryList.append("</html>");
        JLabel beneficiariesLabel = new JLabel(beneficiaryList.toString());

        JLabel duration = new JLabel("Service Duration: 14 days");
        JLabel volunteers = new JLabel("Volunteers: 3 persons");

        JCheckBox agreeBox = new JCheckBox("By checking this box, you are agreeing to our terms of service.");
        agreeBox.setBackground(new Color(207, 232, 207));

        // Buttons
        JButton backButton = new JButton("Go Back");
        backButton.setBackground(new Color(204, 0, 0));
        backButton.setForeground(Color.WHITE);

        JButton volunteerButton = new JButton("I Volunteer!");
        volunteerButton.setBackground(new Color(255, 204, 0));
        volunteerButton.setForeground(Color.BLACK);

        backButton.addActionListener(e -> dispose());

        volunteerButton.addActionListener(e -> {
            if (!agreeBox.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please agree to the terms of service.");
            } else {
                JOptionPane.showMessageDialog(this, "Thank you for volunteering!");
                dispose();
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(new Color(207, 232, 207));
        buttonPanel.add(backButton);
        buttonPanel.add(volunteerButton);

        // Add all components to details panel
        details.add(title);
        details.add(Box.createVerticalStrut(10));
        details.add(id);
        details.add(category);
        details.add(location);
        details.add(Box.createVerticalStrut(10));
        details.add(datePanel);
        details.add(Box.createVerticalStrut(10));
        details.add(beneficiariesLabel);
        details.add(Box.createVerticalStrut(10));
        details.add(duration);
        details.add(volunteers);
        details.add(Box.createVerticalStrut(10));
        details.add(agreeBox);
        details.add(Box.createVerticalStrut(15));
        details.add(buttonPanel);

        body.add(details, BorderLayout.CENTER);
        add(body, BorderLayout.CENTER);
    }
}
