package admin.view;

import javax.swing.*;
import java.awt.*;

public class AdminCreateBeneficiaryView extends JFrame {
    private JTextField nameField;
    private JTextField typeField;
    private JButton addButton;
    private JButton backButton;

    public AdminCreateBeneficiaryView() {
        setTitle("Create Beneficiary");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JLabel title = new JLabel("<html><span style='font-size:88pt; font-weight:bold; color:#3d6635;'>Volun</span><span style='font-size:88pt; font-weight:bold; color:#f4c842;'>Tally</span></html>");
        title.setBounds(40, 10, 900, 115);
        add(title);

        JLabel slogan = new JLabel("<html><i>Every hand counts</i></html>");
        slogan.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 22));
        slogan.setForeground(new Color(61, 102, 53));
        slogan.setBounds(55, 100, 500, 35);
        add(slogan);

        ImageIcon icon = new ImageIcon(getClass().getResource("/images/hand_logo.png"));
        Image scaledImage = icon.getImage().getScaledInstance(400, 400, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(scaledImage));
        logo.setBounds(60, 130, 400, 400);
        add(logo);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(500, 130, 400, 300);
        formPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        JLabel formTitle = new JLabel("Add New Beneficiary");
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        formTitle.setForeground(new Color(61, 102, 53));
        formTitle.setHorizontalAlignment(JLabel.CENTER);
        formPanel.add(formTitle, gbc);

        gbc.gridy = 1;
        nameField = new JTextField();
        nameField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        nameField.setBorder(BorderFactory.createTitledBorder("Beneficiary Name"));
        formPanel.add(nameField, gbc);

        gbc.gridy = 2;
        typeField = new JTextField();
        typeField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        typeField.setBorder(BorderFactory.createTitledBorder("Type"));
        formPanel.add(typeField, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 3;

        addButton = new JButton("Add Beneficiary");
        addButton.setBackground(new Color(61, 102, 53));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        addButton.setPreferredSize(new Dimension(250, 75));
        formPanel.add(addButton, gbc);

        gbc.gridx = 1;
        backButton = new JButton("Go Back");
        backButton.setBackground(new Color(186, 46, 46));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        backButton.setPreferredSize(new Dimension(250, 75));
        formPanel.add(backButton, gbc);

        add(formPanel);
    }

    public String getBeneficiaryName() {
        return nameField.getText().trim();
    }

    public String getBeneficiaryType() {
        return typeField.getText().trim();
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public void clearFields() {
        nameField.setText("");
        typeField.setText("");
    }
}