package volunteer.view;

import volunteer.controller.VolunteerDashboardController;
import volunteer.controller.VolunteerServicesController;
import volunteer.model.Services;
import volunteer.model.Volunteer;
import volunteer.model.Beneficiary;
import volunteer.interfaces.Volunteers;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class VolunteerDashboardView extends JFrame {
    private final Volunteers servicesOpportunities;
    private VolunteerDashboardController controller;

    private JPanel servicePanel;
    private JButton btnServices, btnManage, btnProfile;
    private List<JButton> volunteerButtons = new ArrayList<>();
    private List<Services> serviceList = new ArrayList<>();
    private List<Services> displayedServices = new ArrayList<>();
    private JComboBox<String> sortCombo;

    public VolunteerDashboardView(Volunteers servicesOpportunities) throws RemoteException {
        this.servicesOpportunities = servicesOpportunities;

        setTitle("VolunTally");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initNavBar();
        initMainContentPanel();
        displayServices();
        setVisible(true);
    }

    private void initNavBar() {
        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(87, 120, 82));
        navBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(87, 120, 82));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        JLabel title = new JLabel(
                "<html><span style='color:white;'>Volun</span><span style='color:#FFD700;'>Tally</span></html>");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        JLabel slogan = new JLabel("Every hand counts");
        slogan.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        slogan.setForeground(Color.WHITE);
        branding.add(title);
        branding.add(slogan);
        navBar.add(branding, BorderLayout.WEST);

        JPanel navButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        navButtons.setBackground(new Color(87, 120, 82));
        btnServices = new JButton("Services");
        btnManage = new JButton("Manage");
        btnProfile = new JButton("Profile");
        for (JButton btn : new JButton[] { btnServices, btnManage, btnProfile }) {
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setForeground(Color.WHITE);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    btn.setForeground(new Color(255, 215, 0));
                }

                public void mouseExited(MouseEvent e) {
                    btn.setForeground(Color.WHITE);
                }
            });
        }
        btnServices.setForeground(new Color(255, 215, 0));
        navButtons.add(btnServices);
        navButtons.add(btnManage);
        navButtons.add(btnProfile);
        navBar.add(navButtons, BorderLayout.EAST);

        add(navBar, BorderLayout.NORTH);
    }

    private void initMainContentPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        JPanel toolsPanel = new JPanel(new BorderLayout());
        toolsPanel.setBackground(Color.WHITE);
        toolsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setBackground(Color.WHITE);
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JTextField searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JButton searchButton = new JButton("Go");
        searchButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        searchButton.setBackground(new Color(87, 120, 82));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            private void update() {
                String keyword = searchField.getText().trim().toLowerCase();
                List<Services> filtered = serviceList.stream()
                        .filter(s -> s.getServiceName().toLowerCase().contains(keyword))
                        .collect(Collectors.toList());
                try {
                    renderServiceCards(filtered);
                } catch (RemoteException ex) {
                    ex.printStackTrace();
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                update();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                update();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                update();
            }
        });

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        sortPanel.setBackground(Color.WHITE);
        JLabel sortLabel = new JLabel("Sort by");
        sortLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sortCombo = new JComboBox<>(new String[] { "Ascending", "Descending" });
        sortCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sortCombo.addActionListener(e -> {
            boolean asc = "Ascending".equals(sortCombo.getSelectedItem());
            serviceList.sort((a, b) -> asc
                    ? a.getServiceName().compareToIgnoreCase(b.getServiceName())
                    : b.getServiceName().compareToIgnoreCase(a.getServiceName()));
            try {
                renderServiceCards(serviceList);
            } catch (RemoteException ex) {
                ex.printStackTrace();
            }
        });
        sortPanel.add(sortLabel);
        sortPanel.add(sortCombo);

        toolsPanel.add(searchPanel, BorderLayout.WEST);
        toolsPanel.add(sortPanel, BorderLayout.EAST);

        servicePanel = new JPanel();
        servicePanel.setLayout(new BoxLayout(servicePanel, BoxLayout.Y_AXIS));
        servicePanel.setBackground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(servicePanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(toolsPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }

    private void displayServices() throws RemoteException {
        serviceList = servicesOpportunities.getAllServices();
        volunteerButtons.clear();
        renderServiceCards(serviceList);
    }

    public void renderServiceCards(List<Services> services) throws RemoteException {
        servicePanel.removeAll();
        volunteerButtons.clear();

        // Filter out cancelled and completed services
        displayedServices = new ArrayList<>();
        for (Services service : services) {
            if (!"Cancelled".equalsIgnoreCase(service.getServiceStatus()) &&
                    !"Completed".equalsIgnoreCase(service.getServiceStatus())) {
                displayedServices.add(service);
            }
        }

        if (displayedServices.isEmpty()) {
            JLabel noServicesLabel = new JLabel("No available service opportunities at the moment.");
            noServicesLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            noServicesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            servicePanel.add(noServicesLabel);
        } else {
            boolean first = true;
            for (Services service : displayedServices) {
                if (!first) {
                    servicePanel.add(Box.createVerticalStrut(10));
                }
                first = false;
                JPanel card = new JPanel(new BorderLayout());
                card.setBackground(new Color(161, 200, 143));
                card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
                card.setMaximumSize(new Dimension(800, 110));
                card.setAlignmentX(Component.CENTER_ALIGNMENT);
                card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                JPanel textPanel = new JPanel();
                textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
                textPanel.setBackground(new Color(161, 200, 143));

                JLabel name = new JLabel(service.getServiceName());
                name.setFont(new Font("Segoe UI", Font.BOLD, 16));
                JLabel category = new JLabel("Category: " + service.getCategoryName());
                JLabel location = new JLabel("Location: " + service.getLocation());
                int count = servicesOpportunities.getAllBeneficiaries(service.getServiceID()).size();
                JLabel beneficiaries = new JLabel("Beneficiaries: " + count);

                // Add status label with appropriate color
                JLabel statusLabel = new JLabel("Status: " + service.getServiceStatus());
                statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
                Color statusColor = "Ongoing".equalsIgnoreCase(service.getServiceStatus()) ? new Color(0, 128, 0) : // Green
                                                                                                                    // for
                                                                                                                    // ongoing
                        new Color(255, 140, 0); // Orange for upcoming
                statusLabel.setForeground(statusColor);

                for (JLabel lbl : new JLabel[] { category, location, beneficiaries }) {
                    lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                }

                textPanel.add(name);
                textPanel.add(Box.createVerticalStrut(5));
                textPanel.add(category);
                textPanel.add(location);
                textPanel.add(beneficiaries);
                textPanel.add(statusLabel);

                JButton volunteerBtn = new RoundedButton("Volunteer");
                volunteerBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
                volunteerBtn.setBackground(Color.WHITE);
                volunteerBtn.setForeground(Color.BLACK);
                volunteerBtn.setFocusPainted(false);
                volunteerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                volunteerBtn.addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) {
                        volunteerBtn.setForeground(new Color(87, 120, 82));
                    }

                    public void mouseExited(MouseEvent e) {
                        volunteerBtn.setForeground(Color.BLACK);
                    }
                });

                card.add(textPanel, BorderLayout.CENTER);
                card.add(volunteerBtn, BorderLayout.EAST);
                volunteerButtons.add(volunteerBtn);

                // Add mouse listener to the entire card
                card.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        try {
                            List<Beneficiary> beneficiaries = servicesOpportunities
                                    .getAllBeneficiaries(service.getServiceID());
                            new VolunteerServicesController(VolunteerDashboardView.this, controller.getClientModel(),
                                    controller.getServerIP(), service, beneficiaries, controller.getCurrentVolunteer());
                        } catch (RemoteException ex) {
                            ex.printStackTrace();
                        }
                    }
                });

                // Add mouse listeners to all child components
                addMouseListenerToAll(card);

                servicePanel.add(card);
            }
        }

        servicePanel.revalidate();
        servicePanel.repaint();
    }

    private void addMouseListenerToAll(Container container) {
        for (Component comp : container.getComponents()) {
            comp.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    try {
                        int idx = volunteerButtons.indexOf(comp);
                        if (idx >= 0 && idx < displayedServices.size()) {
                            Services service = displayedServices.get(idx);
                            List<Beneficiary> beneficiaries = servicesOpportunities
                                    .getAllBeneficiaries(service.getServiceID());
                            new VolunteerServicesController(VolunteerDashboardView.this, controller.getClientModel(),
                                    controller.getServerIP(), service, beneficiaries, controller.getCurrentVolunteer());
                        }
                    } catch (RemoteException ex) {
                        ex.printStackTrace();
                    }
                }
            });
            if (comp instanceof Container) {
                addMouseListenerToAll((Container) comp);
            }
        }
    }

    public class RoundedButton extends JButton {
        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setPreferredSize(new Dimension(160, 45));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255, 219, 77));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            g2.setColor(getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() + fm.getAscent()) / 2 - 3;
            g2.drawString(getText(), x, y);
            g2.dispose();
        }

        @Override
        public void paintBorder(Graphics g) {
        }
    }

    // Getters for Controller
    public JButton getBtnServices() {
        return btnServices;
    }

    public JButton getBtnManage() {
        return btnManage;
    }

    public JButton getBtnProfile() {
        return btnProfile;
    }

    public List<JButton> getVolunteerButtons() {
        return volunteerButtons;
    }

    public List<Services> getServiceList() {
        return serviceList;
    }

    public JComboBox<String> getSortCombo() {
        return sortCombo;
    }

    public void setController(VolunteerDashboardController controller) {
        this.controller = controller;
    }

    public void setServiceList(List<Services> services) {
        this.serviceList = services;
    }
}