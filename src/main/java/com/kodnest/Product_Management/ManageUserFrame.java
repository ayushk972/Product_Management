package com.kodnest.Product_Management;

import javax.swing.*;
import java.awt.*;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ManageUserFrame extends JFrame {

    private JTextField idField, usernameField, passwordField, ageField, roleField;
    private JTextArea outputArea;

    private JButton actionBtn;
    private JLabel heading;
    
    private JButton addBtn, viewBtn, updateBtn, deleteBtn;


    public ManageUserFrame() {

        setTitle("Manage Users");
        setSize(1000, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        /* ================= LEFT PANEL ================= */
        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(280, 550));
        leftPanel.setBackground(new Color(0, 172, 193));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Manage Users");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        addBtn = menuButton("Add User");
        viewBtn = menuButton("See User");
        updateBtn = menuButton("Update User");
        deleteBtn = menuButton("Delete User");

        leftPanel.add(Box.createVerticalStrut(80));
        leftPanel.add(title);
//        leftPanel.add(Box.createVerticalStrut(40));
//        leftPanel.add(addBtn);
//        leftPanel.add(viewBtn);
//        leftPanel.add(updateBtn);
//        leftPanel.add(deleteBtn);
        
        leftPanel.add(Box.createVerticalStrut(40));
        leftPanel.add(addBtn);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(viewBtn);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(updateBtn);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(deleteBtn);


        /* ================= RIGHT PANEL ================= */
        JPanel rightPanel = new JPanel(null);
        rightPanel.setBackground(new Color(245, 248, 255));

        heading = new JLabel("Add User");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setBounds(300, 30, 300, 40);

        idField = field(rightPanel, "User ID:", 100);
        usernameField = field(rightPanel, "Username:", 140);
        passwordField = field(rightPanel, "Password:", 180);
        ageField = field(rightPanel, "Age:", 220);
        roleField = field(rightPanel, "Role (ADMIN/CUSTOMER):", 260);

        actionBtn = new JButton("Save User");
        actionBtn.setBounds(400, 320, 180, 40);
        styleButton(actionBtn);

        outputArea = new JTextArea();
        outputArea.setBounds(100, 390, 500, 100);
        outputArea.setEditable(false);

        rightPanel.add(heading);
        rightPanel.add(actionBtn);
        rightPanel.add(outputArea);

        /* ================= BUTTON LOGIC ================= */

//        addBtn.addActionListener(e -> switchMode("ADD"));
//        viewBtn.addActionListener(e -> switchMode("VIEW"));
//        updateBtn.addActionListener(e -> switchMode("UPDATE"));
//        deleteBtn.addActionListener(e -> switchMode("DELETE"));
        
        addBtn.addActionListener(e -> {
            resetMenu();
            addBtn.setBackground(new Color(0, 120, 140)); // active
            switchMode("ADD");
        });

        viewBtn.addActionListener(e -> {
            resetMenu();
            viewBtn.setBackground(new Color(0, 120, 140));
            switchMode("VIEW");
        });

        updateBtn.addActionListener(e -> {
            resetMenu();
            updateBtn.setBackground(new Color(0, 120, 140));
            switchMode("UPDATE");
        });

        deleteBtn.addActionListener(e -> {
            resetMenu();
            deleteBtn.setBackground(new Color(0, 120, 140));
            switchMode("DELETE");
        });


        actionBtn.addActionListener(e -> performAction());

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        switchMode("ADD"); // default
        setVisible(true);
        
        resetMenu();
        addBtn.setBackground(new Color(0, 120, 140)); // default selected
        switchMode("ADD");

    }

    private void resetMenu() {
        Color normal = new Color(0, 156, 175);
        addBtn.setBackground(normal);
        viewBtn.setBackground(normal);
        updateBtn.setBackground(normal);
        deleteBtn.setBackground(normal);
    }

    
    /* ================= UI HELPERS ================= */

    private JTextField field(JPanel panel, String label, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(100, y, 150, 25);
        panel.add(l);

        JTextField f = new JTextField();
        f.setBounds(250, y, 220, 28);
        panel.add(f);

        return f;
    }

    private void switchMode(String mode) {

        outputArea.setText("");

        idField.setVisible(!mode.equals("ADD"));
        usernameField.setEnabled(!mode.equals("VIEW") && !mode.equals("DELETE"));
        passwordField.setEnabled(!mode.equals("VIEW") && !mode.equals("DELETE"));
        ageField.setEnabled(!mode.equals("VIEW") && !mode.equals("DELETE"));
        roleField.setEnabled(!mode.equals("VIEW") && !mode.equals("DELETE"));

        switch (mode) {
            case "ADD":
                heading.setText("Add User");
                actionBtn.setText("Save User");
                break;
            case "VIEW":
                heading.setText("See User");
                actionBtn.setText("View User");
                break;
            case "UPDATE":
                heading.setText("Update User");
                actionBtn.setText("Update User");
                break;
            case "DELETE":
                heading.setText("Delete User");
                actionBtn.setText("Delete User");
                break;
        }

        actionBtn.putClientProperty("mode", mode);
    }

    private void performAction() {

        String mode = (String) actionBtn.getClientProperty("mode");

        switch (mode) {
            case "ADD": addUser(); break;
            case "VIEW": viewUser(); break;
            case "UPDATE": updateUser(); break;
            case "DELETE": deleteUser(); break;
        }
    }

    /* ================= HIBERNATE LOGIC ================= */

    private Session getSession() {
        return new Configuration()
                .configure()
                .buildSessionFactory()
                .openSession();
    }

    private void addUser() {
        try (Session s = getSession()) {
            Transaction tx = s.beginTransaction();
            Role r = new Role(
                    usernameField.getText(),
                    passwordField.getText(),
                    Integer.parseInt(ageField.getText()),
                    role1.valueOf(roleField.getText().toUpperCase())
            );
            s.persist(r);
            tx.commit();
            outputArea.setText("User added successfully.");
        } catch (Exception e) {
            outputArea.setText("Error adding user.");
        }
    }

    private void viewUser() {
        try (Session s = getSession()) {
            Role r = s.get(Role.class, Integer.parseInt(idField.getText()));
            outputArea.setText(r != null ? r.toString() : "User not found.");
        } catch (Exception e) {
            outputArea.setText("Error fetching user.");
        }
    }

    private void updateUser() {
        try (Session s = getSession()) {
            Transaction tx = s.beginTransaction();
            Role r = s.get(Role.class, Integer.parseInt(idField.getText()));
            if (r != null) {
                r.setUsername(usernameField.getText());
                r.setPassword(passwordField.getText());
                r.setAge(Integer.parseInt(ageField.getText()));
                r.setRole(role1.valueOf(roleField.getText().toUpperCase()));
                outputArea.setText("User updated successfully.");
            } else {
                outputArea.setText("User not found.");
            }
            tx.commit();
        } catch (Exception e) {
            outputArea.setText("Error updating user.");
        }
    }

    private void deleteUser() {
        try (Session s = getSession()) {
            Transaction tx = s.beginTransaction();
            Role r = s.get(Role.class, Integer.parseInt(idField.getText()));
            if (r != null) {
                s.remove(r);
                outputArea.setText("User deleted successfully.");
            } else {
                outputArea.setText("User not found.");
            }
            tx.commit();
        } catch (Exception e) {
            outputArea.setText("Error deleting user.");
        }
    }

    /* ================= STYLE ================= */

//    private JButton menuButton(String text) {
//        JButton b = new JButton(text);
//        b.setMaximumSize(new Dimension(200, 40));
//        styleButton(b);
//        return b;
//    }
    
    private JButton menuButton(String text) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(200, 45));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setBackground(new Color(0, 156, 175));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return b;
    }


    private void styleButton(JButton btn) {
        btn.setBackground(new Color(0, 172, 193));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ManageUserFrame::new);
    }
}
