-- CineBook database setup
-- Run once (safe to run again): Get-Content database\schema.sql | mysql -u root -p

CREATE DATABASE IF NOT EXISTS cinebook;
USE cinebook;

-- IDs are given by the Java program (Repository.nextId()), so no AUTO_INCREMENT.
CREATE TABLE IF NOT EXISTS customers (
    customer_id INT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    email       VARCHAR(100) NOT NULL,
    phone       VARCHAR(20),
    UNIQUE KEY uq_customers_email (email)
);

CREATE TABLE IF NOT EXISTS bookings (
    booking_id  INT PRIMARY KEY,
    customer_id INT NOT NULL,
    show_id     INT NOT NULL,
    tickets     INT NOT NULL,
    amount      DOUBLE NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- One row per booked seat. The PRIMARY KEY stops the same seat being booked twice in the database too.
CREATE TABLE IF NOT EXISTS booked_seats (
    show_id    INT NOT NULL,
    seat_no    INT NOT NULL,
    booking_id INT NOT NULL,
    PRIMARY KEY (show_id, seat_no),
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id)
);
