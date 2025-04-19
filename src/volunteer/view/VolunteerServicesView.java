package volunteer.view;

import volunteer.model.Beneficiary;
import volunteer.model.Services;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VolunteerServicesView extends JDialog {
    public JButton btnServices, btnManage, btnLogout, volunteerButton, backButton;
    public JCheckBox agreeBox;

    public VolunteerServicesView(JFrame parent, Services service, List<Beneficiary> beneficiaries) {
        super(parent, "Service Details", true);
        setSize(700, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(87, 120, 82));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(87, 120, 82));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

        JLabel voluntallyTitle = new JLabel("<html><span style='color:white;'>Volun</span><span style='color:#FFD700;'>Tally</span></html>");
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
        for (JButton btn : new JButton[]{btnServices, btnManage, btnLogout}) {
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

        // Body
        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Color.WHITE);

        // Image
        JLabel imageLabel = new JLabel();
        ImageIcon originalIcon = new ImageIcon(getClass().getResource("/images/hand_logo.png"));
        Image image = originalIcon.getImage().getScaledInstance(260, 260, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(image));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(260, 260));
        body.add(imageLabel, BorderLayout.WEST);

        JPanel details = new JPanel(new GridBagLayout());
        details.setBackground(new Color(207, 232, 207));
        details.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(207, 232, 207)),  // you can remove or change this color
                BorderFactory.createEmptyBorder(20, 20, 20, 20)             // balanced padding
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 0, 5, 0); // spacing between components
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;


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


        //TO IMPLEMENT PROPERLY!!!!!
        JLabel duration = new JLabel("Service Duration: 14 days");
        JLabel volunteers = new JLabel("Volunteers: 3 persons");

        agreeBox = new JCheckBox("By checking this box, you are agreeing to our terms of service.");
        agreeBox.setBackground(new Color(207, 232, 207));

        // Buttons
        backButton = new JButton("Go Back");
        backButton.setBackground(new Color(204, 0, 0));
        backButton.setForeground(Color.WHITE);

        volunteerButton = new JButton("I Volunteer!");
        volunteerButton.setBackground(new Color(255, 204, 0));
        volunteerButton.setForeground(Color.BLACK);

        //backButton.addActionListener(e -> dispose());

//        volunteerButton.addActionListener(e -> {
//            if (!agreeBox.isSelected()) {
//                JOptionPane.showMessageDialog(this, "Please agree to the terms of service.");
//            } else {
//                JOptionPane.showMessageDialog(this, "Thank you for volunteering!");
//                dispose();
//            }
//        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(new Color(207, 232, 207));
        buttonPanel.add(backButton);
        buttonPanel.add(volunteerButton);

        gbc.gridy = 0;
        details.add(title, gbc);

        gbc.gridy++;
        details.add(id, gbc);

        gbc.gridy++;
        details.add(category, gbc);

        gbc.gridy++;
        details.add(location, gbc);

        gbc.gridy++;
        details.add(datePanel, gbc);

        gbc.gridy++;
        details.add(beneficiariesLabel, gbc);

        gbc.gridy++;
        details.add(duration, gbc);

        gbc.gridy++;
        details.add(volunteers, gbc);

        gbc.gridy++;
        details.add(agreeBox, gbc);

        gbc.gridy++;
        details.add(buttonPanel, gbc);

        JScrollPane scrollPane = new JScrollPane(details);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        body.add(scrollPane, BorderLayout.CENTER);
        add(body, BorderLayout.CENTER);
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

}
