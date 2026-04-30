package com.foodsystem.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton class to handle MySQL database connectivity.
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/food_ordering";
    private static final String USER = "root";
    private static final String PASSWORD = "Nithish@123";
    private static Connection connection = null;

    private DBConnection() {}

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Database Connection Failed: " + e.getMessage());
        }
        return connection;
    }
}
