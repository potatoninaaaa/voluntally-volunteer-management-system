package connection;

import javax.swing.*;
import java.awt.*;

/**
 * Main server UI, displays controls and real-time logs.
 */
public class ServerView extends JFrame implements LogView {
    public JLabel ipLabel;
    public JLabel statusLabel;
    public JButton startBtn;
    public JButton stopBtn;
    public JTextArea logArea;

    public ServerView() {
        setTitle("VolunTally Server");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        Font titleFont = new Font("Segoe UI", Font.BOLD, 18);
        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        // Header
        JLabel header = new JLabel("VolunTally Server", SwingConstants.CENTER);
        header.setFont(titleFont);
        gbc.gridy = 0;
        add(header, gbc);

        // IP label
        ipLabel = new JLabel("Server IP: Not started", SwingConstants.CENTER);
        ipLabel.setFont(font);
        gbc.gridy = 1;
        add(ipLabel, gbc);

        // Status label
        statusLabel = new JLabel("Status: Offline", SwingConstants.CENTER);
        statusLabel.setFont(font);
        gbc.gridy = 2;
        add(statusLabel, gbc);

        // Buttons
        startBtn = new JButton("Start Server");
        stopBtn = new JButton("Stop Server");
        stopBtn.setEnabled(false);
        styleButton(startBtn, font);
        styleButton(stopBtn, font);

        // Make buttons share space evenly
        gbc.gridwidth = 1;
        gbc.gridy = 3;
        gbc.weightx = 0.5; // each button takes half of available width
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        add(startBtn, gbc);

        gbc.gridx = 1;
        add(stopBtn, gbc);

        // Reset weightx for other components
        gbc.weightx = 0;

        // Log area
        logArea = new JTextArea(12, 40);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(logArea,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        add(scroll, gbc);
    }

    private void styleButton(JButton btn, Font font) {
        btn.setFont(font);
        btn.setBackground(new Color(92, 119, 91));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        // Remove fixed preferred size to allow dynamic sizing
        btn.setUI(new RoundedButtonUI());
    }

    public void setIP(String ip) {
        ipLabel.setText("Server IP: " + ip);
    }

    public void updateStatus(String status) {
        statusLabel.setText("Status: " + status);
    }

    @Override
    public void appendLog(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    // RoundedButtonUI for consistent button look
    static class RoundedButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        @Override
        public void installUI(JComponent c) {
            super.installUI(c);
            c.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            c.setBackground(new Color(92, 119, 91));
            c.setForeground(Color.WHITE);
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = b.getWidth(), h = b.getHeight();
            g2.setColor(b.getBackground());
            g2.fillRoundRect(0, 0, w, h, 20, 20);

            FontMetrics fm = g2.getFontMetrics();
            String text = b.getText();
            int x = (w - fm.stringWidth(text)) / 2;
            int y = (h - fm.getHeight()) / 2 + fm.getAscent();

            g2.setColor(b.getForeground());
            g2.drawString(text, x, y);
            g2.dispose();
        }
    }
}