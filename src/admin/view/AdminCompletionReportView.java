package admin.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminCompletionReportView extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JButton backButton;

    public AdminCompletionReportView() {
        setTitle("VolunTally – Completion Reports");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Top search/back panel
        JPanel top = new JPanel(new BorderLayout(10,10));
        top.setBorder(BorderFactory.createEmptyBorder(10,10,0,10));
        top.add(new JLabel("Search:"), BorderLayout.WEST);
        searchField = new JTextField();
        top.add(searchField, BorderLayout.CENTER);
        backButton = new JButton("Back");
        top.add(backButton, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // Table setup
        String[] cols = {
                "Report ID", "Service Name", "Coordinator",
                "Status", "End Date", "End Time", "Feedback"
        };
        model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        table.getTableHeader().setReorderingAllowed(false);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    public JTextField getSearchField() { return searchField; }
    public JTable getTable()          { return table; }
    public DefaultTableModel getModel()   { return model; }
    public JButton getBackButton()    { return backButton; }

    /** Bulk load data */
    public void setData(java.util.List<Object[]> rows) {
        model.setRowCount(0);
        rows.forEach(model::addRow);
    }
}
