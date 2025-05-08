package admin.view;

import admin.model.Service;
import javax.swing.*;
import java.awt.*;

public class AdminServiceDetailsView extends JFrame {
    public AdminServiceDetailsView(Service service) {
        setTitle("VolunTally - Service Details");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(63, 94, 56));
        topPanel.setPreferredSize(new Dimension(900, 70));

        JLabel titleLabel = new JLabel(
                "<html><span style='color:white;'>Volun</span><span style='color:#FFCB05;'>Tally</span></html>");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 0, 0));
        topPanel.add(titleLabel, BorderLayout.WEST);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navPanel.setOpaque(false);
        String[] navs = { "Services", "Volunteers", "Coordinators", "Category", "Completion Report" };
        for (String nav : navs) {
            JLabel navLabel = new JLabel(nav);
            navLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
            navLabel.setForeground(nav.equals("Services") ? new Color(255, 203, 5) : Color.WHITE);
            navPanel.add(navLabel);
        }
        topPanel.add(navPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(new Color(245, 247, 242));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        // Go Back button
        JButton backBtn = new JButton("Go Back");
        backBtn.setBackground(new Color(63, 94, 56));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        backBtn.setFocusPainted(false);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        contentPanel.add(backBtn, gbc);

        // Service Info Card
        JPanel infoCard = new JPanel();
        infoCard.setBackground(new Color(142, 180, 120));
        infoCard.setBorder(BorderFactory.createLineBorder(new Color(142, 180, 120), 16, true));
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));
        infoCard.setPreferredSize(new Dimension(380, 370));
        infoCard.setAlignmentY(Component.TOP_ALIGNMENT);

        JLabel nameLabel = new JLabel(service.getServiceName());
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        nameLabel.setForeground(Color.WHITE);
        infoCard.add(nameLabel);

        JLabel statusLabel = new JLabel(service.getServiceStatus());
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        statusLabel.setForeground(Color.WHITE);
        infoCard.add(statusLabel);

        infoCard.add(Box.createVerticalStrut(10));
        infoCard.add(new JLabel("<html><b>Service ID:</b> " + service.getServiceID() + "</html>"));
        infoCard.add(new JLabel("<html><b>Coordinator ID:</b> " + service.getCoordinatorID() + "</html>"));
        infoCard.add(new JLabel("<html><b>Category:</b> " + service.getCategoryName() + "</html>"));
        infoCard.add(new JLabel("<html><b>Location:</b> " + service.getLocation() + "</html>"));
        infoCard.add(Box.createVerticalStrut(8));
        infoCard.add(new JLabel("<html><b>START</b>"));
        infoCard.add(new JLabel("<html>Date: " + service.getStartDate() + "</html>"));
        infoCard.add(new JLabel("<html>Time: "
                + (service.getStartTime() != null ? service.getStartTime().toString() : "N/A") + "</html>"));
        infoCard.add(new JLabel("<html><b>END</b>"));
        infoCard.add(new JLabel("<html>Date: " + service.getEndDate() + "</html>"));
        infoCard.add(new JLabel("<html>Time: "
                + (service.getEndTime() != null ? service.getEndTime().toString() : "N/A") + "</html>"));
        infoCard.add(Box.createVerticalStrut(8));
        infoCard.add(new JLabel(
                "<html><b>BENEFICIARIES:</b><br>1. Local School<br>2. Youth Center<br>3. Literacy Advocates</html>"));
        infoCard.add(Box.createVerticalStrut(8));
        infoCard.add(new JLabel("<html><b>Volunteers:</b> " + service.getVolunteerCount() + " persons</html>"));

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        contentPanel.add(infoCard, gbc);

        // Actions Panel
        JPanel actionsPanel = new JPanel();
        actionsPanel.setBackground(new Color(245, 247, 242));
        actionsPanel.setLayout(new BoxLayout(actionsPanel, BoxLayout.Y_AXIS));
        actionsPanel.setPreferredSize(new Dimension(320, 370));
        actionsPanel.setAlignmentY(Component.TOP_ALIGNMENT);

        JLabel adminActionsLabel = new JLabel("Admin Actions:");
        adminActionsLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        adminActionsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionsPanel.add(adminActionsLabel);
        actionsPanel.add(Box.createVerticalStrut(16));

        JButton viewVolunteersBtn = new JButton("View Volunteers");
        viewVolunteersBtn.setBackground(new Color(63, 94, 56));
        viewVolunteersBtn.setForeground(Color.WHITE);
        viewVolunteersBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        viewVolunteersBtn.setFocusPainted(false);
        viewVolunteersBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionsPanel.add(viewVolunteersBtn);
        actionsPanel.add(Box.createVerticalStrut(16));

        JButton editBtn = new JButton("Edit Service Details");
        editBtn.setBackground(new Color(255, 203, 5));
        editBtn.setForeground(new Color(63, 94, 56));
        editBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        editBtn.setFocusPainted(false);
        editBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionsPanel.add(editBtn);
        actionsPanel.add(Box.createVerticalStrut(16));

        JButton deleteBtn = new JButton("Delete Volunteering Service");
        deleteBtn.setBackground(new Color(200, 40, 40));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        deleteBtn.setFocusPainted(false);
        deleteBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionsPanel.add(deleteBtn);
        actionsPanel.add(Box.createVerticalStrut(16));

        JButton reportBtn = new JButton("View Completion Report");
        reportBtn.setBackground(new Color(63, 94, 56));
        reportBtn.setForeground(Color.WHITE);
        reportBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        reportBtn.setFocusPainted(false);
        reportBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionsPanel.add(reportBtn);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        contentPanel.add(actionsPanel, gbc);

        add(contentPanel, BorderLayout.CENTER);

        // Button actions (stub)
        viewVolunteersBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "View Volunteers clicked"));
        editBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Edit Service Details clicked"));
        deleteBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Delete Service clicked"));
        reportBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "View Completion Report clicked"));
        backBtn.addActionListener(e -> dispose());
    }
} 