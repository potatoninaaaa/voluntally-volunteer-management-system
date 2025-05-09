package admin.view;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class AdminViewCompletionReportView extends JFrame {
    private final JTextField reportIDField   = createField(false);
    private final JTextField serviceIDField  = createField(false);
    private final JTextField coordinatorIDField = createField(false);
    private final JTextField serviceNameField   = createField(false);
    private final JTextField categoryField      = createField(false);
    private final JComboBox<String> statusComboBox =
            new JComboBox<>(new String[]{"Pending","Active","Completed","Cancelled"});
    private final JTextField endDateField    = createField(false);
    private final JTextField endTimeField    = createField(false);
    private final JTextArea feedbackArea     = new JTextArea();
    private final JButton goBackButton       = new JButton("Go Back");

    public AdminViewCompletionReportView() {
        super("Completion Report");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        // prepare status combo
        statusComboBox.setEnabled(false);
        statusComboBox.setFont(new Font("SansSerif", Font.PLAIN, 16));
        statusComboBox.setBorder(new LineBorder(new Color(34,97,60),2,true));

        // prepare feedback area
        feedbackArea.setEditable(false);
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        feedbackArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
        feedbackArea.setForeground(new Color(34,97,60));
        feedbackArea.setBorder(new LineBorder(new Color(34,97,60),2,true));

        // ---- Form panel ----
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12,12,12,12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // Title (spanning all 3 columns)
        JLabel title = new JLabel("Completion Report");
        title.setFont(new Font("SansSerif", Font.BOLD, 32));
        title.setForeground(new Color(34,97,60));
        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=3;
        form.add(title, gbc);

        gbc.gridwidth = 1; // back to single columns

        // Row 1: Report ID | Service ID | Coordinator ID
        gbc.gridy=1;
        form.add(labeled("Report ID:", reportIDField),   gbcAt(0,gbc));
        form.add(labeled("Service ID:", serviceIDField), gbcAt(1,gbc));
        form.add(labeled("Coordinator ID:", coordinatorIDField), gbcAt(2,gbc));

        // Row 2: Service Name | Category | Status
        gbc.gridy=2;
        form.add(labeled("Service Name:", serviceNameField), gbcAt(0,gbc));
        form.add(labeled("Category:",      categoryField),   gbcAt(1,gbc));
        form.add(labeled("Status:",        statusComboBox),  gbcAt(2,gbc));

        // Row 3: End Date | End Time | (empty)
        gbc.gridy=3;
        form.add(labeled("End Date:", endDateField),  gbcAt(0,gbc));
        form.add(labeled("End Time:", endTimeField),  gbcAt(1,gbc));
        form.add(Box.createGlue(),                    gbcAt(2,gbc));

        // Row 4: Feedback label (spanning all 3)
        gbc.gridy=4; gbc.gridx=0; gbc.gridwidth=3;
        JLabel fbLabel = new JLabel("Feedback:");
        fbLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        fbLabel.setForeground(new Color(34,97,60));
        form.add(fbLabel, gbc);

        // Row 5: Feedback area (spanning all 3, and expands)
        gbc.gridy=5;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;
        JScrollPane fbScroll = new JScrollPane(feedbackArea);
        form.add(fbScroll, gbc);

        add(form, BorderLayout.CENTER);

        // ---- Button at bottom ----
        goBackButton.setBackground(new Color(185,50,50));
        goBackButton.setForeground(Color.WHITE);
        goBackButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        goBackButton.setPreferredSize(new Dimension(120,40));
        goBackButton.setFocusPainted(false);
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(goBackButton);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // helper to create a vertical panel with label above the component
    private JComponent labeled(String text, JComponent comp) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));
        lbl.setForeground(new Color(34,97,60));
        p.add(lbl);
        p.add(Box.createVerticalStrut(4));
        p.add(comp);
        return p;
    }

    private GridBagConstraints gbcAt(int gridx, GridBagConstraints base) {
        GridBagConstraints c = (GridBagConstraints)base.clone();
        c.gridx = gridx;
        return c;
    }

    private static JTextField createField(boolean editable) {
        JTextField f = new JTextField();
        f.setEditable(editable);
        f.setFont(new Font("SansSerif", Font.PLAIN, 16));
        f.setBorder(new LineBorder(new Color(34,97,60), 2, true));
        return f;
    }

    // getters...
    public JTextField getReportIDField()       { return reportIDField; }
    public JTextField getServiceIDField()      { return serviceIDField; }
    public JTextField getCoordinatorIDField()  { return coordinatorIDField; }
    public JTextField getServiceNameField()    { return serviceNameField; }
    public JTextField getCategoryIDField()     { return categoryField; }
    public JComboBox<String> getStatusComboBox(){ return statusComboBox; }
    public JTextField getEndDateField()        { return endDateField; }
    public JTextField getEndTimeField()        { return endTimeField; }
    public JTextArea getFeedbackArea()         { return feedbackArea; }
    public JButton getGoBackButton()           { return goBackButton; }
}