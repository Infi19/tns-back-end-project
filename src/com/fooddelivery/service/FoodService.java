package com.fooddelivery.service;

import com.fooddelivery.model.MenuItem;
import com.fooddelivery.model.Restaurant;

import java.util.List;

public class FoodService {

    public java.util.List<Restaurant> getAllRestaurants() {
        java.util.List<Restaurant> restaurants = new java.util.ArrayList<>();
        String sql = "SELECT * FROM restaurants";
        try (java.sql.Connection conn = com.fooddelivery.util.DBConnection.getConnection();
                java.sql.Statement stmt = conn.createStatement();
                java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                restaurants.add(new Restaurant(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getString("address"),
                        rs.getDouble("rating")));
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }

    public Restaurant getRestaurantById(int id) {
        String sql = "SELECT * FROM restaurants WHERE id = ?";
        try (java.sql.Connection conn = com.fooddelivery.util.DBConnection.getConnection();
                java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            java.sql.ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Restaurant(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getString("address"),
                        rs.getDouble("rating"));
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public java.util.List<MenuItem> getMenu(int restaurantId) {
        java.util.List<MenuItem> menuItems = new java.util.ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE restaurant_id = ?";
        try (java.sql.Connection conn = com.fooddelivery.util.DBConnection.getConnection();
                java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, restaurantId);
            java.sql.ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                menuItems.add(new MenuItem(
                        rs.getInt("id"),
                        rs.getInt("restaurant_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price")));
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return menuItems;
    }

    public MenuItem getMenuItem(int id) {
        String sql = "SELECT * FROM menu_items WHERE id = ?";
        try (java.sql.Connection conn = com.fooddelivery.util.DBConnection.getConnection();
                java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            java.sql.ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new MenuItem(
                        rs.getInt("id"),
                        rs.getInt("restaurant_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"));
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
