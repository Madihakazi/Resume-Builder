package com.resume.builder;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/resume_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "madihakazi@3107";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // 🔹 Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 🔹 Establish connection
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("✅ Connected to MySQL database! Madiha-234166");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found. Please add the JAR file to your project.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed!");
            e.printStackTrace();
        }
        return conn;
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            if (conn == null) {
                System.out.println("❌ Cannot initialize database. Connection failed.");
                return;
            }

            String usersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "username VARCHAR(50) UNIQUE, " +
                    "password VARCHAR(50))";

            String resumeTable = "CREATE TABLE IF NOT EXISTS resumes (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "user_id INT, " +
                    "fullname VARCHAR(100), " +
                    "email VARCHAR(100), " +
                    "phone VARCHAR(20), " +
                    "skills TEXT, " +
                    "experience TEXT, " +
                    "education TEXT, " +
                    "FOREIGN KEY (user_id) REFERENCES users(id))";

            stmt.executeUpdate(usersTable);
            stmt.executeUpdate(resumeTable);
            System.out.println("✅ Database initialized successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


