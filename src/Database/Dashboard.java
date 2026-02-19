package Database;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Dashboard extends JFrame {

    JPanel sidebar, mainPanel;
    CardLayout cardLayout;

    JPanel studentSubMenu, companySubMenu, selectionSubMenu;

    public Dashboard() {

        setTitle("Placement Management System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(33, 37, 43));
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));

        JLabel logo = new JLabel("PLACEMENT");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnDashboard = createMainButton("Dashboard");

        // ===== Student Section =====
        JButton btnStudent = createMainButton("Student");
        studentSubMenu = createSubMenuPanel();

        JButton btnAddStudent = createSubButton("Add Student");
        JButton btnViewStudent = createSubButton("View Students");

        studentSubMenu.add(btnAddStudent);
        studentSubMenu.add(btnViewStudent);

        // ===== Company Section =====
        JButton btnCompany = createMainButton("Company");
        companySubMenu = createSubMenuPanel();

        JButton btnAddCompany = createSubButton("Add Company");
        JButton btnViewCompany = createSubButton("View Companies");

        companySubMenu.add(btnAddCompany);
        companySubMenu.add(btnViewCompany);

        // ===== Selection Section =====
        JButton btnSelection = createMainButton("Selection");
        selectionSubMenu = createSubMenuPanel();

        JButton btnSmartSelection = createSubButton("Smart Selection");
        JButton btnViewSelection = createSubButton("View Selections");

        selectionSubMenu.add(btnSmartSelection);
        selectionSubMenu.add(btnViewSelection);

        
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(btnDashboard);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(btnStudent);
        sidebar.add(studentSubMenu);
        sidebar.add(btnCompany);
        sidebar.add(companySubMenu);
        sidebar.add(btnSelection);
        sidebar.add(selectionSubMenu);

        
        sidebar.add(Box.createVerticalGlue());

        // ===== Logout Button =====
        JButton btnLogout = new JButton("Logout");
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        btnLogout.setBackground(new Color(220, 53, 69));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 13));

        sidebar.add(btnLogout);

        // ===== Main Panel =====
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        JPanel homePanel = createHomePanel();
        StudentFormPanel studentPanel = new StudentFormPanel();
        ViewStudentsPanel viewStudentsPanel = new ViewStudentsPanel();
        CompanyFormPanel companyPanel = new CompanyFormPanel();
        ViewCompaniesPanel viewCompanyPanel = new ViewCompaniesPanel();
        SmartSelectionPanel smartSelectionPanel = new SmartSelectionPanel();
        ViewSelectionsPanel viewSelectionsPanel = new ViewSelectionsPanel();

        mainPanel.add(homePanel, "HOME");
        mainPanel.add(studentPanel, "ADD_STUDENT");
        mainPanel.add(viewStudentsPanel, "VIEW_STUDENT");
        mainPanel.add(companyPanel, "ADD_COMPANY");
        mainPanel.add(viewCompanyPanel, "VIEW_COMPANY");
        mainPanel.add(smartSelectionPanel, "SMART_SELECTION");
        mainPanel.add(viewSelectionsPanel, "VIEW_SELECTION");

        // ===== Actions =====
        btnDashboard.addActionListener(e -> cardLayout.show(mainPanel, "HOME"));

        btnAddStudent.addActionListener(e -> cardLayout.show(mainPanel, "ADD_STUDENT"));
        btnViewStudent.addActionListener(e -> cardLayout.show(mainPanel, "VIEW_STUDENT"));

        btnAddCompany.addActionListener(e -> cardLayout.show(mainPanel, "ADD_COMPANY"));
        btnViewCompany.addActionListener(e -> cardLayout.show(mainPanel, "VIEW_COMPANY"));

        btnSmartSelection.addActionListener(e -> cardLayout.show(mainPanel, "SMART_SELECTION"));
        btnViewSelection.addActionListener(e -> cardLayout.show(mainPanel, "VIEW_SELECTION"));

        // Expand logic
        btnStudent.addActionListener(e -> toggleMenu(studentSubMenu));
        btnCompany.addActionListener(e -> toggleMenu(companySubMenu));
        btnSelection.addActionListener(e -> toggleMenu(selectionSubMenu));

        // Logout Action
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if(confirm == JOptionPane.YES_OPTION){
                System.exit(0);
            }
        });

        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // ===== Toggle Submenu =====
    private void toggleMenu(JPanel menu) {
        menu.setVisible(!menu.isVisible());
        sidebar.revalidate();
    }

    // ===== Main Button Style =====
    private JButton createMainButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        button.setBackground(new Color(52, 58, 64));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return button;
    }

    // ===== Submenu Panel =====
    private JPanel createSubMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(44, 48, 52));
        panel.setVisible(false);
        return panel;
    }

    // ===== Sub Button Style =====
    private JButton createSubButton(String text) {
        JButton button = new JButton("   " + text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        button.setBackground(new Color(44, 48, 52));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return button;
    }

    // ===== Dashboard Cards =====
    private JPanel createHomePanel() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 242, 245));

        JLabel title = new JLabel("Placement Dashboard", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));
        panel.add(title, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new GridLayout(1,4,20,20));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20,40,40,40));
        cardPanel.setBackground(new Color(240, 242, 245));

        int totalStudents = getCount("SELECT COUNT(*) FROM students");
        int totalCompanies = getCount("SELECT COUNT(*) FROM companies");
        int totalSelected = getCount("SELECT COUNT(*) FROM selection");

        int placementPercent = 0;
        if(totalStudents != 0) {
            placementPercent = (totalSelected * 100) / totalStudents;
        }

        cardPanel.add(createCard("Students", String.valueOf(totalStudents)));
        cardPanel.add(createCard("Companies", String.valueOf(totalCompanies)));
        cardPanel.add(createCard("Selected", String.valueOf(totalSelected)));
        cardPanel.add(createCard("Placement %", placementPercent + "%"));

        panel.add(cardPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createCard(String title, String value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220,220,220),1));

        JLabel valueLabel = new JLabel(value, JLabel.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(new Color(0,120,215));

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        card.add(valueLabel, BorderLayout.CENTER);
        card.add(titleLabel, BorderLayout.SOUTH);

        return card;
    }

    private int getCount(String query) {
        int count = 0;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) count = rs.getInt(1);
            rs.close();
            ps.close();
            con.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
