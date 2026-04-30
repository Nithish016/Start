CREATE DATABASE food_ordering;
USE food_ordering;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50),
    role VARCHAR(10)
);

INSERT INTO users(username, password, role) VALUES
('admin', 'admin123', 'admin'),
('user1', '1234', 'customer');

CREATE TABLE menu (
    id INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(50),
    price DOUBLE
);

INSERT INTO menu(item_name, price) VALUES
('Pizza', 200),
('Burger', 120),
('Biryani', 250);

CREATE TABLE orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT,
    item_id INT,
    quantity INT,
    total_price DOUBLE,
    status VARCHAR(20)
);
