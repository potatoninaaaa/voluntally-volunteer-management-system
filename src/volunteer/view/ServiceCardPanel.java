package volunteer.view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import volunteer.model.ServiceCardData;
import volunteer.model.Services;
import volunteer.model.Beneficiary;
import java.util.ArrayList;

public class ServiceCardPanel extends JPanel {
    private ServiceCardData data;

    public ServiceCardPanel(ServiceCardData data) {
        this.data = data;
        setLayout(new BorderLayout());
        setBackground(new Color(183, 219, 174));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setOpaque(true);

        // Create a wrapper panel that will handle all mouse events
        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setBackground(new Color(183, 219, 174));
        wrapperPanel.setOpaque(true);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new GridLayout(1, 2, 20, 0));
        contentPanel.setBackground(new Color(183, 219, 174));
        contentPanel.setOpaque(false);

        // LEFT SECTION
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(183, 219, 174));
        leftPanel.setOpaque(false);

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
        rightPanel.setOpaque(false);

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
        wrapperPanel.add(contentPanel, BorderLayout.CENTER);
        add(wrapperPanel, BorderLayout.CENTER);

        // Add mouse listener to the wrapper panel
        wrapperPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                handleClick();
            }
        });

        // Add mouse listeners to all child components
        addMouseListenerToAll(wrapperPanel);
    }

    private void addMouseListenerToAll(Container container) {
        for (Component comp : container.getComponents()) {
            comp.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    handleClick();
                }
            });
            if (comp instanceof Container) {
                addMouseListenerToAll((Container) comp);
            }
        }
    }

    private void handleClick() {
        // Convert ServiceCardData to Services object
        Services service = new Services(
                data.getServiceID(),
                data.getServiceName(),
                data.getCategoryName(),
                data.getLocation(),
                data.getStartDate(),
                data.getStartTime(),
                data.getEndDate(),
                data.getEndTime(),
                data.getServiceStatus()
        );

        // Create a list of beneficiaries
        List<Beneficiary> beneficiaries = new ArrayList<>();
        for (String beneficiaryName : data.getBeneficiaries()) {
            beneficiaries.add(new Beneficiary(beneficiaryName, "Organization")); // Using "Organization" as default type
        }

        // Open the VolunteerServicesView
        SwingUtilities.invokeLater(() -> {
            JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(ServiceCardPanel.this);
            new VolunteerServicesView(parent, service, beneficiaries).setVisible(true);
        });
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
