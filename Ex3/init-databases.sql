-- Run with psql -U postgres -f init-databases.sql
CREATE DATABASE user_db;
CREATE DATABASE inventory_db;

\c user_db
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    full_name VARCHAR(150) NOT NULL
);

INSERT INTO users (username, email, full_name)
VALUES
    ('nguyenvana', 'vana@example.com', 'Nguyen Van A'),
    ('tranthib', 'thib@example.com', 'Tran Thi B')
ON CONFLICT DO NOTHING;

\c inventory_db
CREATE TABLE IF NOT EXISTS products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    sku VARCHAR(100) NOT NULL UNIQUE,
    stock_quantity INTEGER NOT NULL
);

INSERT INTO products (name, sku, stock_quantity)
VALUES
    ('Laptop Dell XPS', 'SKU-DELL-001', 20),
    ('Chuot Logitech MX', 'SKU-LOGI-002', 55)
ON CONFLICT DO NOTHING;
