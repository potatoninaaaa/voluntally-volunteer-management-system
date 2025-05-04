package admin.controller;

import admin.model.Category;
import admin.view.AdminCategoryListView;
import connection.ClientModel;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.rmi.RemoteException;
import java.util.List;
import java.util.stream.Collectors;

public class AdminCategoryListController {
    private final ClientModel clientModel;
    private final String serverIP;
    private final AdminCategoryListView view;
    private final TableRowSorter<javax.swing.table.DefaultTableModel> sorter;

    public AdminCategoryListController(ClientModel clientModel, String serverIP) {
        this.clientModel = clientModel;
        this.serverIP    = serverIP;
        this.view        = new AdminCategoryListView();

        // set up the sorter
        sorter = new TableRowSorter<>(view.getTableModel());
        view.getCategoryTable().setRowSorter(sorter);

        loadCategories();
        initListeners();
    }

    private void loadCategories() {
        try {
            List<Category> cats = clientModel.getAdminStub().getCategories();
            List<Object[]> rows = cats.stream()
                    .map(c -> new Object[]{ c.getCategoryID(),
                            c.getCategoryName(),
                            c.getDescription() })
                    .collect(Collectors.toList());
            view.setCategoryData(rows);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Failed to load categories:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initListeners() {
        // BACK
        view.getBackButton().addActionListener(e -> {
            view.dispose();
            // reopen dashboard
            new AdminDashboardController(clientModel, serverIP);
        });

        // SEARCH filter
        view.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            void update() {
                String text = view.getSearchField().getText();
                if (text.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
            public void insertUpdate(DocumentEvent e) { update(); }
            public void removeUpdate(DocumentEvent e) { update(); }
            public void changedUpdate(DocumentEvent e) { update(); }
        });

        // DOUBLE-CLICK to open “More” view
        view.getCategoryTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int viewRow = view.getCategoryTable().getSelectedRow();
                    if (viewRow >= 0) {
                        int modelRow = view.getCategoryTable().convertRowIndexToModel(viewRow);
                        int categoryID = (int) view.getTableModel().getValueAt(modelRow, 0);

                        view.dispose();
                        new AdminCategoryMoreController(clientModel, serverIP, categoryID);
                    }
                }
            }
        });
    }
}