package connection;

import javax.swing.*;
import java.awt.*;

public class ClientView extends JFrame {
    public JTextField ipField;
    public JButton connectBtn;
    public JLabel statusLabel;

    public ClientView() {
        setTitle("Connect to VolunTally Server");
        setSize(500, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        Font titleFont = new Font("Segoe UI", Font.BOLD, 18);
        Font font = new Font("Segoe UI", Font.PLAIN, 16);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        JLabel header = new JLabel("Enter Server IP Address:", SwingConstants.CENTER);
        header.setFont(titleFont);
        gbc.gridy = 0;
        add(header, gbc);

        ipField = new JTextField();
        ipField.setFont(font);
        gbc.gridy = 1;
        add(ipField, gbc);

        connectBtn = new JButton("Connect");
        connectBtn.setFont(font);
        connectBtn.setBackground(new Color(92, 119, 91));
        connectBtn.setForeground(Color.WHITE);
        connectBtn.setFocusPainted(false);
        connectBtn.setOpaque(true);
        connectBtn.setPreferredSize(new Dimension(120, 40));
        gbc.gridy = 2;
        add(connectBtn, gbc);

        statusLabel = new JLabel("Status: Waiting for connection", SwingConstants.CENTER);
        statusLabel.setFont(font);
        gbc.gridy = 3;
        add(statusLabel, gbc);
    }

    public void updateStatus(String message) {
        statusLabel.setText("Status: " + message);
    }
}