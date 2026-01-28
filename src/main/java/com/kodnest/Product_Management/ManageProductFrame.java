package com.kodnest.Product_Management;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ManageProductFrame extends JFrame {

    private JTextField pidField, nameField, priceField, catField;
    private JTextArea descArea, imgArea, outputArea;

    private JButton actionBtn;
    private JLabel heading;

    private JButton addBtn, viewBtn, updateBtn, deleteBtn;

    public ManageProductFrame() {

        setTitle("Manage Products");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        /* ================= LEFT PANEL ================= */
        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(280, 600));
        leftPanel.setBackground(new Color(0, 172, 193));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Manage Products");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        addBtn = menuButton("Add Product");
        viewBtn = menuButton("See Product");
        updateBtn = menuButton("Update Product");
        deleteBtn = menuButton("Delete Product");

        leftPanel.add(Box.createVerticalStrut(80));
        leftPanel.add(title);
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

        heading = new JLabel("Add Product");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setBounds(300, 30, 400, 40);

        pidField = field(rightPanel, "Product ID:", 100);
        nameField = field(rightPanel, "Name:", 140);
        priceField = field(rightPanel, "Price:", 180);
        catField = field(rightPanel, "Category:", 220);

        JLabel descLbl = new JLabel("Description:");
        descLbl.setBounds(100, 260, 150, 25);
        rightPanel.add(descLbl);

        descArea = new JTextArea();
        descArea.setBounds(250, 260, 300, 40);
        rightPanel.add(descArea);

        JLabel imgLbl = new JLabel("Image URLs");
        imgLbl.setBounds(100, 310, 170, 25);
        rightPanel.add(imgLbl);

        imgArea = new JTextArea();
        imgArea.setBounds(250, 310, 300, 40);
        rightPanel.add(imgArea);

        actionBtn = new JButton("Save Product");
        actionBtn.setBounds(400, 360, 180, 40);
        styleButton(actionBtn);

//        JScrollPane outputScroll = new JScrollPane();
//        outputScroll.setBounds(101, 408, 449, 133); // adjust size if needed
//        outputScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
//        outputScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

//        rightPanel.add(outputScroll);


        rightPanel.add(heading);
        rightPanel.add(actionBtn);
//        rightPanel.add(outputArea);

        /* ================= BUTTON LOGIC ================= */

        addBtn.addActionListener(e -> {
            resetMenu();
            addBtn.setBackground(new Color(0, 120, 140));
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

        getContentPane().add(leftPanel, BorderLayout.WEST);
        getContentPane().add(rightPanel, BorderLayout.CENTER);
        
        JLabel lblNewLabel = new JLabel("comma separated :");
        lblNewLabel.setBounds(100, 326, 119, 24);
        rightPanel.add(lblNewLabel);
        
        //        outputArea = new JTextArea();
        //        outputArea.setBounds(100, 480, 500, 150);
        //        outputArea.setEditable(false);
                
//                outputArea = new JTextArea();
//                outputArea.setBounds(101, 410, 449, 131);
//                rightPanel.add(outputArea);
//                outputArea.setEditable(false);
//                outputArea.setLineWrap(true);
//                outputArea.setWrapStyleWord(true);
//                outputArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBounds(101, 408, 510, 133);
        outputScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        outputScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        rightPanel.add(outputScroll);


        resetMenu();
        addBtn.setBackground(new Color(0, 120, 140));
        switchMode("ADD");

        setVisible(true);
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

    private void resetMenu() {
        Color normal = new Color(0, 156, 175);
        addBtn.setBackground(normal);
        viewBtn.setBackground(normal);
        updateBtn.setBackground(normal);
        deleteBtn.setBackground(normal);
    }

    private void switchMode(String mode) {

        outputArea.setText("");
        pidField.setVisible(!mode.equals("ADD"));

        boolean editable = mode.equals("ADD") || mode.equals("UPDATE");
        nameField.setEnabled(editable);
        priceField.setEnabled(editable);
        catField.setEnabled(editable);
        descArea.setEnabled(editable);
        imgArea.setEnabled(editable);

        switch (mode) {
            case "ADD":
                heading.setText("Add Product");
                actionBtn.setText("Save Product");
                break;
            case "VIEW":
                heading.setText("See Product");
                actionBtn.setText("View Product");
                break;
            case "UPDATE":
                heading.setText("Update Product");
                actionBtn.setText("Update Product");
                break;
            case "DELETE":
                heading.setText("Delete Product");
                actionBtn.setText("Delete Product");
                break;
        }

        actionBtn.putClientProperty("mode", mode);
    }

    private void performAction() {
        String mode = (String) actionBtn.getClientProperty("mode");

        switch (mode) {
            case "ADD": addProduct(); break;
            case "VIEW": viewProduct(); break;
            case "UPDATE": updateProduct(); break;
            case "DELETE": deleteProduct(); break;
        }
    }

    /* ================= HIBERNATE LOGIC ================= */

    private Session getSession() {
        return new Configuration()
                .configure()
                .buildSessionFactory()
                .openSession();
    }

    private void addProduct() {
        try (Session s = getSession()) {
            Transaction tx = s.beginTransaction();

            Product p = new Product(
                    nameField.getText(),
                    Integer.parseInt(priceField.getText()),
                    descArea.getText(),
                    catField.getText(),
                    null
            );

            List<image> imgs = new ArrayList<>();
            for (String url : imgArea.getText().split(",")) {
                imgs.add(new image(url.trim(), p));
            }
            p.setImg(imgs);

            s.persist(p);
            tx.commit();
            outputArea.setText("Product added successfully.");
        } catch (Exception e) {
            outputArea.setText("Error adding product.");
        }
    }

    private void viewProduct() {
        try (Session s = getSession()) {

            Product p = s.createQuery(
                "select distinct p from Product p left join fetch p.img where p.pid = :id",
                Product.class
            )
            .setParameter("id", Integer.parseInt(pidField.getText()))
            .uniqueResult();

            if (p != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("ID: ").append(p.getPid()).append("\n");
                sb.append("Name: ").append(p.getPname()).append("\n");
                sb.append("Price: ").append(p.getPrice()).append("\n");
                sb.append("Desc: ").append(p.getDesc()).append("\n");
                sb.append("Cat: ").append(p.getCat()).append("\n");

                sb.append("Images count: ").append(p.getImg().size()).append("\n");

                for (image img : p.getImg()) {
                    sb.append(" - ").append(img.getImageURL()).append("\n");
                }

                outputArea.setText(sb.toString());
            } else {
                outputArea.setText("Product not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            outputArea.setText("Error fetching product.");
        }
    }


    private void deleteProduct() {
        try (Session s = getSession()) {
            Transaction tx = s.beginTransaction();
            Product p = s.get(Product.class, Integer.parseInt(pidField.getText()));
            if (p != null) {
                s.remove(p);
                outputArea.setText("Product deleted successfully.");
            } else {
                outputArea.setText("Product not found.");
            }
            tx.commit();
        } catch (Exception e) {
            outputArea.setText("Error deleting product.");
        }
    }
    
    
    private void updateProduct() {
        Transaction tx = null;

        try (Session s = getSession()) {

            tx = s.beginTransaction();

            Product p = s.get(Product.class,
                    Integer.parseInt(pidField.getText()));

            if (p == null) {
                outputArea.setText("Product not found.");
                return;
            }

            p.setPname(nameField.getText());
            p.setPrice(Integer.parseInt(priceField.getText()));
            p.setDesc(descArea.getText());
            p.setCat(catField.getText());

            // 🔥 VERY IMPORTANT PART
            List<image> managedImages = p.getImg();
            managedImages.clear();   // orphanRemoval works HERE

            for (String url : imgArea.getText().split(",")) {
                managedImages.add(new image(url.trim(), p));
            }

            tx.commit();
            outputArea.setText("Product & Images updated successfully.");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();   // NEVER hide error
            outputArea.setText("Error: " + e.getMessage());
        }
    }


    /* ================= STYLE ================= */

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
        SwingUtilities.invokeLater(ManageProductFrame::new);
    }
}
