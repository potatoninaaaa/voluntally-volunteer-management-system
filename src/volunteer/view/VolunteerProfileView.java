package volunteer.view;

import volunteer.model.Volunteer;

import javax.swing.*;
import java.awt.*;
import java.rmi.RemoteException;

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
        btnProfile.setForeground(new Color(255, 215, 0)); // highlight Manage
        navButtons.add(btnServices);
        navButtons.add(btnManage);
        navButtons.add(btnProfile);
        navBar.add(navButtons, BorderLayout.EAST);
        add(navBar, BorderLayout.NORTH);

        // Main Content
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);

        // Profile image
        JLabel profilePic = new JLabel();
        ImageIcon originalIcon = new ImageIcon(getClass().getResource("/images/profile_placeholder.png"));
        Image image = originalIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        profilePic.setIcon(new ImageIcon(image));
        profilePic.setPreferredSize(new Dimension(100, 100));
        profilePic.setBorder(BorderFactory.createLineBorder(new Color(87, 120, 82), 2));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        mainPanel.add(profilePic, gbc);

        // Name and ID
        JPanel namePanel = new JPanel();
        namePanel.setLayout(new BoxLayout(namePanel, BoxLayout.Y_AXIS));
        namePanel.setBackground(Color.WHITE);
        JLabel nameLabel = new JLabel(volunteer.getVolunteerName());
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        nameLabel.setForeground(new Color(87, 120, 82));
        JLabel idLabel = new JLabel(String.format("%06d", volunteer.getVolunteerID()));
        idLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        idLabel.setForeground(new Color(87, 120, 82));
        namePanel.add(nameLabel);
        namePanel.add(idLabel);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(namePanel, gbc);

        // Form Fields
        txtAge = new JTextField(String.valueOf(volunteer.getAge()), 10);
        String[] genderOptions = {"Female", "Male", "Other"};
        genderComboBox = new JComboBox<>(genderOptions);
        genderComboBox.setSelectedItem(volunteer.getGender());
        txtEmail = new JTextField(volunteer.getContactInfo(), 20);
        txtAddress = new JTextField(volunteer.getAddress(), 20);

        rawShow = new ImageIcon(getClass().getResource("/images/hide.png"));
        rawHide = new ImageIcon(getClass().getResource("/images/show.png"));

        showIcon = new ImageIcon(rawShow.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        hideIcon = new ImageIcon(rawHide.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));

        passwordField = new JPasswordField(volunteer.getPassword(), 20);
        passwordField.setEchoChar('\u2022');

        toggleButton = new JButton(showIcon);
        toggleButton.setPreferredSize(new Dimension(30, 30));
        toggleButton.setBorderPainted(false);
        toggleButton.setFocusPainted(false);
        toggleButton.setContentAreaFilled(false);

        JPanel passwordPanel = new JPanel(new BorderLayout());
        passwordPanel.setBackground(Color.WHITE);
        passwordPanel.add(passwordField, BorderLayout.CENTER);
        passwordPanel.add(toggleButton, BorderLayout.EAST);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        bottomPanel.setBackground(Color.WHITE);

        bottomLogoutButton = new JButton("Logout");
        bottomLogoutButton.setBackground(new Color(255, 215, 0));
        bottomLogoutButton.setForeground(Color.BLACK);
        bottomLogoutButton.setFocusPainted(false);
        bottomLogoutButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        bottomLogoutButton.setPreferredSize(new Dimension(120, 40));

        bottomPanel.add(bottomLogoutButton);
        add(bottomPanel, BorderLayout.SOUTH);

        gbc.gridy = 1;
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        mainPanel.add(txtAge, gbc);
        gbc.gridx = 2;
        mainPanel.add(genderComboBox, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        mainPanel.add(txtEmail, gbc);

        gbc.gridy = 3;
        mainPanel.add(txtAddress, gbc);

        gbc.gridy = 4;
        mainPanel.add(passwordPanel, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(Color.WHITE);
        btnDeleteAccount = new JButton("Delete Account");
        btnDeleteAccount.setBackground(new Color(206, 53, 53));
        btnDeleteAccount.setForeground(Color.WHITE);
        btnDeleteAccount.setFocusPainted(false);
        btnDeleteAccount.setPreferredSize(new Dimension(140, 40));
        buttonPanel.add(btnDeleteAccount);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        mainPanel.add(buttonPanel, gbc);

        btnSaveChanges = new JButton("Save Changes");
        btnSaveChanges.setBackground(new Color(87, 120, 82));
        btnSaveChanges.setForeground(Color.WHITE);
        btnSaveChanges.setFocusPainted(false);
        btnSaveChanges.setPreferredSize(new Dimension(140, 40));

        gbc.gridx = 2;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.EAST;
        mainPanel.add(btnSaveChanges, gbc);

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    // Getters for volunteer.admin.controller logic
    public JButton getBtnSaveChanges() {
        return btnSaveChanges;
    }

    public JButton getBtnDeleteAccount() {
        return btnDeleteAccount;
    }

    public String getAge() {
        return txtAge.getText();
    }

    public String getGender() {
        return (String) genderComboBox.getSelectedItem();
    }

    public String getEmail() {
        return txtEmail.getText();
    }

    public String getAddress() {
        return txtAddress.getText();
    }

    public String getPassword() {
        return passwordField.getText();
    }

    public JButton getBtnServices() {
        return btnServices;
    }

    public JButton getBtnManage() {
        return btnManage;
    }

    public JButton getBtnProfile() {
        return btnProfile;
    }

    public JButton getToggleButton() {
        return toggleButton;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public ImageIcon getShowIcon() {
        return showIcon;
    }

    public ImageIcon getHideIcon() {
        return hideIcon;
    }

    public JButton getBottomLogoutButton() {
        return bottomLogoutButton;
    }

}
