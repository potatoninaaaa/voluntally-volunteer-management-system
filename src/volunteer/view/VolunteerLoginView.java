package volunteer.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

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

        // Back Button - top left
        backButton = createRoundedButton("← Back", Color.WHITE, new Color(47, 97, 57));
        backButton.setBounds(20, 20, 80, 35);
        add(backButton);

        // Logo
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/hand_logo.png"));
        Image scaledImage = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(scaledImage));
        logo.setBounds(80, 180, 180, 180);
        add(logo);

        // Title
        JLabel title = new JLabel("<html><span style='color:#2F6139;'>Volun</span><span style='color:#F2C94C;'>Tally</span></html>");
        title.setFont(new Font("Segoe UI", Font.BOLD, 56));
        title.setBounds(80, 60, 400, 60);
        add(title);

        // Subtitle
        JLabel subtitle = new JLabel("Every hand counts");
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 20));
        subtitle.setForeground(new Color(47, 97, 57));
        subtitle.setBounds(80, 120, 300, 30);
        add(subtitle);

        // Register Button (top right)
        registerButton = createRoundedButton("Register as Volunteer", new Color(47, 97, 57), Color.WHITE);
        registerButton.setBounds(500, 360, 300, 45); // below loginButton
        add(registerButton);


        // Login Title
        JLabel loginTitle = new JLabel("Login to your Volunteer Account!");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        loginTitle.setForeground(new Color(47, 97, 57));
        loginTitle.setBounds(500, 90, 350, 30);
        add(loginTitle);

        // Email Field
        emailField = new JTextField("Volunteer Email");
        stylizeRoundedTextField(emailField);
        emailField.setBounds(500, 150, 300, 42);
        add(emailField);

        emailField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (emailField.getText().equals("Volunteer Email")) {
                    emailField.setText("");
                    emailField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (emailField.getText().isEmpty()) {
                    emailField.setText("Volunteer Email");
                    emailField.setForeground(Color.GRAY);
                }
            }
        });

        // Password Field
        passwordField = new JPasswordField("Password");
        passwordField.setEchoChar((char) 0);
        stylizeRoundedTextField(passwordField);
        passwordField.setBounds(500, 200, 300, 42);
        add(passwordField);

        passwordField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).equals("Password")) {
                    passwordField.setText("");
                    passwordField.setForeground(Color.BLACK);
                    passwordField.setEchoChar('•');
                }
            }

            public void focusLost(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).isEmpty()) {
                    passwordField.setText("Password");
                    passwordField.setForeground(Color.GRAY);
                    passwordField.setEchoChar((char) 0);
                }
            }
        });

        // Password Visibility Toggle
        ImageIcon showIcon = new ImageIcon(new ImageIcon(getClass().getResource("/images/show.png")).getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        ImageIcon hideIcon = new ImageIcon(new ImageIcon(getClass().getResource("/images/hide.png")).getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));

        togglePasswordButton = new JToggleButton(hideIcon);
        togglePasswordButton.setBounds(805, 200, 30, 42);
        togglePasswordButton.setBorderPainted(false);
        togglePasswordButton.setContentAreaFilled(false);
        togglePasswordButton.setFocusPainted(false);
        togglePasswordButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        togglePasswordButton.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (!String.valueOf(passwordField.getPassword()).equals("Password")) {
                    passwordField.setEchoChar((char) 0);
                    togglePasswordButton.setIcon(showIcon);
                }
            }

            public void mouseReleased(MouseEvent e) {
                if (!String.valueOf(passwordField.getPassword()).equals("Password")) {
                    passwordField.setEchoChar('•');
                    togglePasswordButton.setIcon(hideIcon);
                }
            }
        });

        add(togglePasswordButton);

        // Terms
        JLabel terms = new JLabel("<html><div style='text-align: center;'>By signing up and completing your registration as a volunteer,<br>you acknowledge that you agree to our Terms of Service and Privacy Policy.</div></html>");
        terms.setFont(new Font("Segoe UI", Font.PLAIN, 8));
        terms.setForeground(new Color(120, 120, 120));
        terms.setBounds(515, 275, 320, 40);
        add(terms);

        // Login Button
        loginButton = createRoundedButton("Login", new Color(78, 121, 88), Color.WHITE);
        loginButton.setBounds(500, 310, 300, 45);
        add(loginButton);


        // Forgot Password Button
        forgotPasswordButton = new JButton("Forgot Password?");
        forgotPasswordButton.setBounds(500, 250, 150, 20); // just below passwordField
        forgotPasswordButton.setForeground(new Color(120, 120, 120));
        forgotPasswordButton.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        forgotPasswordButton.setBackground(Color.WHITE);
        forgotPasswordButton.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordButton.setFocusPainted(false);
        forgotPasswordButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordButton.setHorizontalAlignment(SwingConstants.LEFT);
        add(forgotPasswordButton);


        setVisible(true);
    }

    private void stylizeRoundedTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(Color.GRAY);
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(47, 97, 57), 1, true), // Rounded green border
                new EmptyBorder(10, 12, 10, 12)
        ));
    }


    private JButton createRoundedButton(String text, Color bg, Color fg) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                if (getModel().isRollover()) {
                    g.setColor(bg.darker());
                } else {
                    g.setColor(bg);
                }
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                g.setColor(bg);
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
            }
        };
        button.setForeground(fg);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setOpaque(false);
        return button;
    }

}
