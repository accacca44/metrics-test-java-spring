-- Create users table
CREATE TABLE users (
    id serial primary key,
    full_name varchar(255),
    email varchar(255)
);

-- Insert one user
INSERT INTO users (full_name, email) VALUES ('John Doe', 'john.doe@example.com');

-- Create cars table with a foreign key reference to users
CREATE TABLE cars (
    id serial primary key,
    make varchar(255),
    model varchar(255),
    price integer,
    mileage integer,
    year_of_manufacture integer,
    phone_number varchar(32)
);

-- Insert one car associated with the user
INSERT INTO cars (make, model, price, mileage, year_of_manufacture, phone_number)
VALUES ('Toyota', 'Camry', 25000, 50000, 2020, '123-456-7890');

-- Query to verify the data in users and cars tables
SELECT * FROM users;
SELECT * FROM cars;
