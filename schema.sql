CREATE DATABASE IF NOT EXISTS food_delivery;
USE food_delivery;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL, -- In real app, hash this!
    email VARCHAR(100),
    address VARCHAR(255),
    role ENUM('CUSTOMER', 'ADMIN') DEFAULT 'CUSTOMER'
);

CREATE TABLE IF NOT EXISTS restaurants (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    address VARCHAR(255),
    rating DOUBLE DEFAULT 0.0
);

CREATE TABLE IF NOT EXISTS menu_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_id INT,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(id)
);

CREATE TABLE IF NOT EXISTS orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    restaurant_id INT,
    total_amount DECIMAL(10, 2),
    status ENUM('PENDING', 'PREPARING', 'DELIVERED', 'CANCELLED') DEFAULT 'PENDING',
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(id)
);

CREATE TABLE IF NOT EXISTS order_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT,
    menu_item_id INT,
    quantity INT DEFAULT 1,
    price DECIMAL(10, 2),
    FOREIGN KEY (order_id) REFERENCES orders(id),
    FOREIGN KEY (menu_item_id) REFERENCES menu_items(id)
);

-- Seed Data
INSERT INTO users (username, password, email, address, role) VALUES 
('admin', 'admin123', 'admin@food.com', 'Headquarters', 'ADMIN'),
('john', 'pass123', 'john@gmail.com', '123 Main St', 'CUSTOMER');

-- Indian Restaurants
INSERT INTO restaurants (name, category, address, rating) VALUES 
('Spice Garden', 'Indian', '12 Curry Lane', 4.7),
('Mumbai Masala', 'Indian Street Food', '88 Market St', 4.5),
('Tandoori Nights', 'North Indian', '45 Clay Oven Rd', 4.3);

-- Menu Items (Prices in Rupees)
INSERT INTO menu_items (restaurant_id, name, description, price) VALUES 
-- Spice Garden
(1, 'Butter Chicken', 'Creamy tomato curry with chicken', 350.00),
(1, 'Paneer Tikka Masala', 'Spicy grilled cottage cheese curry', 320.00),
(1, 'Garlic Naan', 'Soft bread with garlic', 40.00),
-- Mumbai Masala
(2, 'Vada Pav', 'Spicy potato fritter in bun', 50.00),
(2, 'Pav Bhaji', 'Vegetable mash with buttered buns', 120.00),
(2, 'Masala Chai', 'Spiced tea', 20.00),
-- Tandoori Nights
(3, 'Chicken Biryani', 'Aromatic rice with spiced chicken', 280.00),
(3, 'Dal Makhani', 'Slow cooked black lentils', 220.00);
