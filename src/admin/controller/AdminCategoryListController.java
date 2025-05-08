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
        this.serverIP = serverIP;
        this.view = new AdminCategoryListView();

        sorter = new TableRowSorter<>(view.getTableModel());
        view.getCategoryTable().setRowSorter(sorter);

        loadCategories();
        initListeners();
    }

    private void loadCategories() {
        try {
            List<Category> cats = clientModel.getAdminStub().getCategories();
            List<Object[]> rows = cats.stream()
                    .map(c -> new Object[] { c.getCategoryID(),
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
        view.getServicesButton().addActionListener(e -> {
            view.dispose();
            new AdminDashboardController(clientModel, serverIP);
        });
        view.getVolunteersButton().addActionListener(e -> {
            view.dispose();
            new AdminVolunteersController(clientModel, serverIP);
        });
        view.getCoordinatorsButton().addActionListener(e -> {
            view.dispose();
            new AdminCoordinatorsController(clientModel, serverIP);
        });
        view.getCategoryButton().addActionListener(e -> {
            view.dispose();
            new AdminCategoryListController(clientModel, serverIP);
        });
        view.getReportButton().addActionListener(e -> {
            view.dispose();
            new AdminCompletionReportController(clientModel, serverIP);
        });

        view.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            void update() {
                String txt = view.getSearchField().getText();
                sorter.setRowFilter(
                        txt.trim().isEmpty()
                                ? null
                                : RowFilter.regexFilter("(?i)" + txt));
            }

            public void insertUpdate(DocumentEvent e) {
                update();
            }

            public void removeUpdate(DocumentEvent e) {
                update();
            }

            public void changedUpdate(DocumentEvent e) {
                update();
            }
        });

        view.getCategoryTable().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int viewRow = view.getCategoryTable().getSelectedRow();
                    if (viewRow >= 0) {
                        int modelRow = view.getCategoryTable()
                                .convertRowIndexToModel(viewRow);
                        int categoryID = (int) view.getTableModel()
                                .getValueAt(modelRow, 0);
                        view.dispose();
                        new AdminCategoryMoreController(
                                clientModel, serverIP, categoryID);
                    }
                }
            }
        });

        view.setViewDetailsListener(rowIndex -> {
            int modelRow = view.getCategoryTable().convertRowIndexToModel(rowIndex);
            int categoryID = (int) view.getTableModel().getValueAt(modelRow, 0);
            view.dispose();
            new AdminCategoryMoreController(clientModel, serverIP, categoryID);
        });
    }
}
