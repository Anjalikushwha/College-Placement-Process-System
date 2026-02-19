package Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


public class ViewStudentsPanel extends JPanel {
	
	private TableRowSorter<DefaultTableModel> sorter;
	private JTextField txtSearch;
	private JComboBox<String> cmbBranch;
	private JButton btnSortCGPA;


    JTable table;
    DefaultTableModel model;
    JButton btnDelete, btnUpdate, btnRefresh;

    public ViewStudentsPanel() {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);
        
     // ================= TOP FILTER PANEL =================
        JPanel topPanel = new JPanel();

        txtSearch = new JTextField(15);
        topPanel.add(new JLabel("Search:"));
        topPanel.add(txtSearch);

        cmbBranch = new JComboBox<>();
        cmbBranch.addItem("All");
        cmbBranch.addItem("CSE");
        cmbBranch.addItem("IT");
        cmbBranch.addItem("ECE");
        cmbBranch.addItem("ME");

        topPanel.add(new JLabel("Branch:"));
        topPanel.add(cmbBranch);

        btnSortCGPA = new JButton("Sort by CGPA");
        topPanel.add(btnSortCGPA);

        
        // ====================================================//


        JLabel title = new JLabel("Manage Students", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
     // ===== NORTH CONTAINER =====
        JPanel northContainer = new JPanel();
        northContainer.setLayout(new BorderLayout());
        northContainer.setBackground(Color.BLACK);

        // Add title + filter panel
        northContainer.add(title, BorderLayout.NORTH);
        northContainer.add(topPanel, BorderLayout.SOUTH);

        // Add container to main panel
        add(northContainer, BorderLayout.NORTH);
        // ============================


        model = new DefaultTableModel();
        table = new JTable(model);
        
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);


        model.setColumnIdentifiers(new String[]{
                "ID", "Name", "Branch", "CGPA", "Email", "Phone"
        });

        table.setBackground(new Color(44,44,44));
        table.setForeground(Color.WHITE);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(30,144,255));

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);

        btnDelete = new JButton("Delete");
        btnUpdate = new JButton("Update");
        btnRefresh = new JButton("Refresh");

        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);

        loadStudents();

        btnDelete.addActionListener(e -> deleteStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnRefresh.addActionListener(e -> refreshTable());
        
     // Live Search
        txtSearch.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                applyFilters();
            }
        });

        // Branch Filter
        cmbBranch.addActionListener(e -> applyFilters());

        // Sort CGPA Button
        btnSortCGPA.addActionListener(e -> {
            sorter.toggleSortOrder(3); // CGPA column index
        });

    }

    private void loadStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("branch"),
                        rs.getDouble("cgpa"),
                        rs.getString("email"),
                        rs.getString("phone")
                });
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void refreshTable() {
        model.setRowCount(0);
        loadStudents();
    }

    private void deleteStudent() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a student first!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);

        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");
            refreshTable();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }


    private void updateStudent() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a student first!");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);
        String currentName = model.getValueAt(selectedRow, 1).toString();
        String currentBranch = model.getValueAt(selectedRow, 2).toString();
        String currentCGPA = model.getValueAt(selectedRow, 3).toString();
        String currentEmail = model.getValueAt(selectedRow, 4).toString();
        String currentPhone = model.getValueAt(selectedRow, 5).toString();

        // Create input fields pre-filled
        JTextField txtName = new JTextField(currentName);
        JTextField txtBranch = new JTextField(currentBranch);
        JTextField txtCGPA = new JTextField(currentCGPA);
        JTextField txtEmail = new JTextField(currentEmail);
        JTextField txtPhone = new JTextField(currentPhone);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(new JLabel("Name:"));
        panel.add(txtName);
        panel.add(new JLabel("Branch:"));
        panel.add(txtBranch);
        panel.add(new JLabel("CGPA:"));
        panel.add(txtCGPA);
        panel.add(new JLabel("Email:"));
        panel.add(txtEmail);
        panel.add(new JLabel("Phone:"));
        panel.add(txtPhone);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Update Student",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                Connection con = DBConnection.getConnection();
                String query = "UPDATE students SET name=?, branch=?, cgpa=?, email=?, phone=? WHERE id=?";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, txtName.getText());
                ps.setString(2, txtBranch.getText());
                ps.setDouble(3, Double.parseDouble(txtCGPA.getText()));
                ps.setString(4, txtEmail.getText());
                ps.setString(5, txtPhone.getText());
                ps.setInt(6, id);

                ps.executeUpdate();
                con.close();

                JOptionPane.showMessageDialog(this, "Student Updated Successfully!");
                refreshTable();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid Data!");
            }
        }
    }
    
    private void applyFilters() {

        String searchText = txtSearch.getText().toLowerCase();
        String selectedBranch = cmbBranch.getSelectedItem().toString();

        RowFilter<DefaultTableModel, Object> rf = new RowFilter<>() {
            public boolean include(Entry<? extends DefaultTableModel, ? extends Object> entry) {

                String name = entry.getStringValue(1).toLowerCase();
                String branch = entry.getStringValue(2);

                boolean matchesSearch = name.contains(searchText);
                boolean matchesBranch = selectedBranch.equals("All") || branch.equals(selectedBranch);

                return matchesSearch && matchesBranch;
            }
        };

        sorter.setRowFilter(rf);
    }

}