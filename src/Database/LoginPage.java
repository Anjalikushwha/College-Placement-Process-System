package Database;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;

    public LoginPage() {

        setTitle("Placement Process Assistant");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);   

        // ===== Main Background =====
        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(new Color(236, 240, 245));

        // ===== Top Header =====
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 37, 43));
        header.setPreferredSize(new Dimension(0, 70));
        header.setLayout(new GridBagLayout());

        JLabel title = new JLabel("Placement Process Assistant");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));

        header.add(title);

        // ===== Center Panel =====
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(236, 240, 245));

        // ===== Login Card =====
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(380, 340));
        card.setBackground(Color.WHITE);
        card.setLayout(null);
        card.setBorder(BorderFactory.createLineBorder(
                new Color(220,220,220),1));

        JLabel lblLogin = new JLabel("Login", JLabel.CENTER);
        lblLogin.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblLogin.setBounds(140, 25, 100, 30);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblUsername.setBounds(60, 90, 100, 20);

        txtUsername = new JTextField();
        txtUsername.setBounds(60, 110, 260, 35);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblPassword.setBounds(60, 160, 100, 20);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(60, 180, 260, 35);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(60, 240, 260, 40);
        btnLogin.setBackground(new Color(0, 123, 255));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnLogin.setBorder(BorderFactory.createEmptyBorder());

        
        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(new Color(0, 105, 217));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(new Color(0, 123, 255));
            }
        });

        card.add(lblLogin);
        card.add(lblUsername);
        card.add(txtUsername);
        card.add(lblPassword);
        card.add(txtPassword);
        card.add(btnLogin);

        centerPanel.add(card);

        background.add(header, BorderLayout.NORTH);
        background.add(centerPanel, BorderLayout.CENTER);

        add(background);

        // ===== Login Action =====
        btnLogin.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {

        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if(username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter username and password");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM admin WHERE username=? AND password=?");

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                dispose();
                new Dashboard();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password");
            }

            rs.close();
            ps.close();
            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new LoginPage();   
    }
}
