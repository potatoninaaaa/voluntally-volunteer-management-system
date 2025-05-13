package admin.controller;

import admin.model.Category;
import admin.view.AdminCategoryListView;
import connection.ClientModel;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.rmi.RemoteException;
import java.util.List;

public class AdminCategoryListController {
    private final ClientModel clientModel;
    private final String serverIP;
    private final AdminCategoryListView view;
    private final TableRowSorter<DefaultTableModel> sorter;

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
            DefaultTableModel model = view.getTableModel();
            model.setRowCount(0);
            for (Category c : cats) {
                model.addRow(new Object[]{
                        c.getCategoryID(),
                        c.getCategoryName(),
                        c.getDescription(),
                        "View Details"
                });
            }
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Failed to load categories:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initListeners() {
        // Navigation
        view.getServicesButton().addActionListener(e -> switchController(AdminServicesController.class));
        view.getVolunteersButton().addActionListener(e -> switchController(AdminVolunteersController.class));
        view.getCoordinatorsButton().addActionListener(e -> switchController(AdminCoordinatorsController.class));
        view.getCategoryButton().addActionListener(e -> switchController(AdminCategoryListController.class));
        view.getReportButton().addActionListener(e -> switchController(AdminCompletionReportController.class));

        // Search filtering
        view.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            void update() {
                String text = view.getSearchField().getText();
                sorter.setRowFilter(
                        text.trim().isEmpty()
                                ? null
                                : RowFilter.regexFilter("(?i)" + text)
                );
            }
            public void insertUpdate(DocumentEvent e) { update(); }
            public void removeUpdate(DocumentEvent e) { update(); }
            public void changedUpdate(DocumentEvent e) { update(); }
        });

        // Double-click row
        view.getCategoryTable().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openDetailFromSelected();
                }
            }
        });
        // Button in Actions column
        view.setViewDetailsListener(rowIndex -> openDetailFromSelected(rowIndex));

        // Create Category button
        view.getCreateCategoryBtn().addActionListener(e -> {
            view.dispose();
            new AdminCreateCategoryController(clientModel, serverIP);
            loadCategories();
        });
    }

    private void openDetailFromSelected() {
        int viewRow = view.getCategoryTable().getSelectedRow();
        if (viewRow < 0) return;
        openDetailFromSelected(view.getCategoryTable().convertRowIndexToModel(viewRow));
    }
    private void openDetailFromSelected(int modelRow) {
        int categoryID = (int) view.getTableModel().getValueAt(modelRow, 0);
        try {
            // Check if this category has any services assigned
            boolean hasServices = !clientModel.getAdminStub().getServicesByCategory(categoryID).isEmpty();

            if (!hasServices) {
                JOptionPane.showMessageDialog(view,
                        "This category does not have any services assigned yet.",
                        "No Services",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            view.dispose();
            new AdminCategoryMoreController(clientModel, serverIP, categoryID);
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(view,
                    "Failed to check services:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void switchController(Class<?> controllerClass) {
        view.dispose();
        try {
            controllerClass.getConstructor(ClientModel.class, String.class)
                    .newInstance(clientModel, serverIP);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Failed to navigate:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}