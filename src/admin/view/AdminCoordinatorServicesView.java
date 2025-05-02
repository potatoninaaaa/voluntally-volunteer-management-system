package admin.view;

import admin.model.Service;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminCoordinatorServicesView extends JFrame {
    private JTable servicesTable;
    private JButton backButton;

    public AdminCoordinatorServicesView(String coordinatorName) {
        setTitle("VolunTally - Services for " + coordinatorName);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel headerLabel = new JLabel("Services Managed by " + coordinatorName);
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        mainPanel.add(headerLabel, BorderLayout.NORTH);

        String[] columns = {"Service ID", "Service Name", "Category ID", "Location",
                "Start Date", "End Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        servicesTable = new JTable(model);
        servicesTable.setRowHeight(30);
        servicesTable.setFont(new Font("SansSerif", Font.PLAIN, 12));
        servicesTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(servicesTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        backButton = new JButton("Back to Coordinators");
        backButton.setBackground(new Color(63, 94, 56));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(backButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    public void loadServices(List<Service> services) {  // Use java.util.List
        DefaultTableModel model = (DefaultTableModel) servicesTable.getModel();
        model.setRowCount(0);

        for (Service service : services) {
            Object[] row = {
                    service.getServiceID(),
                    service.getServiceName(),
                    service.getCategoryID(),
                    service.getLocation(),
                    service.getStartDate(),
                    service.getEndDate(),
                    service.getServiceStatus()
            };
            model.addRow(row);
        }
    }

    public JButton getBackButton() { return backButton; }
}