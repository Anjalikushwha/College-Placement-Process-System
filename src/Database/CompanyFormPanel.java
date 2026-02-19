package Database;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class CompanyFormPanel extends JPanel {

    private JTextField txtName, txtMinCgpa, txtBranch,
            txtPackage, txtLocation, txtEmail;

    private JButton btnSave;

    
    private final Color DARK_BG = new Color(35, 35, 35);
    private final Color CARD_BG = new Color(55, 55, 55);
    private final Color BLUE = new Color(0, 120, 215);

    public CompanyFormPanel() {

        setLayout(new GridBagLayout());
        setBackground(DARK_BG);

        // ===== Card Panel =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_BG);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLUE, 2),   // Blue Outer Border
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        ));

        add(formPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Title =====
        JLabel title = new JLabel("Add Company", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(title, gbc);

        gbc.gridwidth = 1;

        // ===== Fields =====
        txtName = new JTextField(15);
        txtMinCgpa = new JTextField(15);
        txtBranch = new JTextField(15);
        txtPackage = new JTextField(15);
        txtLocation = new JTextField(15);
        txtEmail = new JTextField(15);

        styleField(txtName);
        styleField(txtMinCgpa);
        styleField(txtBranch);
        styleField(txtPackage);
        styleField(txtLocation);
        styleField(txtEmail);

        addField(formPanel, "Company Name:", txtName, 1, gbc);
        addField(formPanel, "Minimum CGPA:", txtMinCgpa, 2, gbc);
        addField(formPanel, "Branch:", txtBranch, 3, gbc);
        addField(formPanel, "Package (LPA):", txtPackage, 4, gbc);
        addField(formPanel, "Location:", txtLocation, 5, gbc);
        addField(formPanel, "Email:", txtEmail, 6, gbc);

        // ===== Blue Button =====
        btnSave = new JButton("Save Company");
        btnSave.setBackground(BLUE);
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSave.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        formPanel.add(btnSave, gbc);

        btnSave.addActionListener(e -> saveCompany());
    }

    // ===== Add Label + Field =====
    private void addField(JPanel panel, String labelText, JTextField field, int y, GridBagConstraints gbc) {

        gbc.gridx = 0;
        gbc.gridy = y;

        JLabel label = new JLabel(labelText);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        panel.add(label, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    // ===== Style TextField =====
    private void styleField(JTextField field) {
        field.setBackground(new Color(70, 70, 70));  // Grey background
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createLineBorder(BLUE, 1)); // Blue Border
    }

    // ===== Save Company =====
    private void saveCompany() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO companies (name, min_cgpa, branch, package, location, email) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, txtName.getText());
            ps.setDouble(2, Double.parseDouble(txtMinCgpa.getText()));
            ps.setString(3, txtBranch.getText());
            ps.setDouble(4, Double.parseDouble(txtPackage.getText()));
            ps.setString(5, txtLocation.getText());
            ps.setString(6, txtEmail.getText());

            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Company Added Successfully!");

            txtName.setText("");
            txtMinCgpa.setText("");
            txtBranch.setText("");
            txtPackage.setText("");
            txtLocation.setText("");
            txtEmail.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
