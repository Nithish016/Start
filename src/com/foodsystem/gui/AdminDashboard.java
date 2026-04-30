package com.foodsystem.gui;

import com.foodsystem.database.DBConnection;
import com.foodsystem.models.Admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class AdminDashboard extends JFrame {
    private Admin admin;
    private JTable menuTable;
    private DefaultTableModel tableModel;

    public AdminDashboard(Admin admin) {
        this.admin = admin;
        setTitle("Admin Dashboard - " + admin.getUsername());
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        JLabel title = new JLabel("Admin Control Panel");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Center Table
        String[] columns = {"ID", "Item Name", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        menuTable = new JTable(tableModel);
        loadMenu();
        add(new JScrollPane(menuTable), BorderLayout.CENTER);

        // Sidebar Actions
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1, 10, 10));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton addBtn = new JButton("Add Item");
        JButton deleteBtn = new JButton("Delete Item");
        JButton updateStatusBtn = new JButton("Update Order Status");
        JButton logoutBtn = new JButton("Logout");

        sidebar.add(addBtn);
        sidebar.add(deleteBtn);
        sidebar.add(updateStatusBtn);
        sidebar.add(new JLabel("")); // Spacer
        sidebar.add(logoutBtn);

        add(sidebar, BorderLayout.WEST);

        // Button Actions
        addBtn.addActionListener(e -> addItem());
        deleteBtn.addActionListener(e -> deleteItem());
        updateStatusBtn.addActionListener(e -> updateOrderStatus());
        logoutBtn.addActionListener(e -> {
            new LoginPage();
            this.dispose();
        });

        setVisible(true);
    }

    private void loadMenu() {
        tableModel.setRowCount(0);
        try (Connection conn = DBConnection.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM menu");
            while (rs.next()) {
                tableModel.addRow(new Object[]{rs.getInt("id"), rs.getString("item_name"), rs.getDouble("price")});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addItem() {
        String name = JOptionPane.showInputDialog(this, "Enter Item Name:");
        String priceStr = JOptionPane.showInputDialog(this, "Enter Item Price:");

        if (name != null && priceStr != null) {
            try (Connection conn = DBConnection.getConnection()) {
                PreparedStatement pstmt = conn.prepareStatement("INSERT INTO menu (item_name, price) VALUES (?, ?)");
                pstmt.setString(1, name);
                pstmt.setDouble(2, Double.parseDouble(priceStr));
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Item added successfully!");
                loadMenu();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding item: " + e.getMessage());
            }
        }
    }

    private void deleteItem() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Item ID to delete:");
        if (idStr != null) {
            try (Connection conn = DBConnection.getConnection()) {
                PreparedStatement pstmt = conn.prepareStatement("DELETE FROM menu WHERE id = ?");
                pstmt.setInt(1, Integer.parseInt(idStr));
                int rows = pstmt.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Item deleted successfully!");
                    loadMenu();
                } else {
                    JOptionPane.showMessageDialog(this, "Item not found.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error deleting item: " + e.getMessage());
            }
        }
    }

    private void updateOrderStatus() {
        String orderIdStr = JOptionPane.showInputDialog(this, "Enter Order ID:");
        if (orderIdStr != null) {
            String[] statuses = {"Placed", "Preparing", "Delivered"};
            String status = (String) JOptionPane.showInputDialog(this, "Select Status:", "Update Status",
                    JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);

            if (status != null) {
                try (Connection conn = DBConnection.getConnection()) {
                    PreparedStatement pstmt = conn.prepareStatement("UPDATE orders SET status = ? WHERE id = ?");
                    pstmt.setString(1, status);
                    pstmt.setInt(2, Integer.parseInt(orderIdStr));
                    pstmt.executeUpdate();
                    JOptionPane.showMessageDialog(this, "Order status updated!");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error updating status: " + e.getMessage());
                }
            }
        }
    }
}
