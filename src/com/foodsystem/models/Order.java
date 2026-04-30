package com.foodsystem.models;

/**
 * Class representing an Order.
 */
public class Order {
    private int id;
    private int customerId;
    private int itemId;
    private int quantity;
    private double totalPrice;
    private String status;

    public Order(int id, int customerId, int itemId, int quantity, double totalPrice, String status) {
        this.id = id;
        this.customerId = customerId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public int getItemId() { return itemId; }
    public int getQuantity() { return quantity; }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }
    
    public void setStatus(String status) { this.status = status; }
}
