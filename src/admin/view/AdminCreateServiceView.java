package admin.view;

import javax.swing.*;
import java.awt.*;
import javax.swing.SpinnerDateModel;

public class AdminCreateServiceView extends JDialog {
    private JTextField nameField;
    private JTextField locationField;
    private JComboBox<String> categoryCombo;
    private JSpinner startDateSpinner, endDateSpinner;
    private JButton submitBtn, cancelBtn;

    public AdminCreateServiceView(JFrame parent) {
        super(parent, "Create New Service", true);
        setSize(500, 400);

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        formPanel.add(new JLabel("Service Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Category:"));
        categoryCombo = new JComboBox<>();
        formPanel.add(categoryCombo);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        submitBtn = new JButton("Create");
        cancelBtn = new JButton("Cancel");
        buttonPanel.add(submitBtn);
        buttonPanel.add(cancelBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        startDateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor startEditor = new JSpinner.DateEditor(startDateSpinner, "yyyy-MM-dd");
        startDateSpinner.setEditor(startEditor);

        endDateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor endEditor = new JSpinner.DateEditor(endDateSpinner, "yyyy-MM-dd");
        endDateSpinner.setEditor(endEditor);
    }

    // Getters for controller
    public JButton getSubmitBtn() {
        return submitBtn;
    }
    public JButton getCancelBtn() {
        return cancelBtn;
    }
    public String getServiceName() {
        return nameField.getText().trim();
    }
    public JComboBox<String> getCategoryComboBox() {
        return categoryCombo;
    }
    public String getSelectedCategory() {
        return (String) categoryCombo.getSelectedItem();
    }
    public Point getLocation() {
        return locationField.getLocation();
    }
    public java.util.Date getStartDate() {
        return (java.util.Date) startDateSpinner.getValue();
    }
    public java.util.Date getEndDate() {
        return (java.util.Date) endDateSpinner.getValue();
    }
}