package com.foodsystem.models;

import com.foodsystem.gui.AdminDashboard;

/**
 * Admin class extending User.
 * Demonstrates Inheritance.
 */
public class Admin extends User {
    public Admin(int id, String username) {
        super(id, username, "admin");
    }

    @Override
    public void displayDashboard() {
        new AdminDashboard(this);
    }
}
