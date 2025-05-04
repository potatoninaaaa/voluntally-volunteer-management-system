package admin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminCategoryListView extends JFrame {
    private JTable categoryTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton backButton;

    public AdminCategoryListView() {
        setTitle("VolunTally – Categories");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel top = new JPanel(new BorderLayout(10,10));
        top.setBorder(BorderFactory.createEmptyBorder(10,10,0,10));
        top.add(new JLabel("Search: "), BorderLayout.WEST);
        searchField = new JTextField();
        top.add(searchField, BorderLayout.CENTER);
        backButton = new JButton("Back");
        top.add(backButton, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // Table
        String[] cols = {"Category ID", "Name", "Description"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        categoryTable = new JTable(tableModel);
        categoryTable.setRowHeight(30);
        categoryTable.getTableHeader().setReorderingAllowed(false);

        add(new JScrollPane(categoryTable), BorderLayout.CENTER);
    }

    public JTable getCategoryTable()       { return categoryTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JTextField getSearchField()      { return searchField; }
    public JButton getBackButton()          { return backButton; }

    public void setCategoryData(java.util.List<Object[]> rows) {
        tableModel.setRowCount(0);
        rows.forEach(tableModel::addRow);
    }
}