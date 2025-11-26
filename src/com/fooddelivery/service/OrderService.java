package com.fooddelivery.service;

import com.fooddelivery.model.MenuItem;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private FoodService foodService = new FoodService();

    public boolean placeOrder(User user, int restaurantId, java.util.Map<Integer, Integer> cartItems) {
        if (cartItems.isEmpty())
            return false;

        double totalAmount = 0;
        for (java.util.Map.Entry<Integer, Integer> entry : cartItems.entrySet()) {
            MenuItem item = foodService.getMenuItem(entry.getKey());
            if (item != null) {
                totalAmount += item.getPrice() * entry.getValue();
            }
        }

        Order order = new Order();
        order.setUserId(user.getId());
        order.setRestaurantId(restaurantId);
        order.setTotalAmount(totalAmount);
        order.setStatus("PENDING");

        String insertOrderSql = "INSERT INTO orders (user_id, restaurant_id, total_amount, status) VALUES (?, ?, ?, ?)";
        String insertOrderItemSql = "INSERT INTO order_items (order_id, menu_item_id, quantity, price) VALUES (?, ?, ?, ?)";

        java.sql.Connection conn = null;
        try {
            conn = com.fooddelivery.util.DBConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction

            // 1. Insert Order
            int orderId = -1;
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(insertOrderSql,
                    java.sql.Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, order.getUserId());
                pstmt.setInt(2, order.getRestaurantId());
                pstmt.setDouble(3, order.getTotalAmount());
                pstmt.setString(4, order.getStatus());

                int affectedRows = pstmt.executeUpdate();
                if (affectedRows == 0) {
                    throw new java.sql.SQLException("Creating order failed, no rows affected.");
                }

                try (java.sql.ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        orderId = generatedKeys.getInt(1);
                    } else {
                        throw new java.sql.SQLException("Creating order failed, no ID obtained.");
                    }
                }
            }

            // 2. Insert Order Items
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(insertOrderItemSql)) {
                for (java.util.Map.Entry<Integer, Integer> entry : cartItems.entrySet()) {
                    MenuItem item = foodService.getMenuItem(entry.getKey());
                    if (item != null) {
                        pstmt.setInt(1, orderId);
                        pstmt.setInt(2, item.getId());
                        pstmt.setInt(3, entry.getValue());
                        pstmt.setDouble(4, item.getPrice());
                        pstmt.addBatch();
                    }
                }
                pstmt.executeBatch();
            }

            conn.commit(); // Commit transaction
            return true;

        } catch (java.sql.SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (java.sql.SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (java.sql.SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public java.util.List<Order> getUserOrders(User user) {
        java.util.List<Order> orders = new java.util.ArrayList<>();
        String sql = "SELECT * FROM orders WHERE user_id = ? ORDER BY order_date DESC";

        try (java.sql.Connection conn = com.fooddelivery.util.DBConnection.getConnection();
                java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, user.getId());
            java.sql.ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Order order = new Order();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setRestaurantId(rs.getInt("restaurant_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                orders.add(order);
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
}
