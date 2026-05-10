# Access Control System

## Description
Basic Java + MySQL project using JDBC to store and retrieve user data.
Demonstrates basic CRUD operations and relational mapping using JDBC.

## Technologies
- Java
- MySQL
- JDBC

## Features
- Insert user using console input
- Assign role to user
- Fetch users from database
- Display user roles using JOIN query

## How to Run

1. Create database in MySQL:
```sql
CREATE DATABASE acs;
USE acs;
```

2. Create tables:
```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(100)
);

CREATE TABLE roles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50)
);

CREATE TABLE user_roles (
    user_id INT,
    role_id INT,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (role_id)  REFERENCES roles(id)
);
```

3. Insert default role:
```sql
INSERT INTO roles (role_name) VALUES ('Admin');
```

4. Run Java program and enter input, then view output in console

## Output Example
```
Users:
1 - Nemo

User Roles:
Nemo - Admin
```