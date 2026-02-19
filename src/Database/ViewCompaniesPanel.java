package Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewCompaniesPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JButton btnDelete, btnUpdate, btnRefresh;

    public ViewCompaniesPanel() {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        JLabel title = new JLabel("Manage Companies", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.setColumnIdentifiers(new String[]{
                "ID", "Name", "Min CGPA", "Branch",
                "Package", "Location", "Email"
        });

        table.setBackground(new Color(44,44,44));
        table.setForeground(Color.WHITE);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(30,144,255));

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);

        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnRefresh = new JButton("Refresh");

        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);

        loadCompanies();

        btnDelete.addActionListener(e -> deleteCompany());
        btnUpdate.addActionListener(e -> updateCompany());
        btnRefresh.addActionListener(e -> loadCompanies());
    }

    private void loadCompanies() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM companies";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("min_cgpa"),
                        rs.getString("branch"),
                        rs.getDouble("package"),
                        rs.getString("location"),
                        rs.getString("email")
                });
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void deleteCompany() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a company first!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this company?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION)
            return;

        int id = (int) model.getValueAt(selectedRow, 0);

        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM companies WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Company Deleted Successfully!");
            loadCompanies();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void updateCompany() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a company first!");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);

        JTextField txtName = new JTextField(model.getValueAt(selectedRow, 1).toString());
        JTextField txtMinCgpa = new JTextField(model.getValueAt(selectedRow, 2).toString());
        JTextField txtBranch = new JTextField(model.getValueAt(selectedRow, 3).toString());
        JTextField txtPackage = new JTextField(model.getValueAt(selectedRow, 4).toString());
        JTextField txtLocation = new JTextField(model.getValueAt(selectedRow, 5).toString());
        JTextField txtEmail = new JTextField(model.getValueAt(selectedRow, 6).toString());

        JPanel panel = new JPanel(new GridLayout(6,2,10,10));

        panel.add(new JLabel("Company Name:"));
        panel.add(txtName);

        panel.add(new JLabel("Minimum CGPA:"));
        panel.add(txtMinCgpa);

        panel.add(new JLabel("Branch:"));
        panel.add(txtBranch);

        panel.add(new JLabel("Package:"));
        panel.add(txtPackage);

        panel.add(new JLabel("Location:"));
        panel.add(txtLocation);

        panel.add(new JLabel("Email:"));
        panel.add(txtEmail);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Update Company",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                Connection con = DBConnection.getConnection();

                String query = "UPDATE companies SET name=?, min_cgpa=?, branch=?, package=?, location=?, email=? WHERE id=?";

                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, txtName.getText());
                ps.setDouble(2, Double.parseDouble(txtMinCgpa.getText()));
                ps.setString(3, txtBranch.getText());
                ps.setDouble(4, Double.parseDouble(txtPackage.getText()));
                ps.setString(5, txtLocation.getText());
                ps.setString(6, txtEmail.getText());
                ps.setInt(7, id);

                ps.executeUpdate();
                con.close();

                JOptionPane.showMessageDialog(this, "Company Updated Successfully!");
                loadCompanies();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid Data!");
            }
        }
    }
}
