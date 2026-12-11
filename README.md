# EduNexus – Student Management System

## About the Project

I developed EduNexus as a Java-based Student Management System to practice and improve my programming and database management skills.

Through this project, I created an application that allows an administrator to manage student records easily. It supports adding, updating, deleting, and searching student information.

While developing EduNexus, I worked with Java, JDBC, and MySQL and gained practical experience in connecting Java applications with databases, performing CRUD operations, handling exceptions, and implementing input validation.

This project helped me understand how different Java classes and database operations work together in a real-world application.

## Features

- Admin login with credential verification.
- Add new student records.
- Update existing student information.
- Delete student records.
- Search students by ID, name, and course.
- Display all registered students.
- Sort student records by name and age.
- View total student count.
- Generate course-wise student statistics.
- Dashboard displaying student and course information.
- Input validation for student name, age, email, and phone number.
- Prevent duplicate email registration using database constraints.

## Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** Eclipse
- **Database Tool:** MySQL Workbench

## Concepts Applied

- Object-Oriented Programming (OOP)
- Classes and Objects
- Constructors, Getters and Setters
- Exception Handling
- Collections and Control Statements
- CRUD Operations
- PreparedStatement and ResultSet
- Input Validation
- SQL Queries and Constraints

## Project Structure

I organized the project into separate packages to keep the code clean and easy to maintain.

```text
EduNexus/
│
├── src/
│   ├── database/
│   │   └── dbConnection.java
│   │
│   ├── model/
│   │   └── Student.java
│   │
│   ├── dao/
│   │   ├── StudentDAO.java
│   │   └── AdminDAO.java
│   │
│   ├── service/
│   │   └── StudentService.java
│   │
│   └── main/
│       ├── EduNexus.java
│       ├── AdminLogin.java
│       └── dashboard.java
│
├── config/
│   └── db.properties
│
├── .gitignore
└── README.md
```

### Package Description

- **database:** Handles MySQL database connectivity.
- **model:** Contains the Student class and its attributes.
- **dao:** Handles database operations such as adding, updating, deleting, and searching student records.
- **service:** Handles student input validation and registration.
- **main:** Contains the application entry point, admin login, and dashboard.
- **config:** Stores database connection settings.

## Database Setup

To run this project, follow these steps:

**1. Create the database**

Open MySQL Workbench and execute:

```sql
CREATE DATABASE edunexus;
USE edunexus;
```

**2. Create the students table**

```sql
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(10),
    course VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    address VARCHAR(255),
    admission_date DATE DEFAULT (CURRENT_DATE),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**3. Create the admin table**

```sql
CREATE TABLE admin (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);
```

Insert your own admin login credentials into the table before running the application.

**4. Configure database connection**

Create a local `config/db.properties` file with the following details:

```properties
db.url=jdbc:mysql://localhost:3306/edunexus
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

Replace the password with your own MySQL password.

**5. Configure JDBC**

Add the MySQL Connector/J library to the project's build path.

**6. Run the application**

Run `EduNexus.java` as a Java Application from Eclipse.

## What I Learned

Developing EduNexus helped me gain practical experience in:

- Connecting Java applications with MySQL using JDBC.
- Implementing CRUD operations using SQL queries.
- Organizing Java code using packages and classes.
- Applying OOP concepts in application development.
- Handling exceptions and validating user input.
- Working with PreparedStatement and ResultSet.
- Debugging errors and improving application functionality.

This project gave me a better understanding of how Java and database technologies work together to build applications.