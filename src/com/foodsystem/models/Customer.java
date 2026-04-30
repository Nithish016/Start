package com.foodsystem.models;

import com.foodsystem.gui.CustomerDashboard;

/**
 * Customer class extending User.
 * Demonstrates Inheritance.
 */
public class Customer extends User {
    public Customer(int id, String username) {
        super(id, username, "customer");
    }

    @Override
    public void displayDashboard() {
        new CustomerDashboard(this);
    }
}
