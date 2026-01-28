package com.kodnest.Product_Management;

import javax.swing.*;
import java.awt.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class CustomerLoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public CustomerLoginFrame() {

        setTitle("Admin Login");
        setSize(750, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());
        
        
        // ================= LEFT PANEL =================
        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(300, 400));
        leftPanel.setBackground(new Color(0, 172, 193));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel appTitle = new JLabel("Welcome");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        appTitle.setForeground(Color.WHITE);
        appTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel appSub = new JLabel("To Our Shop");
        appSub.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        appSub.setForeground(Color.WHITE);
        appSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel iconLabel = new JLabel();
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/user.png")
            		);
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            iconLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            // ignore if image not found
        }
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalStrut(50));
        leftPanel.add(appTitle);
        leftPanel.add(appSub);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(iconLabel);
        
        

        // ================= RIGHT PANEL =================
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setLayout(null);

        JLabel loginTitle = new JLabel("Admin Login");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        loginTitle.setBounds(60, 40, 200, 30);

        usernameField = new JTextField();
        usernameField.setBounds(60, 100, 300, 30);
        usernameField.setBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)
        );
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setToolTipText("Username");

        passwordField = new JPasswordField();
        passwordField.setBounds(60, 150, 300, 30);
        passwordField.setBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)
        );
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setToolTipText("Password");

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(60, 210, 120, 35);
        loginBtn.setBackground(new Color(0, 172, 193));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(240, 210, 120, 35);
        exitBtn.setBackground(Color.WHITE);
        exitBtn.setForeground(new Color(0, 172, 193));
        exitBtn.setBorder(
                BorderFactory.createLineBorder(new Color(0, 172, 193))
        );
        exitBtn.setFocusPainted(false);
        exitBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        exitBtn.addActionListener(e -> {
            new ShopLoginUI();   // go back to main screen
            dispose();           // close current login frame
        });
        loginBtn.addActionListener(e -> login());

        rightPanel.add(loginTitle);
        rightPanel.add(usernameField);
        rightPanel.add(passwordField);
        rightPanel.add(loginBtn);
        rightPanel.add(exitBtn);
        
        

        // ================= ADD TO FRAME =================
        getContentPane().add(leftPanel, BorderLayout.WEST);
        getContentPane().add(rightPanel, BorderLayout.CENTER);

        
        
        setVisible(true);
    }

    // ================= YOUR ORIGINAL LOGIN LOGIC =================
    private void login() {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        SessionFactory factory = null;
        Session session = null;

        try {
            factory = new Configuration()
                    .configure()
                    .buildSessionFactory();

            session = factory.openSession();
            Transaction transaction = session.beginTransaction();

            Query<Role> query = session.createQuery(
                    "from Role where username = :uname and password = :pwd",
                    Role.class
            );
            query.setParameter("uname", username);
            query.setParameter("pwd", password);

            Role user = query.uniqueResult();
            transaction.commit();

            if (user == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            } else if (user.getRole() == role1.ADMIN) {
                JOptionPane.showMessageDialog(
                        this,
                        "Admin Login Successful",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                // 👉 open admin dashboard
                new ManageUserFrame();  // open manage user screen
                dispose(); 				// close login screen
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Access Denied",
                        "Not Allowed",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Something went wrong",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            if (session != null) session.close();
            if (factory != null) factory.close();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CustomerLoginFrame::new);
    }
}
