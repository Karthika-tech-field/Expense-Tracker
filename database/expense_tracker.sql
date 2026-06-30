-- ============================================================
-- Expense Tracker Database Script
-- Database: expense_tracker
-- Author: College Mini Project
-- Description: Creates all tables with sample data
-- ============================================================

-- Step 1: Create and use the database
CREATE DATABASE IF NOT EXISTS expense_tracker;
USE expense_tracker;

-- ============================================================
-- TABLE: users
-- Stores user registration and login information
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    user_id     INT AUTO_INCREMENT PRIMARY KEY,   -- Unique user ID (auto increases)
    full_name   VARCHAR(100)  NOT NULL,            -- User's full name
    email       VARCHAR(100)  NOT NULL UNIQUE,     -- Email must be unique
    mobile      VARCHAR(15)   NOT NULL,            -- Mobile number
    username    VARCHAR(50)   NOT NULL UNIQUE,     -- Username must be unique
    password    VARCHAR(255)  NOT NULL,            -- Hashed password
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP -- When account was created
);

-- ============================================================
-- TABLE: income
-- Stores all income records for each user
-- ============================================================
CREATE TABLE IF NOT EXISTS income (
    income_id    INT AUTO_INCREMENT PRIMARY KEY,   -- Unique income record ID
    user_id      INT           NOT NULL,            -- Which user this income belongs to
    title        VARCHAR(100)  NOT NULL,            -- Income title/name
    category     VARCHAR(50)   NOT NULL,            -- Category (Salary, Business, etc.)
    amount       DECIMAL(10,2) NOT NULL,            -- Income amount (up to 10 digits, 2 decimal)
    income_date  DATE          NOT NULL,            -- Date of income
    description  TEXT,                             -- Optional description
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key: income must belong to a valid user
    CONSTRAINT fk_income_user FOREIGN KEY (user_id)
        REFERENCES users(user_id) ON DELETE CASCADE
);

-- Index on user_id for faster queries
CREATE INDEX idx_income_user ON income(user_id);
CREATE INDEX idx_income_date ON income(income_date);

-- ============================================================
-- TABLE: expense
-- Stores all expense records for each user
-- ============================================================
CREATE TABLE IF NOT EXISTS expense (
    expense_id    INT AUTO_INCREMENT PRIMARY KEY,  -- Unique expense record ID
    user_id       INT           NOT NULL,           -- Which user this expense belongs to
    title         VARCHAR(100)  NOT NULL,           -- Expense title/name
    category      VARCHAR(50)   NOT NULL,           -- Category (Food, Travel, etc.)
    amount        DECIMAL(10,2) NOT NULL,           -- Expense amount
    expense_date  DATE          NOT NULL,           -- Date of expense
    description   TEXT,                            -- Optional description
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key: expense must belong to a valid user
    CONSTRAINT fk_expense_user FOREIGN KEY (user_id)
        REFERENCES users(user_id) ON DELETE CASCADE
);

-- Index on user_id and date for faster queries
CREATE INDEX idx_expense_user ON expense(user_id);
CREATE INDEX idx_expense_date ON expense(expense_date);

-- ============================================================
-- SAMPLE DATA: Insert demo users
-- Password for all sample users: "password123"
-- (In real app, store hashed passwords)
-- ============================================================
INSERT INTO users (full_name, email, mobile, username, password) VALUES
('Rahul Sharma',  'rahul@example.com',  '9876543210', 'rahul',  'password123'),
('Priya Patel',   'priya@example.com',  '9876543211', 'priya',  'password123'),
('Admin User',    'admin@example.com',  '9876543212', 'admin',  'password123');

-- ============================================================
-- SAMPLE DATA: Income records for user rahul (user_id = 1)
-- ============================================================
INSERT INTO income (user_id, title, category, amount, income_date, description) VALUES
(1, 'Monthly Salary',       'Salary',      55000.00, '2024-06-01', 'June month salary from company'),
(1, 'Freelance Project',    'Freelancing', 15000.00, '2024-06-10', 'Website development for client'),
(1, 'Gift from Parents',    'Gift',        5000.00,  '2024-06-15', 'Birthday gift money'),
(1, 'Business Profit',      'Business',    8000.00,  '2024-06-20', 'Side business income'),
(1, 'Monthly Salary',       'Salary',      55000.00, '2024-05-01', 'May month salary from company'),
(1, 'Freelance Design',     'Freelancing', 10000.00, '2024-05-12', 'Logo design project');

-- ============================================================
-- SAMPLE DATA: Expense records for user rahul (user_id = 1)
-- ============================================================
INSERT INTO expense (user_id, title, category, amount, expense_date, description) VALUES
(1, 'Grocery Shopping',     'Food',          3500.00, '2024-06-02', 'Monthly grocery from supermarket'),
(1, 'Auto Rickshaw',        'Travel',         800.00, '2024-06-03', 'Daily commute this week'),
(1, 'New Shirt',            'Shopping',      1200.00, '2024-06-05', 'Bought casual shirt online'),
(1, 'Online Course',        'Education',     2500.00, '2024-06-07', 'Java programming course on Udemy'),
(1, 'Doctor Visit',         'Medical',       1500.00, '2024-06-08', 'General health checkup'),
(1, 'Movie Tickets',        'Entertainment',  800.00, '2024-06-09', 'Weekend movie with friends'),
(1, 'Electricity Bill',     'Bills',         1800.00, '2024-06-11', 'Monthly electricity bill'),
(1, 'Restaurant Dinner',    'Food',          2000.00, '2024-06-14', 'Family dinner at restaurant'),
(1, 'Petrol',               'Travel',        1200.00, '2024-06-15', 'Bike fuel for month'),
(1, 'Mobile Recharge',      'Bills',          699.00, '2024-06-18', 'Monthly mobile plan'),
(1, 'Grocery Shopping',     'Food',          2800.00, '2024-05-03', 'May grocery shopping'),
(1, 'Bus Ticket',           'Travel',         450.00, '2024-05-10', 'Intercity travel');

-- ============================================================
-- SAMPLE DATA: Income for user priya (user_id = 2)
-- ============================================================
INSERT INTO income (user_id, title, category, amount, income_date, description) VALUES
(2, 'Monthly Salary',    'Salary',      45000.00, '2024-06-01', 'June salary'),
(2, 'Tuition Income',    'Freelancing',  8000.00, '2024-06-15', 'Teaching tuition classes');

-- SAMPLE DATA: Expense for user priya (user_id = 2)
INSERT INTO expense (user_id, title, category, amount, expense_date, description) VALUES
(2, 'Food Order',        'Food',        1200.00, '2024-06-04', 'Swiggy food order'),
(2, 'Netflix',           'Entertainment', 500.00, '2024-06-05', 'Monthly Netflix subscription'),
(2, 'Books',             'Education',   2000.00, '2024-06-10', 'Study books');

-- ============================================================
-- Verification: Show row counts for each table
-- ============================================================
SELECT 'users'   AS table_name, COUNT(*) AS row_count FROM users
UNION ALL
SELECT 'income'  AS table_name, COUNT(*) AS row_count FROM income
UNION ALL
SELECT 'expense' AS table_name, COUNT(*) AS row_count FROM expense;
