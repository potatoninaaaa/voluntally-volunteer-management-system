package coordinator.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class CoordinatorCompletionReportView extends JFrame {
    public JTextField serviceIDField, coordinatorIDField, serviceNameField, categoryNameField;
    public JComboBox<String> statusComboBox;
    public JTextField endDateField, endTimeField;
    public JTextArea feedbackArea;
    public JButton addReportButton, goBackButton;

    public CoordinatorCompletionReportView() {
        setTitle("Completion Report");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel logoLabel = new JLabel();
        logoLabel.setText("<html><span style='color:#225F3C;'>Volun</span><span style='color:#F7C948;'>Tally</span></html>");
        logoLabel.setFont(new Font("SansSerif", Font.BOLD, 36));
        logoLabel.setBounds(40, 20, 300, 40);
        add(logoLabel);

        JLabel tagline = new JLabel("Every hand counts");
        tagline.setFont(new Font("SansSerif", Font.BOLD, 16));
        tagline.setForeground(new Color(34, 97, 60));
        tagline.setBounds(40, 60, 300, 30);
        add(tagline);

        JLabel titleLabel = new JLabel("Completion Report");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setBounds(350, 100, 300, 30);
        add(titleLabel);

        // Labels & Fields
        addLabel("ServiceID", 250, 150);
        serviceIDField = addTextField(250, 175, false);

        addLabel("CoordinatorID", 480, 150);
        coordinatorIDField = addTextField(480, 175, false);

        addLabel("Service Name", 250, 220);
        serviceNameField = addTextField(250, 245, false);

        addLabel("CategoryName", 480, 220);
        categoryNameField = addTextField(480, 245, false);

        addLabel("Service Status", 250, 290);

        String[] statuses = { "Pending", "Active", "Completed", "Cancelled" };
        statusComboBox = new JComboBox<>(statuses);
        statusComboBox.setBounds(250, 315, 200, 30);
        add(statusComboBox);

        addLabel("End Date", 480, 290);
        endDateField = addTextField(480, 315, true);
        endDateField.setText("YYYY-MM-DD");

        addLabel("End Time", 680, 290);
        endTimeField = addTextField(680, 315, true);
        endTimeField.setText("HH:MM:SS");

        // Feedback
        feedbackArea = new JTextArea("Feedback (maximum of 30 words)");
        feedbackArea.setForeground(Color.GRAY);
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        feedbackArea.setEditable(true);
        feedbackArea.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (feedbackArea.getText().equals("Feedback (maximum of 30 words)")) {
                    feedbackArea.setText("");
                    feedbackArea.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (feedbackArea.getText().isEmpty()) {
                    feedbackArea.setText("Feedback (maximum of 30 words)");
                    feedbackArea.setForeground(Color.GRAY);
                }
            }
        });
        JScrollPane scroll = new JScrollPane(feedbackArea);
        scroll.setBounds(250, 370, 400, 100);
        add(scroll);

        // Buttons
        addReportButton = new JButton("Add Report");
        addReportButton.setBackground(new Color(60, 120, 80));
        addReportButton.setForeground(Color.WHITE);
        addReportButton.setBounds(670, 390, 150, 40);
        add(addReportButton);

        goBackButton = new JButton("Go Back");
        goBackButton.setBackground(new Color(185, 50, 50));
        goBackButton.setForeground(Color.WHITE);
        goBackButton.setBounds(670, 440, 150, 40);
        add(goBackButton);

        setVisible(true);
    }

    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 200, 20);
        label.setFont(new Font("SansSerif", Font.PLAIN, 14));
        add(label);
    }

    private JTextField addTextField(int x, int y, boolean editable) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 200, 30);
        field.setEditable(editable);
        add(field);
        return field;
    }
}
