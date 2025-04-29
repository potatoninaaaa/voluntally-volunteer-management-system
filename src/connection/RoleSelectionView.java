package connection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoleSelectionView extends JFrame {
    public JButton adminButton, coordinatorButton, volunteerButton;

    public RoleSelectionView() {
        setTitle("VolunTally - Role Selection");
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

        // Welcome Label
        JLabel welcomeLabel = new JLabel("Welcome to VolunTally System!");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcomeLabel.setForeground(new Color(47, 97, 57));
        welcomeLabel.setBounds(530, 100, 350, 30);
        add(welcomeLabel);


        // Button sizing and positioning
        int buttonWidth = 200;
        int buttonHeight = 45;
        int spacing = 20;
        int rightCenterX = 650 - buttonWidth / 2;
        int startY = 180;

        adminButton = createStyledButton("Admin");
        adminButton.setBounds(rightCenterX, startY, buttonWidth, buttonHeight);
        add(adminButton);

        coordinatorButton = createStyledButton("Coordinator");
        coordinatorButton.setBounds(rightCenterX, startY + buttonHeight + spacing, buttonWidth, buttonHeight);
        add(coordinatorButton);

        volunteerButton = createStyledButton("Volunteer");
        volunteerButton.setBounds(rightCenterX, startY + (buttonHeight + spacing) * 2, buttonWidth, buttonHeight);
        add(volunteerButton);

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        Color defaultColor = new Color(78, 121, 88);
        Color hoverColor = new Color(97, 146, 107);

        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {
                // No visible border
            }
        };

        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(defaultColor);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(defaultColor);
            }
        });

        return button;
    }
}
