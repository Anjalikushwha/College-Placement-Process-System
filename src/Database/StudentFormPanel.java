package Database;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentFormPanel extends JPanel {

    private JTextField txtName, txtBranch, txtCGPA, txtEmail, txtPhone;
    private JButton btnAdd, btnClear;

    public StudentFormPanel() {

        setLayout(new GridBagLayout());
        setBackground(new Color(45, 45, 45)); 

        JPanel card = new JPanel();
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(500, 450));
        card.setBackground(new Color(70, 70, 70));
        card.setBorder(BorderFactory.createLineBorder(new Color(0, 123, 255), 2));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Add Student");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        String[] labels = {"Name", "Branch", "CGPA", "Email", "Phone"};
        JTextField[] fields = new JTextField[5];

        for (int i = 0; i < labels.length; i++) {

            gbc.gridx = 0;
            gbc.gridy = i + 1;

            JLabel lbl = new JLabel(labels[i]);
            lbl.setForeground(Color.LIGHT_GRAY);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            card.add(lbl, gbc);

            gbc.gridx = 1;

            fields[i] = new JTextField(15);
            fields[i].setBackground(new Color(90, 90, 90));
            fields[i].setForeground(Color.WHITE);
            fields[i].setCaretColor(Color.WHITE);
            fields[i].setBorder(BorderFactory.createLineBorder(new Color(0, 123, 255)));
            fields[i].setFont(new Font("Segoe UI", Font.PLAIN, 14));

            card.add(fields[i], gbc);
        }

        txtName = fields[0];
        txtBranch = fields[1];
        txtCGPA = fields[2];
        txtEmail = fields[3];
        txtPhone = fields[4];

        btnAdd = new JButton("Add Student");
        btnAdd.setBackground(new Color(0, 123, 255));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFocusPainted(false);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnClear = new JButton("Clear");
        btnClear.setBackground(new Color(220, 53, 69));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFocusPainted(false);
        btnClear.setFont(new Font("Segoe UI", Font.BOLD, 14));

        gbc.gridx = 0;
        gbc.gridy = 6;
        card.add(btnAdd, gbc);

        gbc.gridx = 1;
        card.add(btnClear, gbc);

        add(card);

        btnAdd.addActionListener(e -> addStudent());

        btnClear.addActionListener(e -> {
            txtName.setText("");
            txtBranch.setText("");
            txtCGPA.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
        });
    }

    private void addStudent() {

        try {
            String name = txtName.getText();
            String branch = txtBranch.getText();
            double cgpa = Double.parseDouble(txtCGPA.getText());
            String email = txtEmail.getText();
            String phone = txtPhone.getText();

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name, branch, cgpa, email, phone) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, branch);
            ps.setDouble(3, cgpa);
            ps.setString(4, email);
            ps.setString(5, phone);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Added Successfully!");

            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
