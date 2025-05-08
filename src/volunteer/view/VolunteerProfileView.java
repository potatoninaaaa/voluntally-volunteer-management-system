package volunteer.view;

import volunteer.model.Volunteer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class VolunteerProfileView extends JFrame {
    private JTextField txtAge, txtEmail, txtAddress;
    private JComboBox<String> genderComboBox;
    private JButton btnSaveChanges, btnDeleteAccount, btnServices, btnManage, btnProfile, toggleButton, bottomLogoutButton;
    private JPasswordField passwordField;
    private ImageIcon rawShow, rawHide, showIcon, hideIcon;

    public VolunteerProfileView(Volunteer volunteer) {
        setTitle("VolunTally");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Navbar
        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(87, 120, 82));
        navBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Branding
        JPanel branding = new JPanel();
        branding.setBackground(new Color(87, 120, 82));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("<html><span style='color:white;'>Volun</span><span style='color:#FFD700;'>Tally</span></html>");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        JLabel slogan = new JLabel("Every hand counts");
        slogan.setFont(new Font("SansSerif", Font.PLAIN, 12));
        slogan.setForeground(Color.WHITE);
        branding.add(title);
        branding.add(slogan);
        navBar.add(branding, BorderLayout.WEST);

        // Nav buttons
        JPanel navButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        navButtons.setBackground(new Color(87, 120, 82));
        btnServices = new JButton("Services");
        btnManage = new JButton("Manage");
        btnProfile = new JButton("Profile");
        for (JButton btn : new JButton[]{btnServices, btnManage, btnProfile}) {
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFont(new Font("SansSerif", Font.BOLD, 14));
            btn.setForeground(Color.WHITE);
        }
        navButtons.add(btnServices);
        navButtons.add(btnManage);
        navButtons.add(btnProfile);
        navBar.add(navButtons, BorderLayout.EAST);
        add(navBar, BorderLayout.NORTH);

        // Main Content
        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(Color.WHITE);

        // Profile image
        JLabel profilePic = new JLabel();
        ImageIcon originalIcon = new ImageIcon(getClass().getResource("/images/profile_user.png"));
        Image image = originalIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        profilePic.setIcon(new ImageIcon(image));
        profilePic.setBounds(130, 50, 120, 120);
        mainPanel.add(profilePic);

        // Name and ID
        JLabel nameLabel = new JLabel(volunteer.getVolunteerName());
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        nameLabel.setForeground(new Color(87, 120, 82));
        nameLabel.setBounds(270, 60, 300, 30);
        mainPanel.add(nameLabel);

        JLabel idLabel = new JLabel(String.format("%06d", volunteer.getVolunteerID()));
        idLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        idLabel.setForeground(new Color(87, 120, 82));
        idLabel.setBounds(270, 90, 100, 20);
        mainPanel.add(idLabel);

        // Form Fields
        txtAge = new JTextField(String.valueOf(volunteer.getAge()));
        txtAge.setBounds(500, 50, 120, 40);
        stylizeRoundedTextField(txtAge);
        mainPanel.add(txtAge);

        genderComboBox = new JComboBox<>(new String[]{"Female", "Male", "Other"});
        genderComboBox.setSelectedItem(volunteer.getGender());
        genderComboBox.setBounds(640, 50, 140, 40);
        genderComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        genderComboBox.setBorder(BorderFactory.createLineBorder(new Color(47, 97, 57), 1, true));
        mainPanel.add(genderComboBox);

        txtEmail = new JTextField(volunteer.getContactInfo());
        txtEmail.setBounds(500, 100, 280, 40);
        stylizeRoundedTextField(txtEmail);
        mainPanel.add(txtEmail);

        txtAddress = new JTextField(volunteer.getAddress());
        txtAddress.setBounds(500, 150, 280, 40);
        stylizeRoundedTextField(txtAddress);
        mainPanel.add(txtAddress);

        rawShow = new ImageIcon(getClass().getResource("/images/hide.png"));
        rawHide = new ImageIcon(getClass().getResource("/images/show.png"));
        showIcon = new ImageIcon(rawShow.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        hideIcon = new ImageIcon(rawHide.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));

        passwordField = new JPasswordField(volunteer.getPassword());
        passwordField.setBounds(500, 200, 250, 40);
        stylizeRoundedTextField(passwordField);

        toggleButton = new JButton(showIcon);
        toggleButton.setBounds(755, 200, 30, 40);
        toggleButton.setBorderPainted(false);
        toggleButton.setFocusPainted(false);
        toggleButton.setContentAreaFilled(false);

        mainPanel.add(passwordField);
        mainPanel.add(toggleButton);

        // Buttons
        btnDeleteAccount = new JButton("Delete Account");
        btnDeleteAccount.setBounds(130, 230, 180, 45);
        btnDeleteAccount.setBackground(new Color(206, 53, 53));
        btnDeleteAccount.setForeground(Color.WHITE);
        btnDeleteAccount.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnDeleteAccount.setFocusPainted(false);
        mainPanel.add(btnDeleteAccount);

        btnSaveChanges = new JButton("Save Changes");
        btnSaveChanges.setBounds(620, 260, 180, 45);
        btnSaveChanges.setBackground(new Color(87, 120, 82));
        btnSaveChanges.setForeground(Color.WHITE);
        btnSaveChanges.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSaveChanges.setFocusPainted(false);
        mainPanel.add(btnSaveChanges);

        add(mainPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        bottomPanel.setBackground(Color.WHITE);
        bottomLogoutButton = new JButton("Logout");
        bottomLogoutButton.setBackground(new Color(255, 215, 0));
        bottomLogoutButton.setForeground(Color.BLACK);
        bottomLogoutButton.setFocusPainted(false);
        bottomLogoutButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        bottomLogoutButton.setPreferredSize(new Dimension(180, 45));
        bottomPanel.add(bottomLogoutButton);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void stylizeRoundedTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(Color.GRAY);
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(47, 97, 57), 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));
    }

    public JButton getBtnSaveChanges() { return btnSaveChanges; }
    public JButton getBtnDeleteAccount() { return btnDeleteAccount; }
    public String getAge() { return txtAge.getText(); }
    public String getGender() { return (String) genderComboBox.getSelectedItem(); }
    public String getEmail() { return txtEmail.getText(); }
    public String getAddress() { return txtAddress.getText(); }
    public String getPassword() { return passwordField.getText(); }
    public JButton getBtnServices() { return btnServices; }
    public JButton getBtnManage() { return btnManage; }
    public JButton getBtnProfile() { return btnProfile; }
    public JButton getToggleButton() { return toggleButton; }
    public JPasswordField getPasswordField() { return passwordField; }
    public ImageIcon getShowIcon() { return showIcon; }
    public ImageIcon getHideIcon() { return hideIcon; }
    public JButton getBottomLogoutButton() { return bottomLogoutButton; }
}
