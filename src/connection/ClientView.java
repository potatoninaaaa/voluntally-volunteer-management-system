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

        Font font = new Font("Segoe UI", Font.PLAIN, 16);
        Font titleFont = new Font("Segoe UI", Font.BOLD, 18);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        JLabel ipLabel = new JLabel("Enter Server IP Address:", SwingConstants.CENTER);
        ipLabel.setFont(titleFont);
        gbc.gridy = 0;
        add(ipLabel, gbc);

        ipField = new JTextField();
        ipField.setFont(font);
        gbc.gridy = 1;
        add(ipField, gbc);

        connectBtn = new JButton("Connect");
        connectBtn.setFont(font);
        connectBtn.setBackground(new Color(92, 119, 91)); // Dark green
        connectBtn.setForeground(Color.WHITE);
        connectBtn.setFocusPainted(false);
        connectBtn.setBorder(BorderFactory.createLineBorder(new Color(92, 119, 91), 1));
        connectBtn.setOpaque(true);
        connectBtn.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        connectBtn.setPreferredSize(new Dimension(100, 40));
        connectBtn.setUI(new RoundedButtonUI());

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

    // RoundedButtonUI class for custom button styling
    static class RoundedButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        @Override
        public void installUI(JComponent c) {
            super.installUI(c);
            c.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            c.setBackground(new Color(92, 119, 91));
            c.setForeground(Color.WHITE);
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = b.getWidth();
            int height = b.getHeight();

            // Rounded background
            g2.setColor(b.getBackground());
            g2.fillRoundRect(0, 0, width, height, 20, 20);

            // Text
            FontMetrics fm = g2.getFontMetrics();
            Rectangle r = new Rectangle(0, 0, width, height);
            String text = b.getText();
            int x = (width - fm.stringWidth(text)) / 2;
            int y = (height - fm.getHeight()) / 2 + fm.getAscent();

            g2.setColor(b.getForeground());
            g2.drawString(text, x, y);
            g2.dispose();
        }
    }
}
