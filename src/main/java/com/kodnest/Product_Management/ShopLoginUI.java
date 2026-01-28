package com.kodnest.Product_Management;

import javax.swing.*;
import java.awt.*;

public class ShopLoginUI extends JFrame {

    public ShopLoginUI() {

        setTitle("Welcome To Our Shop");
        setSize(750, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        /* ================= LEFT PANEL ================= */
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
//            ImageIcon icon = new ImageIcon(getClass().getResource("/images/user.png")
//            		); // optional
        	 ImageIcon icon = new ImageIcon(
        	            ShopLoginUI.class.getResource("/images/user.png")
        	    );

            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            iconLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            // ignore if image not found
        }
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalStrut(60));
        leftPanel.add(appTitle);
        leftPanel.add(appSub);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(iconLabel);

        /* ================= RIGHT PANEL ================= */
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setLayout(null);

        JLabel selectTitle = new JLabel("Select Login Type");
        selectTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        selectTitle.setBounds(60, 50, 300, 30);

        JButton userManageBtn = new JButton("User Manage");
        userManageBtn.setBounds(60, 130, 300, 40);
        styleMainButton(userManageBtn);

        JButton productManageBtn = new JButton("Product Manage");
        productManageBtn.setBounds(60, 190, 300, 40);
        styleMainButton(productManageBtn);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(60, 250, 300, 40);
        exitBtn.setBackground(Color.WHITE);
        exitBtn.setForeground(new Color(0, 172, 193));
        exitBtn.setBorder(
                BorderFactory.createLineBorder(new Color(0, 172, 193))
        );
        exitBtn.setFocusPainted(false);
        exitBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        /* ================= BUTTON ACTIONS ================= */

        userManageBtn.addActionListener(e -> {
            new CustomerLoginFrame(); // User login
            dispose();
        });

        productManageBtn.addActionListener(e -> {
            new ProductLoginFrame(); // Product login
            dispose();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        rightPanel.add(selectTitle);
        rightPanel.add(userManageBtn);
        rightPanel.add(productManageBtn);
        rightPanel.add(exitBtn);

        /* ================= ADD TO FRAME ================= */
        getContentPane().add(leftPanel, BorderLayout.WEST);
        getContentPane().add(rightPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    /* ================= STYLE ================= */

    private void styleMainButton(JButton btn) {
        btn.setBackground(new Color(0, 172, 193));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShopLoginUI::new);
    }
}
