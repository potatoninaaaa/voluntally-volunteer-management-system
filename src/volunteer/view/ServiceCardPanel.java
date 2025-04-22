package volunteer.view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import volunteer.model.ServiceCardData;

public class ServiceCardPanel extends JPanel {

    public ServiceCardPanel(ServiceCardData data) {
        setLayout(new BorderLayout());
        setBackground(new Color(183, 219, 174));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        setMaximumSize(new Dimension(800, 180));
        setPreferredSize(new Dimension(800, 180));
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setOpaque(true);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        // --- LEFT SECTION ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(183, 219, 174));

        JLabel nameLabel = new JLabel(data.getServiceName());
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        nameLabel.setForeground(Color.WHITE);
        leftPanel.add(nameLabel);
        leftPanel.add(Box.createVerticalStrut(10));

        addInfo(leftPanel, "Service ID: ", String.valueOf(data.getServiceID()));
        addInfo(leftPanel, "Category: ", data.getCategoryName());
        addInfo(leftPanel, "Location: ", data.getLocation());

        leftPanel.add(Box.createVerticalStrut(10));

        JPanel datePanel = new JPanel(new GridLayout(2, 2, 20, 5));
        datePanel.setBackground(new Color(183, 219, 174));

        datePanel.add(makeBoldLabel("START"));
        datePanel.add(makeBoldLabel("END"));

        datePanel.add(new JLabel("<html><i>Date:</i> " + data.getStartDate() + "<br><i>Time:</i> " + data.getStartTime() + "</html>"));
        datePanel.add(new JLabel("<html><i>Date:</i> " + data.getEndDate() + "<br><i>Time:</i> " + data.getEndTime() + "</html>"));

        leftPanel.add(datePanel);

        add(leftPanel, BorderLayout.CENTER);

        // --- RIGHT SECTION ---
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(183, 219, 174));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JLabel statusLabel = new JLabel(data.getServiceStatus());
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        statusLabel.setForeground(Color.WHITE);
        rightPanel.add(statusLabel);
        rightPanel.add(Box.createVerticalStrut(15));

        JLabel beneficiaryLabel = new JLabel("BENEFICIARIES:");
        beneficiaryLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        beneficiaryLabel.setForeground(Color.WHITE);
        rightPanel.add(beneficiaryLabel);

        List<String> beneficiaries = data.getBeneficiaries();
        if (beneficiaries != null && !beneficiaries.isEmpty()) {
            int count = 1;
            for (String b : beneficiaries) {
                JLabel bLabel = new JLabel(count++ + ". " + b);
                bLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
                bLabel.setForeground(Color.WHITE);
                rightPanel.add(bLabel);
            }
        } else {
            JLabel noneLabel = new JLabel("No beneficiaries");
            noneLabel.setFont(new Font("SansSerif", Font.ITALIC, 13));
            noneLabel.setForeground(Color.WHITE);
            rightPanel.add(noneLabel);
        }

        add(rightPanel, BorderLayout.EAST);
    }

    private void addInfo(JPanel panel, String label, String value) {
        JLabel info = new JLabel(label + value);
        info.setFont(new Font("SansSerif", Font.PLAIN, 13));
        info.setForeground(Color.WHITE);
        panel.add(info);
    }

    private JLabel makeBoldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(Color.WHITE);
        return label;
    }
}
