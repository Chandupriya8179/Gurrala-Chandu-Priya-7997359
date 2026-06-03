CREATE DATABASE StudentDB;
USE StudentDB;
CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT,
    course VARCHAR(100)
);
INSERT INTO students VALUES
(1, 'Priya', 21, 'Java');
SELECT * FROM students;