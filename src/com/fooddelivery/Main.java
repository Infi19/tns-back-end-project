package com.fooddelivery;

import com.fooddelivery.model.MenuItem;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.Restaurant;
import com.fooddelivery.model.User;
import com.fooddelivery.service.AuthenticationService;
import com.fooddelivery.service.FoodService;
import com.fooddelivery.service.OrderService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static AuthenticationService authService = new AuthenticationService();
    private static FoodService foodService = new FoodService();
    private static OrderService orderService = new OrderService();

    public static void main(String[] args) {
        System.out.println("Welcome to the Online Food Delivery System!");

        while (true) {
            if (authService.getCurrentUser() == null) {
                showAuthMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private static void showAuthMenu() {
        System.out.println("\n1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
        
        int choice = getIntInput();
        switch (choice) {
            case 1: login(); break;
            case 2: register(); break;
            case 3: 
                System.out.println("Goodbye!");
                System.exit(0);
                break;
            default: System.out.println("Invalid option.");
        }
    }

    private static void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = authService.login(username, password);
        if (user != null) {
            System.out.println("Login successful! Welcome, " + user.getUsername());
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private static void register() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();

        if (authService.register(username, password, email, address)) {
            System.out.println("Registration successful! Please login.");
        } else {
            System.out.println("Registration failed. Username might be taken.");
        }
    }

    private static void showMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Browse Restaurants");
        System.out.println("2. View Order History");
        System.out.println("3. Logout");
        System.out.print("Choose an option: ");

        int choice = getIntInput();
        switch (choice) {
            case 1: browseRestaurants(); break;
            case 2: viewOrderHistory(); break;
            case 3: authService.logout(); break;
            default: System.out.println("Invalid option.");
        }
    }

    private static void browseRestaurants() {
        List<Restaurant> restaurants = foodService.getAllRestaurants();
        if (restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }

        System.out.println("\nAvailable Restaurants:");
        for (Restaurant r : restaurants) {
            System.out.println(r);
        }

        System.out.print("Enter Restaurant ID to view menu (or 0 to go back): ");
        int rId = getIntInput();
        if (rId == 0) return;

        Restaurant selected = foodService.getRestaurantById(rId);
        if (selected != null) {
            showRestaurantMenu(selected);
        } else {
            System.out.println("Restaurant not found.");
        }
    }

    private static void showRestaurantMenu(Restaurant restaurant) {
        List<MenuItem> menu = foodService.getMenu(restaurant.getId());
        Map<Integer, Integer> cart = new HashMap<>();

        while (true) {
            System.out.println("\n--- Menu for " + restaurant.getName() + " ---");
            for (MenuItem item : menu) {
                System.out.println(item);
            }
            System.out.println("C. Checkout");
            System.out.println("B. Back");
            System.out.print("Enter Menu Item ID to add to cart: ");

            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("B")) return;
            if (input.equalsIgnoreCase("C")) {
                checkout(restaurant.getId(), cart);
                return;
            }

            try {
                int itemId = Integer.parseInt(input);
                boolean found = false;
                for (MenuItem item : menu) {
                    if (item.getId() == itemId) {
                        cart.put(itemId, cart.getOrDefault(itemId, 0) + 1);
                        System.out.println("Added " + item.getName() + " to cart.");
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("Invalid Item ID.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            }
        }
    }

    private static void checkout(int restaurantId, Map<Integer, Integer> cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("Placing order...");
        boolean success = orderService.placeOrder(authService.getCurrentUser(), restaurantId, cart);
        if (success) {
            System.out.println("Order placed successfully!");
        } else {
            System.out.println("Failed to place order.");
        }
    }

    private static void viewOrderHistory() {
        List<Order> orders = orderService.getUserOrders(authService.getCurrentUser());
        if (orders.isEmpty()) {
            System.out.println("No order history.");
        } else {
            System.out.println("\nYour Orders:");
            for (Order o : orders) {
                System.out.println(o);
            }
        }
    }

    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
