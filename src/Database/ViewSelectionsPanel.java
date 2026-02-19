package Database;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewSelectionsPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    public ViewSelectionsPanel() {

        setLayout(new BorderLayout());
        setOpaque(false);   // Important for gradient

        // ===== Title =====
        JLabel title = new JLabel("SELECTED STUDENTS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(25, 118, 210)); // Blue shade
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));
        add(title, BorderLayout.NORTH);

        // ===== Table Model =====
        model = new DefaultTableModel(
                new String[]{"Student ID","Student Name","Company Name","Package","Status"},0);

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(144, 202, 249));
        table.setSelectionForeground(Color.BLACK);

        // ===== Header Styling =====
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(33, 150, 243));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setOpaque(false);

        // ===== Alternate Row Color =====
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table,
                                                           Object value,
                                                           boolean isSelected,
                                                           boolean hasFocus,
                                                           int row,
                                                           int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    if (row % 2 == 0)
                        c.setBackground(new Color(245, 249, 255));
                    else
                        c.setBackground(Color.WHITE);
                }

                setHorizontalAlignment(JLabel.CENTER);

                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10,20,20,20));
        scrollPane.getViewport().setBackground(Color.WHITE);

        add(scrollPane, BorderLayout.CENTER);

        loadSelections();
    }

    // ===== Gradient Background =====
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();

        Color color1 = new Color(232, 245, 255);
        Color color2 = new Color(255, 255, 255);

        GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, width, height);
    }

    // ===== Load Data from Database =====
    private void loadSelections() {

        model.setRowCount(0);

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT s.id, s.name AS student_name, " +
                    "c.name AS company_name, c.package, sel.status " +
                    "FROM selection sel " +
                    "JOIN students s ON sel.student_id = s.id " +
                    "JOIN companies c ON sel.company_id = c.id";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("student_name"),
                        rs.getString("company_name"),
                        rs.getDouble("package"),
                        rs.getString("status")
                });
            }

            con.close();

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,"Error loading selections");
        }
    }
}
