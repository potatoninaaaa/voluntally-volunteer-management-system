package volunteer.view;

import javax.swing.*;
import java.awt.*;

public class VolunteerRegisterView extends JFrame {
    public JTextField nameField, contactField, ageField, addressField;
    public JPasswordField passwordField;
    public JButton joinButton, alreadyVolunteerButton;
    public JComboBox<String> genderComboBox;


    public VolunteerRegisterView() {
        setTitle("Join VolunTally - Volunteer Registration");
        setSize(900, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        // Logo
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/hand_logo.png"));
        Image scaledImage = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(scaledImage));
        logo.setBounds(80, 180, 200, 200);
        add(logo);

        // Title
        JLabel title = new JLabel();
        title.setText("<html><span style='color:#2F6139;'>Volun</span><span style='color:#F2C94C;'>Tally</span></html>");
        title.setFont(new Font("SansSerif", Font.BOLD, 48));
        title.setBounds(80, 60, 400, 50);
        add(title);

        // Subtitle
        JLabel subtitle = new JLabel("Every hand counts");
        subtitle.setFont(new Font("SansSerif", Font.ITALIC, 20));
        subtitle.setForeground(new Color(47, 97, 57));
        subtitle.setBounds(80, 120, 300, 30);
        add(subtitle);

        // Registration Title
        JLabel regTitle = new JLabel("Join as a Volunteer");
        regTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        regTitle.setForeground(new Color(47, 97, 57));
        regTitle.setBounds(500, 50, 300, 30);
        add(regTitle);

        // Fields
        nameField = new JTextField();
        nameField.setBorder(BorderFactory.createTitledBorder("Full Name"));
        nameField.setBounds(500, 100, 300, 45);
        add(nameField);

        contactField = new JTextField();
        contactField.setBorder(BorderFactory.createTitledBorder("Email"));
        contactField.setBounds(500, 155, 300, 45);
        add(contactField);

        ageField = new JTextField();
        ageField.setBorder(BorderFactory.createTitledBorder("Age"));
        ageField.setBounds(500, 210, 300, 45);
        add(ageField);

        String[] genderOption = {"Female", "Male", "Other"};
        genderComboBox = new JComboBox<>(genderOption);
        genderComboBox.setBorder(BorderFactory.createTitledBorder("Gender"));
        genderComboBox.setBounds(500, 265, 300, 45);
        add(genderComboBox);

        addressField = new JTextField();
        addressField.setBorder(BorderFactory.createTitledBorder("Address"));
        addressField.setBounds(500, 320, 300, 45);
        add(addressField);

        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder("Password"));
        passwordField.setBounds(500, 375, 300, 45);
        add(passwordField);

        // Join Button
        joinButton = new JButton("Join VolunTally");
        joinButton.setBounds(500, 430, 300, 35);
        joinButton.setBackground(new Color(78, 121, 88));
        joinButton.setForeground(Color.WHITE);
        joinButton.setFocusPainted(false);
        add(joinButton);

        // Already Registered Button
        alreadyVolunteerButton = new JButton("Already a Volunteer? Login");
        alreadyVolunteerButton.setBounds(500, 475, 300, 30);
        alreadyVolunteerButton.setBackground(Color.WHITE);
        alreadyVolunteerButton.setForeground(new Color(47, 97, 57));
        alreadyVolunteerButton.setFocusPainted(false);
        alreadyVolunteerButton.setBorder(BorderFactory.createLineBorder(new Color(47, 97, 57)));
        add(alreadyVolunteerButton);

        setVisible(true);
    }
}
