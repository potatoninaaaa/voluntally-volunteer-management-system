package connection;

import javax.swing.*;
import java.awt.*;

public class ClientView extends JFrame {
    public JTextField ipField;
    public JButton connectBtn;
    public JLabel statusLabel;

    public ClientView() {
        setTitle("Connect to VolunTally Server");
        setSize(400, 180);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1));

        JLabel ipLabel = new JLabel("Enter Server IP Address:", SwingConstants.CENTER);
        ipField = new JTextField("");
        connectBtn = new JButton("Connect");
        statusLabel = new JLabel("Status: Waiting for connection", SwingConstants.CENTER);

        add(ipLabel);
        add(ipField);
        add(connectBtn);
        add(statusLabel);
    }

    public void updateStatus(String message) {
        statusLabel.setText("Status: " + message);
    }
}
