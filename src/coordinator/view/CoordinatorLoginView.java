package coordinator.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CoordinatorLoginView extends JFrame {
    private JTextField coordinatorEmailField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private Color primaryGreen = new Color(71, 117, 76);
    private Color primaryYellow = new Color(255, 204, 0);

    public CoordinatorLoginView() {
        setTitle("VolunTally");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Logo Panel (North)
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        JLabel logoText = new JLabel("VolunTally");
        logoText.setFont(new Font("Arial", Font.BOLD, 40));
        logoText.setForeground(primaryGreen);
        JLabel tagline = new JLabel("Every hand counts");
        tagline.setFont(new Font("Arial", Font.ITALIC, 20));
        tagline.setForeground(new Color(71, 117, 76));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.add(logoText);
        textPanel.add(tagline);
        logoPanel.add(textPanel);
        add(logoPanel, BorderLayout.NORTH);

        // Main Content Panel (Center)
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Login Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel loginTitle = new JLabel("Login to your Coordinator Account");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 24));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(loginTitle);
        formPanel.add(Box.createVerticalStrut(20));

        // Coordinator Email Field
        coordinatorEmailField = new JTextField(20);
        coordinatorEmailField.setMaximumSize(new Dimension(300, 40));
        coordinatorEmailField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        JLabel idLabel = new JLabel("Coordinator Email");
        idLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(idLabel);
        formPanel.add(coordinatorEmailField);
        formPanel.add(Box.createVerticalStrut(10));

        // Password Field
        passwordField = new JPasswordField(20);
        passwordField.setMaximumSize(new Dimension(300, 40));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        formPanel.add(Box.createVerticalStrut(20));

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setMaximumSize(new Dimension(300, 40));
        loginButton.setBackground(primaryGreen);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(loginButton);

        // Terms Text
        JLabel termsText = new JLabel(
                "<html><center>By signing up and completing your registration as a volunteer, you<br>acknowledge and agree to abide by our Terms of Service and Privacy Policy.</center></html>");
        termsText.setAlignmentX(Component.CENTER_ALIGNMENT);
        termsText.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(termsText);

        mainPanel.add(formPanel);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public String getCoordinatorEmail() {
        return coordinatorEmailField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void clearFields() {
        coordinatorEmailField.setText("");
        passwordField.setText("");
    }

    public JButton getLoginButton() {
        return loginButton;
    }

    //to add back button...
}