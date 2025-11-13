package com.resume.builder;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResumeDAO {

    public boolean saveResume(int userId, String fullname, String email, String phone, String skills, String experience, String education) {
        String sql = "INSERT INTO resumes (user_id, fullname, email, phone, skills, experience, education) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setString(2, fullname);
            stmt.setString(3, email);
            stmt.setString(4, phone);
            stmt.setString(5, skills);
            stmt.setString(6, experience);
            stmt.setString(7, education);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ResultSet getResumeByUserId(int userId) {
        String sql = "SELECT * FROM resumes WHERE user_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            return stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean updateResume(int userId, String fullname, String email, String phone, String skills, String experience, String education) {
        String sql = "UPDATE resumes SET fullname=?, email=?, phone=?, skills=?, experience=?, education=? WHERE user_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, fullname);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, skills);
            stmt.setString(5, experience);
            stmt.setString(6, education);
            stmt.setInt(7, userId);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
