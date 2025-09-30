-- University Management System Database Tables
-- Run this script in MySQL to create all required tables

USE universitymanagement;

-- Student table
CREATE TABLE IF NOT EXISTS student (
    name VARCHAR(100) NOT NULL,
    father_name VARCHAR(100) NOT NULL,
    mother_name VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL,
    course VARCHAR(50) NOT NULL,
    branch VARCHAR(50) NOT NULL,
    class_x VARCHAR(10) NOT NULL,
    class_xii VARCHAR(10) NOT NULL,
    aadhar VARCHAR(20) NOT NULL,
    PRIMARY KEY (aadhar)
);

-- Teacher table
CREATE TABLE IF NOT EXISTS teacher (
    name VARCHAR(100) NOT NULL,
    father_name VARCHAR(100) NOT NULL,
    emp_id VARCHAR(20) NOT NULL,
    dob VARCHAR(20) NOT NULL,
    address VARCHAR(200) NOT NULL,
    email VARCHAR(100) NOT NULL,
    class_x VARCHAR(10) NOT NULL,
    class_xii VARCHAR(10) NOT NULL,
    qualification VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    aadhar VARCHAR(20) NOT NULL,
    PRIMARY KEY (emp_id)
);

-- Student Leave table
CREATE TABLE IF NOT EXISTS studentleave (
    name VARCHAR(100) NOT NULL,
    roll_number VARCHAR(20) NOT NULL,
    course VARCHAR(50) NOT NULL,
    branch VARCHAR(50) NOT NULL,
    duration VARCHAR(10) NOT NULL,
    reason VARCHAR(200) NOT NULL,
    PRIMARY KEY (roll_number)
);

-- Student Fee table
CREATE TABLE IF NOT EXISTS studentfee (
    name VARCHAR(100) NOT NULL,
    roll_number VARCHAR(20) NOT NULL,
    course VARCHAR(50) NOT NULL,
    branch VARCHAR(50) NOT NULL,
    total_amount VARCHAR(20) NOT NULL,
    amount_paid VARCHAR(20) NOT NULL,
    amount_due VARCHAR(20) NOT NULL,
    PRIMARY KEY (roll_number)
);

-- Login table (already exists)
CREATE TABLE IF NOT EXISTS login (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Insert sample login data
INSERT IGNORE INTO login (username, password) VALUES 
('admin', 'admin'),
('user', 'password'),
('student', 'student123');

-- Display all tables
SHOW TABLES;
