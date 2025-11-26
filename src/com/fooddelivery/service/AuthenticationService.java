package com.fooddelivery.service;

import com.fooddelivery.model.User;

public class AuthenticationService {
    private User currentUser;

    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (java.sql.Connection conn = com.fooddelivery.util.DBConnection.getConnection();
                java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            java.sql.ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                if (rs.getString("password").equals(password)) {
                    currentUser = new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("email"),
                            rs.getString("address"),
                            rs.getString("role"));
                    return currentUser;
                }
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean register(String username, String password, String email, String address) {
        // Check if user exists
        String checkSql = "SELECT id FROM users WHERE username = ?";
        try (java.sql.Connection conn = com.fooddelivery.util.DBConnection.getConnection();
                java.sql.PreparedStatement pstmt = conn.prepareStatement(checkSql)) {
            pstmt.setString(1, username);
            if (pstmt.executeQuery().next()) {
                return false; // Username exists
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
            return false;
        }

        // Create user
        String sql = "INSERT INTO users (username, password, email, address, role) VALUES (?, ?, ?, ?, ?)";
        try (java.sql.Connection conn = com.fooddelivery.util.DBConnection.getConnection();
                java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, email);
            pstmt.setString(4, address);
            pstmt.setString(5, "CUSTOMER");

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
