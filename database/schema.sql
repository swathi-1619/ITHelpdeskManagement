-- IT Helpdesk Management System - database schema (MySQL 8)
-- Run:  mysql -u root -p < database/schema.sql

CREATE DATABASE IF NOT EXISTS it_helpdesk_db;
USE it_helpdesk_db;

CREATE TABLE IF NOT EXISTS users (
    user_id      INT AUTO_INCREMENT PRIMARY KEY,
    full_name    VARCHAR(100) NOT NULL,
    username     VARCHAR(50)  NOT NULL UNIQUE,
    email        VARCHAR(100) NOT NULL UNIQUE,
    password     VARCHAR(100) NOT NULL,
    role         ENUM('EMPLOYEE','ENGINEER','ADMIN') NOT NULL,
    department   VARCHAR(100),
    phone_number VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS tickets (
    ticket_id             INT AUTO_INCREMENT PRIMARY KEY,
    employee_id           INT NOT NULL,
    title                 VARCHAR(255) NOT NULL,
    description           VARCHAR(1000) NOT NULL,
    category              ENUM('HARDWARE','SOFTWARE','NETWORK','EMAIL','ACCESS','OTHER') NOT NULL,
    priority              ENUM('LOW','MEDIUM','HIGH','CRITICAL') NOT NULL,
    status                ENUM('OPEN','ASSIGNED','IN_PROGRESS','RESOLVED','CLOSED','REOPENED') NOT NULL,
    assigned_engineer_id  INT NULL,
    resolution            VARCHAR(1000) NULL,
    created_at            TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at            TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    employee_confirmed_at TIMESTAMP NULL,
    admin_notified        BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_ticket_employee FOREIGN KEY (employee_id)          REFERENCES users(user_id),
    CONSTRAINT fk_ticket_engineer FOREIGN KEY (assigned_engineer_id) REFERENCES users(user_id)
);

-- Sample users for testing only (the app compares passwords as plain text).
-- Change or remove these before using the project anywhere real.
INSERT INTO users (full_name, username, email, password, role, department, phone_number) VALUES
('Test Employee', 'employee1', 'employee1@example.com', 'employee123', 'EMPLOYEE', 'Finance', '9000000001'),
('Test Engineer', 'engineer1', 'engineer1@example.com', 'engineer123', 'ENGINEER', 'IT Support', '9000000002'),
('Test Admin',    'admin1',    'admin1@example.com',    'admin123',    'ADMIN',    'IT Admin',   '9000000003');
