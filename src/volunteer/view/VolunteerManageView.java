package volunteer.view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import volunteer.model.ServiceCardData;

import java.awt.event.ActionListener;

public class VolunteerManageView extends JFrame {
    private JPanel serviceListPanel;

    // Add references for buttons you want to make clickable
    private JButton servicesButton;
    private JButton profileButton;

    public VolunteerManageView() {
        setTitle("VolunTally");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // NAV BAR
        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(87, 120, 82));
        navBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(87, 120, 82));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("<html><span style='color:white;'>Volun</span><span style='color:#FFD700;'>Tally</span></html>");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        branding.add(title);

        JLabel slogan = new JLabel("Every hand counts");
        slogan.setFont(new Font("SansSerif", Font.PLAIN, 12));
        slogan.setForeground(Color.WHITE);
        branding.add(slogan);

        navBar.add(branding, BorderLayout.WEST);

        JPanel navButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        navButtons.setBackground(new Color(87, 120, 82));

        servicesButton = new JButton("Services");
        profileButton = new JButton("Profile");
        JButton manageButton = new JButton("Manage");

        for (JButton btn : new JButton[]{servicesButton, manageButton, profileButton}) {
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFont(new Font("SansSerif", Font.BOLD, 14));
            btn.setForeground(btn.getText().equals("Manage") ? new Color(255, 215, 0) : Color.WHITE);
            navButtons.add(btn);
        }

        navBar.add(navButtons, BorderLayout.EAST);
        add(navBar, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel titleLbl = new JLabel("Volunteered Services:");
        titleLbl.setFont(new Font("SansSerif", Font.PLAIN, 16));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.add(titleLbl, BorderLayout.WEST);

        JLabel sortLabel = new JLabel("Sort per category ▼");
        sortLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        topBar.add(sortLabel, BorderLayout.EAST);

        mainPanel.add(topBar, BorderLayout.NORTH);

        serviceListPanel = new JPanel();
        serviceListPanel.setLayout(new BoxLayout(serviceListPanel, BoxLayout.Y_AXIS));
        serviceListPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(serviceListPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(scrollPane, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }

    public void setServiceCards(List<ServiceCardData> services) {
        serviceListPanel.removeAll();
        for (ServiceCardData service : services) {
            serviceListPanel.add(new ServiceCardPanel(service));
            serviceListPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }
        serviceListPanel.revalidate();
        serviceListPanel.repaint();
    }

    public void addServicesButtonListener(ActionListener listener) {
        servicesButton.addActionListener(listener);
    }

    public void addProfileButtonListener(ActionListener listener) {
        profileButton.addActionListener(listener);
    }
}

