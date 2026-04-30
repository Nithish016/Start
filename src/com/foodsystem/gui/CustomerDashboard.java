package com.foodsystem.gui;

import com.foodsystem.database.DBConnection;
import com.foodsystem.models.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CustomerDashboard extends JFrame {
    private Customer customer;
    private JTable menuTable;
    private DefaultTableModel tableModel;

    public CustomerDashboard(Customer customer) {
        this.customer = customer;
        setTitle("Customer Dashboard - Welcome " + customer.getUsername());
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(39, 174, 96));
        JLabel title = new JLabel("Browse Menu & Order Food");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Center Menu Table
        String[] columns = {"ID", "Item Name", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        menuTable = new JTable(tableModel);
        loadMenu();
        add(new JScrollPane(menuTable), BorderLayout.CENTER);

        // Footer Actions
        JPanel footer = new JPanel();
        footer.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 10));

        JButton orderBtn = new JButton("Place Order");
        JButton trackBtn = new JButton("Track My Orders");
        JButton logoutBtn = new JButton("Logout");

        orderBtn.setBackground(new Color(41, 128, 185));
        orderBtn.setForeground(Color.WHITE);
        
        footer.add(trackBtn);
        footer.add(orderBtn);
        footer.add(logoutBtn);
        add(footer, BorderLayout.SOUTH);

        // Actions
        orderBtn.addActionListener(e -> placeOrder());
        trackBtn.addActionListener(e -> trackOrders());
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

    private void placeOrder() {
        int selectedRow = menuTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an item from the menu.");
            return;
        }

        int itemId = (int) tableModel.getValueAt(selectedRow, 0);
        String itemName = (String) tableModel.getValueAt(selectedRow, 1);
        double price = (double) tableModel.getValueAt(selectedRow, 2);

        String qtyStr = JOptionPane.showInputDialog(this, "How many " + itemName + "s?");
        if (qtyStr != null) {
            try {
                int qty = Integer.parseInt(qtyStr);
                double total = price * qty;

                try (Connection conn = DBConnection.getConnection()) {
                    PreparedStatement pstmt = conn.prepareStatement(
                        "INSERT INTO orders (customer_id, item_id, quantity, total_price, status) VALUES (?, ?, ?, ?, ?)"
                    );
                    pstmt.setInt(1, customer.getId());
                    pstmt.setInt(2, itemId);
                    pstmt.setInt(3, qty);
                    pstmt.setDouble(4, total);
                    pstmt.setString(5, "Placed");
                    pstmt.executeUpdate();

                    JOptionPane.showMessageDialog(this, "Order placed successfully! Total: $" + total);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid quantity or Database error.");
            }
        }
    }

    private void trackOrders() {
        StringBuilder sb = new StringBuilder("Your Orders:\n\n");
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement pstmt = conn.prepareStatement(
                "SELECT o.id, m.item_name, o.quantity, o.total_price, o.status " +
                "FROM orders o JOIN menu m ON o.item_id = m.id WHERE o.customer_id = ?"
            );
            pstmt.setInt(1, customer.getId());
            ResultSet rs = pstmt.executeQuery();

            boolean hasOrders = false;
            while (rs.next()) {
                hasOrders = true;
                sb.append(String.format("Order #%d: %s (x%d) - Status: %s - Total: $%.2f\n",
                        rs.getInt("id"), rs.getString("item_name"), rs.getInt("quantity"),
                        rs.getString("status"), rs.getDouble("total_price")));
            }

            if (!hasOrders) sb.append("No orders found.");
            
            JOptionPane.showMessageDialog(this, new JScrollPane(new JTextArea(sb.toString(), 10, 30)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
