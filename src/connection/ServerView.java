package connection;

import javax.swing.*;
import java.awt.*;

public class ServerView extends JFrame {
    private JLabel ipLabel;
    private JLabel statusLabel;
    public JButton startBtn;
    public JButton stopBtn;

    public ServerView() {
        setTitle("VolunTally Server");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1));

        ipLabel = new JLabel("Server IP: Not started", SwingConstants.CENTER);
        statusLabel = new JLabel("Status: Offline", SwingConstants.CENTER);

        startBtn = new JButton("Start Server");
        stopBtn = new JButton("Stop Server");
        stopBtn.setEnabled(false); // initially disabled

        add(ipLabel);
        add(statusLabel);
        add(startBtn);
        add(stopBtn);
    }

    public void setIP(String ip) {
        ipLabel.setText("Server IP: " + ip);
    }

    public void updateStatus(String status) {
        statusLabel.setText("Status: " + status);
    }

    public JButton getStartBtn() {
        return startBtn;
    }

    public JButton getStopBtn() {
        return stopBtn;
    }
}
