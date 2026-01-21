# Course Management System (Java OOP)

This repository contains an educational project developed for the **PL2 (Programming Language 2)** course using **Java** with an Object-Oriented Programming (OOP) design.

The system represents a basic **Course Management System** where students and instructors can log in and perform actions according to their permissions and roles.

---

## 🎯 Project Objectives

The system demonstrates core OOP concepts including:

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interface-based design
- Class relationships (Association / Composition / Aggregation)

---

## 👥 User Roles

The system supports multiple types of users, each with different permissions:

### **1. Admin / Instructor**
- Login / Logout
- Manage courses (create / edit / delete)
- Manage student enrollments
- View course participants

### **2. Student**
- Login / Logout
- View course list
- Enroll into available courses
- Access enrolled course information

Each user type inherits from a base `User` class and overrides required behaviors using OOP concepts.

---

## 🔐 Authentication Flow

The system includes a simple **Login / Logout** mechanism:

- Username + Password check
- Role-based access control
- Session-like flow to maintain current logged user

---

## 🧬 Class Design Overview

Example classes involved:

User (Base Class)
│
├── Instructor (inherits User)
└── Student (inherits User)

Course
CourseManager
AuthenticationManager
PermissionHandler (optional)

yaml
Copy code

The system uses **OOP design** to separate responsibilities:

- `AuthenticationManager` → Handles login & logout
- `CourseManager` → Handles course operations
- `Instructor` & `Student` → Role-specific behaviors

---

## 📁 Project Structure

/src
│
├── main
│ └── java
│ ├── models/
│ ├── services/
│ ├── ui/
│ └── Main.java
|
└── README.md

yaml
Copy code

> Folder names may vary depending on your structure.

---

## 🛠️ Technologies Used

- **Java (OOP)**
- **JDK 17+ recommended**
- **CLI interface** or **Java Swing** (if GUI exists)

---

## ▶️ Usage / How to Run

### **Compile**
``bash
javac Main.java
Run
bash
Copy code
java Main
If using an IDE (recommended):

IntelliJ IDEA

Eclipse

VS Code with Java Extension

📚 Features Summary
Feature	Description
OOP Design	Full use of Java OOP principles
Authentication	Username & Password-based login
Permissions	Role-based actions for Instructor / Student
Course Management	Create, delete, view, enroll
User Handling	Separate behaviors per user type

🧪 Sample Scenario
Instructor logs in

Instructor creates courses

Student logs in

Student views available courses

Student enrolls in a course

Instructor views enrolled students

Users can log out anytime

📜 License
This project is for educational purposes only under the PL2 course.

✍️ Author
Name: Ahmed Sameh (or your GitHub username)

Course: PL2 – Programming Language 2

Language: Java OOP
