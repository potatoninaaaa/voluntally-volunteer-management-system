package connection;

import javax.swing.*;
import java.awt.*;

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

        // Welcome Label (Right side)
        JLabel welcomeLabel = new JLabel("Welcome to VolunTally System!");
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        welcomeLabel.setForeground(new Color(47, 97, 57));
        welcomeLabel.setBounds(530, 100, 350, 30);
        add(welcomeLabel);

        // Button sizing
        int buttonWidth = 200;
        int buttonHeight = 40;
        int spacing = 20;
        int rightCenterX = 650 - buttonWidth / 2; // Centered in the right half
        int startY = 180;

        adminButton = new JButton("Admin");
        adminButton.setBounds(rightCenterX, startY, buttonWidth, buttonHeight);
        styleButton(adminButton);
        add(adminButton);

        coordinatorButton = new JButton("Coordinator");
        coordinatorButton.setBounds(rightCenterX, startY + buttonHeight + spacing, buttonWidth, buttonHeight);
        styleButton(coordinatorButton);
        add(coordinatorButton);

        volunteerButton = new JButton("Volunteer");
        volunteerButton.setBounds(rightCenterX, startY + (buttonHeight + spacing) * 2, buttonWidth, buttonHeight);
        styleButton(volunteerButton);
        add(volunteerButton);

        setVisible(true);
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(78, 121, 88));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
    }
}
