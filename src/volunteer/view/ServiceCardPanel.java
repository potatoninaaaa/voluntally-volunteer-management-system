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
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setOpaque(true);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new GridLayout(1, 2, 20, 0));
        contentPanel.setBackground(new Color(183, 219, 174));

        // LEFT SECTION
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(183, 219, 174));

        JLabel nameLabel = new JLabel(data.getServiceName());
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(nameLabel);
        leftPanel.add(Box.createVerticalStrut(10));

        addInfo(leftPanel, "Service ID: ", String.valueOf(data.getServiceID()));
        addInfo(leftPanel, "Category: ", data.getCategoryName());
        addInfo(leftPanel, "Location: ", data.getLocation());
        leftPanel.add(Box.createVerticalStrut(10));

        leftPanel.add(makeBoldLabel("START: " + data.getStartDate() + " - " + data.getStartTime()));
        leftPanel.add(makeBoldLabel("END:   " + data.getEndDate() + " - " + data.getEndTime()));

        contentPanel.add(leftPanel);

        // RIGHT SECTION
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(183, 219, 174));

        JLabel statusLabel = new JLabel("Status: " + data.getServiceStatus());
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        statusLabel.setForeground(Color.BLACK);
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        rightPanel.add(statusLabel);
        rightPanel.add(Box.createVerticalStrut(10));

        JLabel beneficiariesTitle = new JLabel("Beneficiaries:");
        beneficiariesTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
        beneficiariesTitle.setForeground(Color.BLACK);
        rightPanel.add(beneficiariesTitle);

        List<String> beneficiaries = data.getBeneficiaries();
        int count = 1;
        for (String b : beneficiaries) {
            JLabel bLabel = new JLabel(count++ + ". " + b);
            bLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
            bLabel.setForeground(Color.BLACK);
            rightPanel.add(bLabel);
        }

        contentPanel.add(rightPanel);
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addInfo(JPanel panel, String label, String value) {
        JLabel info = new JLabel(label + value);
        info.setFont(new Font("SansSerif", Font.PLAIN, 13));
        info.setForeground(Color.BLACK);
        info.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(info);
    }

    private JLabel makeBoldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(Color.BLACK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
}
