package com.fooddelivery.service;

import com.fooddelivery.dao.UserDAO;
import com.fooddelivery.model.User;

public class AuthenticationService {
    private UserDAO userDAO = new UserDAO();
    private User currentUser;

    public User login(String username, String password) {
        User user = userDAO.getUserByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            return user;
        }
        return null;
    }

    public boolean register(String username, String password, String email, String address) {
        if (userDAO.getUserByUsername(username) != null) {
            return false; // Username exists
        }
        User newUser = new User(0, username, password, email, address, "CUSTOMER");
        return userDAO.createUser(newUser);
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
