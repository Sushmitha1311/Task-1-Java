-- Create Database
CREATE DATABASE IF NOT EXISTS userapp_db;

-- Use Database
USE userapp_db;

-- Create Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME,
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Sample Data (Optional - for testing)
-- INSERT INTO users (username, email, password, address, created_at, updated_at) 
-- VALUES ('John Doe', 'john@example.com', 'password123', '123 Main Street, New York', NOW(), NOW());
