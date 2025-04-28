package volunteer.view;
import volunteer.controller.VolunteerDashboardController;
import volunteer.model.Services;
import volunteer.model.VolunteersImpl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public class VolunteerDashboardView extends JFrame {
    private JPanel servicePanel;
    private VolunteersImpl servicesOpportunities = new VolunteersImpl();
    private JButton btnServices, btnManage, btnProfile;
    private List<JButton> volunteerButtons = new ArrayList<>();
    private List<Services> serviceList = new ArrayList<>();
    private JComboBox<String> sortCombo;
    private VolunteerDashboardController controller;

    public VolunteerDashboardView() throws RemoteException {
        setTitle("VolunTally");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(87, 120, 82));
        navBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel branding = new JPanel();
        branding.setBackground(new Color(87, 120, 82));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("<html><span style='color:white;'>Volun</span><span style='color:#FFD700;'>Tally</span></html>");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(new Color(255, 215, 0));

        JLabel slogan = new JLabel("Every hand counts");
        slogan.setFont(new Font("SansSerif", Font.PLAIN, 12));
        slogan.setForeground(Color.WHITE);

        branding.add(title);
        branding.add(slogan);
        navBar.add(branding, BorderLayout.WEST);

        JPanel navButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        navButtons.setBackground(new Color(87, 120, 82));

        btnServices = new JButton("Services");
        btnManage = new JButton("Manage");
        btnProfile = new JButton("Profile");

        // Shared button style
        for (JButton btn : new JButton[]{btnServices, btnManage, btnProfile}) {
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFont(new Font("SansSerif", Font.BOLD, 14));
            btn.setForeground(Color.WHITE);
        }

        btnServices.setForeground(new Color(255, 215, 0));

        navButtons.add(btnServices);
        navButtons.add(btnManage);
        navButtons.add(btnProfile);
        navBar.add(navButtons, BorderLayout.EAST);

        JPanel topToolsPanel = new JPanel(new BorderLayout());
        topToolsPanel.setBackground(Color.WHITE);

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        sortPanel.setBackground(Color.WHITE);
        JLabel sortLabel = new JLabel("Sort by ");
        sortLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sortCombo = new JComboBox<>(new String[]{"Ascending", "Descending"});
        sortCombo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sortPanel.add(sortLabel);
        sortPanel.add(sortCombo);

        sortCombo.addActionListener(e -> {
            String selected = (String) sortCombo.getSelectedItem();
            if (selected != null) {
                if (selected.equals("Ascending")) {
                    serviceList.sort((s1, s2) -> s1.getServiceName().compareToIgnoreCase(s2.getServiceName()));
                } else if (selected.equals("Descending")) {
                    serviceList.sort((s1, s2) -> s2.getServiceName().compareToIgnoreCase(s1.getServiceName()));
                }
                try {
                    displaySortedServices();
                    if (controller != null) {
                        controller.rebindVolunteerButtons();
                    }
                } catch (RemoteException ex) {
                    ex.printStackTrace();
                }
            }
        });

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        searchPanel.setBackground(Color.WHITE);
        JLabel searchLabel = new JLabel("Search: ");
        searchLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JTextField searchField = new JTextField(20);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JButton searchButton = new JButton("Go");
        searchButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        searchButton.setBackground(new Color(87, 120, 82));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);

        searchButton.addActionListener(e -> {
            String keyword = searchField.getText().trim().toLowerCase();
            List<Services> filtered = serviceList.stream()
                    .filter(s -> s.getServiceName().toLowerCase().contains(keyword))
//                    .filter(s -> s.getCategoryName().toLowerCase().contains(keyword))
//                    .filter(s -> s.getLocation().toLowerCase().contains(keyword))
                    .toList();
            try {
                displayFilteredServices(filtered);
                if (controller != null) {
                    controller.rebindVolunteerButtons();
                }
            } catch (RemoteException ex) {
                ex.printStackTrace();
            }
        });

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        topToolsPanel.add(searchPanel, BorderLayout.CENTER);
        topToolsPanel.add(sortPanel, BorderLayout.EAST);

        JPanel northContainer = new JPanel();
        northContainer.setLayout(new BorderLayout());
        northContainer.add(navBar, BorderLayout.NORTH);
        northContainer.add(topToolsPanel, BorderLayout.SOUTH);

        add(northContainer, BorderLayout.NORTH);

        servicePanel = new JPanel();
        servicePanel.setLayout(new BoxLayout(servicePanel, BoxLayout.Y_AXIS));
        servicePanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(servicePanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        displayServices();
        setVisible(true);
    }

    private void displayServices() throws RemoteException {
        servicePanel.removeAll();
        volunteerButtons.clear();
        serviceList.clear();

        List<Services> services = servicesOpportunities.getAllServices();
        serviceList.addAll(services);

        for (Services service : services) {
            if ("Cancelled".equalsIgnoreCase(service.getServiceStatus())) {
                continue; // Skip this service if it is cancelled
            }

            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(new Color(161, 200, 143));
            card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
            card.setMaximumSize(new Dimension(800, 110));
            card.setAlignmentX(Component.CENTER_ALIGNMENT);

            JPanel textArea = new JPanel();
            textArea.setLayout(new BoxLayout(textArea, BoxLayout.Y_AXIS));
            textArea.setBackground(new Color(161, 200, 143));

            JLabel name = new JLabel(service.getServiceName());
            name.setFont(new Font("SansSerif", Font.BOLD, 16));

            JLabel category = new JLabel("Category: " + service.getCategoryName());
            JLabel location = new JLabel("Location: " + service.getLocation());
            int beneficiaryCount = servicesOpportunities.getAllBeneficiaries(service.getServiceID()).size();
            JLabel beneficiaries = new JLabel("Beneficiaries: " + beneficiaryCount);

            for (JLabel label : new JLabel[]{category, location, beneficiaries}) {
                label.setFont(new Font("SansSerif", Font.PLAIN, 13));
            }

            textArea.add(name);
            textArea.add(category);
            textArea.add(location);
            textArea.add(beneficiaries);

            RoundedButton volunteerBtn = new RoundedButton("Volunteer");
            volunteerBtn.setBackground(new Color(255, 219, 77));
            volunteerBtn.setForeground(Color.BLACK);
            volunteerBtn.setFocusPainted(false);
            volunteerBtn.setFont(new Font("SansSerif", Font.BOLD, 13));

            volunteerBtn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    volunteerBtn.setForeground(new Color(255, 255, 200));
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    volunteerBtn.setForeground(Color.WHITE);
                }
            });
            volunteerBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent evt) {
                    volunteerBtn.setForeground(new Color(255, 255, 200)); // Example hover color
                    volunteerBtn.repaint();
                }
                @Override
                public void mouseExited(MouseEvent evt) {
                    volunteerBtn.setForeground(Color.BLACK);
                    volunteerBtn.repaint();
                }
            });

            volunteerButtons.add(volunteerBtn);

            card.add(textArea, BorderLayout.WEST);
            card.add(volunteerBtn, BorderLayout.EAST);

            servicePanel.add(card);
            servicePanel.add(Box.createVerticalStrut(15));
        }

        servicePanel.revalidate();
        servicePanel.repaint();
    }

    public class RoundedButton extends JButton {
        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 16));
            setPreferredSize(new Dimension(160, 50));
        }

        @Override
        protected void paintComponent(Graphics g) {
            // Enable anti-aliasing for a smoother look
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            // Draw the rounded rectangle background using fixed color (yellow in this example)
            g2.setColor(new Color(255, 219, 77)); // Yellow background
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            // Draw the button's text using the current foreground color
            g2.setColor(getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int stringWidth = fm.stringWidth(getText());
            int stringHeight = fm.getAscent();
            int x = (getWidth() - stringWidth) / 2;
            int y = (getHeight() + stringHeight) / 2 - 3;
            g2.drawString(getText(), x, y);
            g2.dispose();
        }

        @Override
        public void paintBorder(Graphics g) {
            // No border
        }

        @Override
        public boolean isContentAreaFilled() {
            return false;
        }
    }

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

    public void displaySortedServices() throws RemoteException {
        servicePanel.removeAll();
        volunteerButtons.clear();

        for (Services service : serviceList) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(new Color(161, 200, 143));
            card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
            card.setMaximumSize(new Dimension(800, 110));
            card.setAlignmentX(Component.CENTER_ALIGNMENT);

            JPanel textArea = new JPanel();
            textArea.setLayout(new BoxLayout(textArea, BoxLayout.Y_AXIS));
            textArea.setBackground(new Color(161, 200, 143));

            JLabel name = new JLabel(service.getServiceName());
            name.setFont(new Font("SansSerif", Font.BOLD, 16));

            JLabel category = new JLabel("Category: " + service.getCategoryName());
            JLabel location = new JLabel("Location: " + service.getLocation());
            int beneficiaryCount = servicesOpportunities.getAllBeneficiaries(service.getServiceID()).size();
            JLabel beneficiaries = new JLabel("Beneficiaries: " + beneficiaryCount);

            for (JLabel label : new JLabel[]{category, location, beneficiaries}) {
                label.setFont(new Font("SansSerif", Font.PLAIN, 13));
            }

            textArea.add(name);
            textArea.add(category);
            textArea.add(location);
            textArea.add(beneficiaries);

            RoundedButton volunteerBtn = new RoundedButton("Volunteer");
            volunteerBtn.setBackground(new Color(255, 219, 77));
            volunteerBtn.setForeground(Color.BLACK);
            volunteerBtn.setFocusPainted(false);
            volunteerBtn.setFont(new Font("SansSerif", Font.BOLD, 13));

            volunteerBtn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    volunteerBtn.setForeground(new Color(255, 255, 200));
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    volunteerBtn.setForeground(Color.BLACK);
                }
            });

            volunteerButtons.add(volunteerBtn);

            card.add(textArea, BorderLayout.WEST);
            card.add(volunteerBtn, BorderLayout.EAST);

            servicePanel.add(card);
            servicePanel.add(Box.createVerticalStrut(15));
        }
        servicePanel.revalidate();
        servicePanel.repaint();
    }

    private void displayFilteredServices(List<Services> filteredServices) throws RemoteException {
        servicePanel.removeAll();
        volunteerButtons.clear();

        for (Services service : filteredServices) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(new Color(161, 200, 143));
            card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
            card.setMaximumSize(new Dimension(800, 110));
            card.setAlignmentX(Component.CENTER_ALIGNMENT);

            JPanel textArea = new JPanel();
            textArea.setLayout(new BoxLayout(textArea, BoxLayout.Y_AXIS));
            textArea.setBackground(new Color(161, 200, 143));

            JLabel name = new JLabel(service.getServiceName());
            name.setFont(new Font("SansSerif", Font.BOLD, 16));

            JLabel category = new JLabel("Category: " + service.getCategoryName());
            JLabel location = new JLabel("Location: " + service.getLocation());
            int beneficiaryCount = servicesOpportunities.getAllBeneficiaries(service.getServiceID()).size();
            JLabel beneficiaries = new JLabel("Beneficiaries: " + beneficiaryCount);

            for (JLabel label : new JLabel[]{category, location, beneficiaries}) {
                label.setFont(new Font("SansSerif", Font.PLAIN, 13));
            }

            textArea.add(name);
            textArea.add(category);
            textArea.add(location);
            textArea.add(beneficiaries);

            RoundedButton volunteerBtn = new RoundedButton("Volunteer");
            volunteerBtn.setBackground(new Color(255, 219, 77));
            volunteerBtn.setForeground(Color.BLACK);
            volunteerBtn.setFocusPainted(false);
            volunteerBtn.setFont(new Font("SansSerif", Font.BOLD, 13));

            volunteerBtn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    volunteerBtn.setForeground(new Color(255, 255, 200));
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    volunteerBtn.setForeground(Color.BLACK);
                }
            });

            volunteerButtons.add(volunteerBtn);

            card.add(textArea, BorderLayout.WEST);
            card.add(volunteerBtn, BorderLayout.EAST);

            servicePanel.add(card);
            servicePanel.add(Box.createVerticalStrut(15));
        }

        servicePanel.revalidate();
        servicePanel.repaint();
    }

    public void setController(VolunteerDashboardController controller) {
        this.controller = controller;
    }
}
