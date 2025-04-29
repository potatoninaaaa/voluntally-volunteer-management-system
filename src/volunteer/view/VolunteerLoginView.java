package volunteer.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VolunteerLoginView extends JFrame {
    public JTextField emailField;
    public JPasswordField passwordField;
    public JButton forgotPasswordButton;
    public JButton loginButton, registerButton, backButton;
    public JToggleButton togglePasswordButton;

    public VolunteerLoginView() {
        setTitle("VolunTally - Volunteer Login");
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

        // Load and scale icons
        ImageIcon rawShow = new ImageIcon(getClass().getResource("/images/show.png"));
        ImageIcon rawHide = new ImageIcon(getClass().getResource("/images/hide.png"));

        ImageIcon showIcon = new ImageIcon(rawShow.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        ImageIcon hideIcon = new ImageIcon(rawHide.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));

        passwordField = new JPasswordField("Password");
        passwordField.setEchoChar((char) 0); // No masking initially because of placeholder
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

        JButton togglePasswordButton = new JButton(hideIcon);
        togglePasswordButton.setBounds(800, 210, 30, 30);
        togglePasswordButton.setBorderPainted(false);
        togglePasswordButton.setContentAreaFilled(false);
        togglePasswordButton.setFocusPainted(false);

        togglePasswordButton.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (!String.valueOf(passwordField.getPassword()).equals("Password")) {
                    passwordField.setEchoChar((char) 0); // Show text
                    togglePasswordButton.setIcon(showIcon);
                }
            }

            public void mouseReleased(MouseEvent e) {
                if (!String.valueOf(passwordField.getPassword()).equals("Password")) {
                    passwordField.setEchoChar('•'); // Re-mask
                    togglePasswordButton.setIcon(hideIcon);
                }
            }
        });

        add(togglePasswordButton);


        JLabel terms = new JLabel("<html><div style='text-align: center;'>By signing up and completing your registration as a volunteer,<br>you acknowledge that you have read, understood, and agree to comply with our Terms of Service and Privacy Policy.</div></html>");
        terms.setFont(new Font("SansSerif", Font.PLAIN, 10));
        terms.setForeground(new Color(100, 100, 100));
        terms.setBounds(500, 260, 300, 40); // Match Login button width
        add(terms);

        loginButton = new JButton("Login");
        loginButton.setBounds(500, 310, 300, 35);
        loginButton.setBackground(new Color(78, 121, 88));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        loginButton.setFocusPainted(false);
        add(loginButton);

        backButton = new JButton("Back");
        backButton.setBounds(500, 360, 300, 35);
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(47, 97, 57));
        backButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        backButton.setBorder(BorderFactory.createLineBorder(new Color(47, 97, 57)));
        backButton.setFocusPainted(false);
        add(backButton);

        forgotPasswordButton = new JButton("Forgot Password?");
        forgotPasswordButton.setBounds(500, 400, 300, 30);
        forgotPasswordButton.setForeground(new Color(100, 100, 100));
        forgotPasswordButton.setBackground(Color.WHITE);
        forgotPasswordButton.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordButton.setFocusPainted(false);
        forgotPasswordButton.setFont(new Font("SansSerif", Font.ITALIC, 12));
        add(forgotPasswordButton);

        setVisible(true);
    }

}
