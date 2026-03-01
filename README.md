# Student Management System

This is a console-based Student Management System developed using Java and MySQL.

## Features
- Add Student
- View Students
- Search Student by ID
- Update Student
- Delete Student

## Technologies Used
- Java
- JDBC
- MySQL

## Database Table
CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    age INT
);

## How to Run
1. Install Java and MySQL
2. Create database named student_db
3. Update database username and password in DBConnection.java
4. Compile the program:
   javac -cp ".;lib/mysql-connector-j-8.0.33.jar" *.java
5. Run the program:
   java -cp ".;lib/mysql-connector-j-8.0.33.jar" StudentApp

## Learning Outcome
- Java basics
- JDBC connectivity
- CRUD operations
- MySQL database handling