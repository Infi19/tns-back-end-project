package com.fooddelivery.service;

import com.fooddelivery.dao.RestaurantDAO;
import com.fooddelivery.model.MenuItem;
import com.fooddelivery.model.Restaurant;

import java.util.List;

public class FoodService {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    public List<Restaurant> getAllRestaurants() {
        return restaurantDAO.getAllRestaurants();
    }

    public Restaurant getRestaurantById(int id) {
        return restaurantDAO.getRestaurantById(id);
    }

    public List<MenuItem> getMenu(int restaurantId) {
        return restaurantDAO.getMenuByRestaurantId(restaurantId);
    }
    
    public MenuItem getMenuItem(int id) {
        return restaurantDAO.getMenuItemById(id);
    }
}
