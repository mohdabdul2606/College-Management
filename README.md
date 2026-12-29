# College Management System

A console-based College Management System developed using Core Java. The application provides separate modules for managing college administration, staff, and students.

## Features

### Admin Module
- Student management
- Staff management
- Marks management
- Fee management

### Staff Module
- Staff login
- View personal details
- View salary payment history

### Student Module
- Student login
- View student details

## Technologies Used
- Java
- Object-Oriented Programming
- Java Collections / Linked Lists
- File Handling
- Data Persistence using Text Files

## Project Structure

```text
CollegeManagement/
├── src/
│   ├── Admin/
│   ├── Staff/
│   ├── Student/
│   └── Main.java
├── data/
│   ├── Staff/
│   └── Student/
├── .gitignore
└── README.md
```

## How to Run

Compile the Java source files:

```bash
javac -d out src/Main.java src/Admin/*.java src/Staff/*.java src/Student/*.java
```

Run the application:

```bash
java -cp out Main
```

## Project Status

Core Admin, Staff, and Student modules are being developed as part of this project.