package Database;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class SmartSelectionPanel extends JPanel {

    private JTextField studentSearchField, companySearchField;
    private JTable studentTable, companyTable;
    private DefaultTableModel studentModel, companyModel;
    private JButton btnCheckSelect;

    private int selectedStudentId = -1;
    private double selectedStudentCgpa = 0;
    private int selectedCompanyId = -1;
    private double selectedCompanyMinCgpa = 0;

    public SmartSelectionPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(240, 242, 245));

        // ===== TITLE =====
        JLabel title = new JLabel("SMART SELECTION PANEL", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(33, 37, 43));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));
        add(title, BorderLayout.NORTH);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createEmptyBorder(10,30,20,30));
        wrapper.setBackground(new Color(240, 242, 245));

        JPanel centerPanel = new JPanel(new GridLayout(1,2,20,0));
        centerPanel.setBackground(new Color(240, 242, 245));

        // ================= STUDENT CARD =================
        JPanel studentPanel = createCardPanel("Students");
        studentSearchField = new JTextField();
        studentSearchField.setPreferredSize(new Dimension(100,30));

        studentModel = new DefaultTableModel(
                new String[]{"ID","Name","CGPA","Branch"},0);
        studentTable = new JTable(studentModel);
        styleTable(studentTable);

        addTopSection(studentPanel, studentSearchField);
        studentPanel.add(new JScrollPane(studentTable), BorderLayout.CENTER);

        centerPanel.add(studentPanel);

        // ================= COMPANY CARD =================
        JPanel companyPanel = createCardPanel("Companies");
        companySearchField = new JTextField();
        companySearchField.setPreferredSize(new Dimension(100,30));

        companyModel = new DefaultTableModel(
                new String[]{"ID","Name","Min CGPA"},0);
        companyTable = new JTable(companyModel);
        styleTable(companyTable);

        addTopSection(companyPanel, companySearchField);
        companyPanel.add(new JScrollPane(companyTable), BorderLayout.CENTER);

        centerPanel.add(companyPanel);

        wrapper.add(centerPanel, BorderLayout.CENTER);
        add(wrapper, BorderLayout.CENTER);

        // ================= BUTTON =================
        btnCheckSelect = new JButton("CHECK & SELECT");
        btnCheckSelect.setBackground(new Color(0,120,215));
        btnCheckSelect.setForeground(Color.WHITE);
        btnCheckSelect.setFocusPainted(false);
        btnCheckSelect.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCheckSelect.setPreferredSize(new Dimension(220,45));

        btnCheckSelect.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCheckSelect.setBackground(new Color(0,100,190));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCheckSelect.setBackground(new Color(0,120,215));
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 242, 245));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10,0,20,0));
        bottomPanel.add(btnCheckSelect);

        add(bottomPanel, BorderLayout.SOUTH);

        // Load Data
        loadStudents("");
        loadCompanies("");

        addLiveSearch();
        addRowSelectionListeners();
        btnCheckSelect.addActionListener(e -> checkAndSelect());
    }

    // ===== Create Card Panel =====
    private JPanel createCardPanel(String titleText) {
        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220),1),
                BorderFactory.createEmptyBorder(15,15,15,15)
        ));

        JLabel label = new JLabel(titleText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        panel.add(label, BorderLayout.NORTH);

        return panel;
    }

    // ===== Add Search Field Under Title =====
    private void addTopSection(JPanel panel, JTextField searchField) {
        JPanel topPanel = new JPanel(new BorderLayout(5,5));
        topPanel.setBackground(Color.WHITE);
        topPanel.add(searchField, BorderLayout.SOUTH);
        panel.add(topPanel, BorderLayout.NORTH);
    }

    // ===== Style Tables =====
    private void styleTable(JTable table) {

        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        table.getTableHeader().setBackground(new Color(33,37,43));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        table.setSelectionBackground(new Color(0,120,215));
        table.setSelectionForeground(Color.WHITE);
    }

    // ================= LOAD STUDENTS =================
    private void loadStudents(String keyword) {
        studentModel.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM students WHERE id LIKE ? OR name LIKE ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                studentModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("cgpa"),
                        rs.getString("branch")
                });
            }
            con.close();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,"Error loading students");
        }
    }

    // ================= LOAD COMPANIES =================
    private void loadCompanies(String keyword) {
        companyModel.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM companies WHERE name LIKE ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                companyModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("min_cgpa")
                });
            }
            con.close();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,"Error loading companies");
        }
    }

    // ================= LIVE SEARCH =================
    private void addLiveSearch() {

        studentSearchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { loadStudents(studentSearchField.getText()); }
            public void removeUpdate(DocumentEvent e) { loadStudents(studentSearchField.getText()); }
            public void changedUpdate(DocumentEvent e) {}
        });

        companySearchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { loadCompanies(companySearchField.getText()); }
            public void removeUpdate(DocumentEvent e) { loadCompanies(companySearchField.getText()); }
            public void changedUpdate(DocumentEvent e) {}
        });
    }

    // ================= ROW SELECTION =================
    private void addRowSelectionListeners() {

        studentTable.getSelectionModel().addListSelectionListener(e -> {
            int row = studentTable.getSelectedRow();
            if(row != -1) {
                selectedStudentId = (int) studentModel.getValueAt(row,0);
                selectedStudentCgpa = (double) studentModel.getValueAt(row,2);
            }
        });

        companyTable.getSelectionModel().addListSelectionListener(e -> {
            int row = companyTable.getSelectedRow();
            if(row != -1) {
                selectedCompanyId = (int) companyModel.getValueAt(row,0);
                selectedCompanyMinCgpa = (double) companyModel.getValueAt(row,2);
            }
        });
    }

    // ================= CHECK & INSERT =================
    private void checkAndSelect() {

        if(selectedStudentId == -1 || selectedCompanyId == -1) {
            JOptionPane.showMessageDialog(this,"Please select both Student and Company");
            return;
        }

        if(selectedStudentCgpa >= selectedCompanyMinCgpa) {

            try {
                Connection con = DBConnection.getConnection();
                String query = "INSERT INTO selection (student_id, company_id, status) VALUES (?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, selectedStudentId);
                ps.setInt(2, selectedCompanyId);
                ps.setString(3, "Selected");
                ps.executeUpdate();
                con.close();

                JOptionPane.showMessageDialog(this,"Student Selected Successfully!");

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this,"Already Selected or Error");
            }

        } else {
            JOptionPane.showMessageDialog(this,"Student Not Eligible (Low CGPA)");
        }
    }
}
