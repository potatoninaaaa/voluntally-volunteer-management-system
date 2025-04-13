package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class VolunteerLoginView extends JFrame {
    public JTextField emailField;
    public JPasswordField passwordField;
    public JButton loginButton, registerButton;

    public VolunteerLoginView() {
        setTitle("VolunTally - Login");
        setSize(900, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        // Logo
        ImageIcon icon = new ImageIcon(getClass().getResource("/view/hand_logo.png"));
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

        // Register Button (top right)
        registerButton = new JButton("Register as Volunteer");
        registerButton.setBounds(700, 20, 170, 35);
        registerButton.setBackground(new Color(78, 121, 88));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        add(registerButton);

        // Login Title
        JLabel loginTitle = new JLabel("Login to your Volunteer Account!");
        loginTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        loginTitle.setForeground(new Color(47, 97, 57));
        loginTitle.setBounds(500, 100, 350, 30);
        add(loginTitle);

        // Email Field with Placeholder
        emailField = new JTextField("Email");
        emailField.setForeground(Color.GRAY);
        emailField.setBounds(500, 160, 300, 30);
        add(emailField);

        emailField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (emailField.getText().equals("Email")) {
                    emailField.setText("");
                    emailField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (emailField.getText().isEmpty()) {
                    emailField.setForeground(Color.GRAY);
                    emailField.setText("Email");
                }
            }
        });

        // Password Field with Placeholder
        passwordField = new JPasswordField("Password");
        passwordField.setEchoChar((char) 0);
        passwordField.setForeground(Color.GRAY);
        passwordField.setBounds(500, 210, 300, 30);
        add(passwordField);

        passwordField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).equals("Password")) {
                    passwordField.setText("");
                    passwordField.setEchoChar('•');
                    passwordField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).isEmpty()) {
                    passwordField.setForeground(Color.GRAY);
                    passwordField.setEchoChar((char) 0);
                    passwordField.setText("Password");
                }
            }
        });

        // Terms label
        JLabel terms = new JLabel("<html><center>By signing up and completing your registration as a volunteer, you<br>" +
                "acknowledge and agree to abide by our Terms of adminDraftNotFinal.Service and Privacy Policy.</center></html>");
        terms.setFont(new Font("SansSerif", Font.PLAIN, 10));
        terms.setForeground(new Color(100, 100, 100));
        terms.setBounds(500, 260, 350, 40);
        add(terms);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(500, 310, 300, 35);
        loginButton.setBackground(new Color(78, 121, 88));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        loginButton.setFocusPainted(false);
        add(loginButton);

        setVisible(true);
    }
}
