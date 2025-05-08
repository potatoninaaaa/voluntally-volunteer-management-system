package volunteer.view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import volunteer.model.ServiceCardData;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class VolunteerManageView extends JFrame {
    private JPanel serviceListPanel;
    private JButton servicesButton, profileButton;
    private JComboBox<String> sortCombo;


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

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        sortPanel.setBackground(Color.WHITE);

        JLabel sortLabel = new JLabel("Sort by");
        sortLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        sortCombo = new JComboBox<>(new String[]{"Ascending", "Descending", "Latest", "Oldest"});
        sortCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        sortPanel.add(sortLabel);
        sortPanel.add(sortCombo);

        topBar.add(sortPanel, BorderLayout.EAST);

        serviceListPanel = new JPanel();
        serviceListPanel.setLayout(new BoxLayout(serviceListPanel, BoxLayout.Y_AXIS));
        serviceListPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(serviceListPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setWheelScrollingEnabled(true);
        scrollPane.setFocusable(false);
        serviceListPanel.setFocusable(false);

        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(topBar, BorderLayout.NORTH);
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

    public JButton getProfileButton() {
        return profileButton;
    }

    public JButton getServicesButton() {
        return servicesButton;
    }

    public JComboBox<String> getSortCombo() {
        return sortCombo;
    }

}