package com.todoapp.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static String jdbcURL = "jdbc:mysql://localhost:3306/todo_app?useSSL=false&serverTimezone=UTC";
    private static String jdbcUsername = "root";      // 🔁 change this
    private static String jdbcPassword = "shashankdb";  // 🔁 change this

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection error.");
            e.printStackTrace();
        }
        return connection;
    }
}