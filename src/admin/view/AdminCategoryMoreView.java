package admin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminCategoryMoreView extends JFrame {
    private JTable serviceTable;
    private DefaultTableModel tableModel;
    private JButton backButton;

    public AdminCategoryMoreView(String categoryName) {
        setTitle("Services in “" + categoryName + "”");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        backButton = new JButton("Back");
        add(backButton, BorderLayout.NORTH);

        String[] cols = {"Service ID", "Service Name", "Location", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        serviceTable = new JTable(tableModel);
        serviceTable.setRowHeight(30);
        add(new JScrollPane(serviceTable), BorderLayout.CENTER);
    }

    public JButton getBackButton()        { return backButton; }
    public DefaultTableModel getModel()   { return tableModel; }

    public void setServiceData(java.util.List<Object[]> rows) {
        tableModel.setRowCount(0);
        rows.forEach(tableModel::addRow);
    }
}