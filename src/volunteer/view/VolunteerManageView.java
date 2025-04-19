package volunteer.view;

import volunteer.model.Volunteer;

import javax.swing.*;
import java.awt.*;

public class VolunteerManageView extends JFrame {
    private JTextField txtAge, txtGender, txtEmail, txtAddress, txtPassword;
    private JButton btnSaveChanges, btnDeleteAccount, btnServices, btnManage, btnLogout;

    public VolunteerManageView(Volunteer volunteer) {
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
        btnLogout = new JButton("Logout");
        for (JButton btn : new JButton[]{btnServices, btnManage, btnLogout}) {
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFont(new Font("SansSerif", Font.BOLD, 14));
            btn.setForeground(Color.WHITE);
        }
        btnManage.setForeground(new Color(255, 215, 0)); // highlight Manage
        navButtons.add(btnServices);
        navButtons.add(btnManage);
        navButtons.add(btnLogout);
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
        txtGender = new JTextField(volunteer.getGender(), 10);
        txtEmail = new JTextField(volunteer.getContactInfo(), 20);
        txtAddress = new JTextField(volunteer.getAddress(), 20);
        txtPassword = new JTextField(volunteer.getPassword(), 20);

        gbc.gridy = 1;
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        mainPanel.add(txtAge, gbc);
        gbc.gridx = 2;
        mainPanel.add(txtGender, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        mainPanel.add(txtEmail, gbc);

        gbc.gridy = 3;
        mainPanel.add(txtAddress, gbc);

        gbc.gridy = 4;
        mainPanel.add(txtPassword, gbc);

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
        return txtGender.getText();
    }

    public String getEmail() {
        return txtEmail.getText();
    }

    public String getAddress() {
        return txtAddress.getText();
    }

    public String getPassword() {
        return txtPassword.getText();
    }

    public JButton getBtnServices() {
        return btnServices;
    }

    public JButton getBtnManage() {
        return btnManage;
    }

    public JButton getBtnLogout() {
        return btnLogout;
    }
}
