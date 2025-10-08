-- Database: H2
-- This is H2 database syntax
DROP TABLE IF EXISTS students;

CREATE TABLE IF NOT EXISTS students (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    date_of_birth DATE,
    age INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
