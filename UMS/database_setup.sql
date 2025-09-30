-- Create database
CREATE DATABASE IF NOT EXISTS universitymanagement;

-- Use the database
USE universitymanagement;

-- Create login table
CREATE TABLE IF NOT EXISTS login (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Insert sample login credentials
INSERT INTO login (username, password) VALUES 
('admin', 'admin'),
('user', 'password'),
('student', 'student123');

-- Display the created table
SELECT * FROM login;
