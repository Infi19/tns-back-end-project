package com.fooddelivery.service;

import com.fooddelivery.dao.OrderDAO;
import com.fooddelivery.model.MenuItem;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private OrderDAO orderDAO = new OrderDAO();
    private FoodService foodService = new FoodService();

    public boolean placeOrder(User user, int restaurantId, Map<Integer, Integer> cartItems) {
        if (cartItems.isEmpty()) return false;

        double totalAmount = 0;
        for (Map.Entry<Integer, Integer> entry : cartItems.entrySet()) {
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

        int orderId = orderDAO.createOrder(order, cartItems);
        return orderId != -1;
    }

    public List<Order> getUserOrders(User user) {
        return orderDAO.getOrdersByUserId(user.getId());
    }
}
