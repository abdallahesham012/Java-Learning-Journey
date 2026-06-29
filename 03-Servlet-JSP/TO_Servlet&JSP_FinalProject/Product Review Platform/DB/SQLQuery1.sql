CREATE DATABASE ReviewDB;
GO

USE ReviewDB;
GO

CREATE TABLE users (
    id INT PRIMARY KEY IDENTITY(1,1),
    username VARCHAR(50) UNIQUE,
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    role VARCHAR(20) DEFAULT 'user'
);
GO

CREATE TABLE categories (
    id INT PRIMARY KEY IDENTITY(1,1),
    name VARCHAR(100)
);
GO

CREATE TABLE products (
    id INT PRIMARY KEY IDENTITY(1,1),
    name VARCHAR(200),
    description TEXT,
    price DECIMAL(10,2),
    category_id INT,
    user_id INT,
    created_at DATETIME DEFAULT GETDATE()
);
GO

CREATE TABLE reviews (
    id INT PRIMARY KEY IDENTITY(1,1),
    product_id INT,
    user_id INT,
    rating INT,
    comment TEXT,
    created_at DATETIME DEFAULT GETDATE()
);
GO

INSERT INTO categories (name) VALUES 
('Electronics'),
('Books'),
('Fashion');
GO

INSERT INTO users (username, email, password, role) VALUES 
('admin', 'admin@test.com', 'admin123', 'admin'),
('user1', 'user1@test.com', 'user123', 'user');
GO

INSERT INTO products (name, description, price, category_id, user_id) VALUES
('iPhone 15', 'Smartphone', 999.99, 1, 1),
('Java Book', 'Learn Java', 29.99, 2, 2);
GO


select * FROM users

select * from reviews

select * from products
