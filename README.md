# 🎓 Student Grade Manager

A Java-based console application that helps manage student records and academic marks using **MySQL and JDBC**. This project demonstrates database connectivity, CRUD operations, and Java application development using Maven.

## 📌 Project Overview

Student Grade Manager is a simple and user-friendly console application designed to manage student information and their academic marks.

It allows users to add new student records, view all registered students, and delete student records through an interactive menu.

## ✨ Features

- ➕ Add new student records
- 📋 View all registered students
- 🗑️ Delete student records using Student ID
- 🗄️ Store student information in MySQL database
- 🔗 Connect Java with MySQL using JDBC
- ⚡ Maven-based project management
- ✅ Input validation and database operations

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Database management |
| JDBC | Database connectivity |
| Maven | Dependency management |
| SQL | Database operations |
| Git & GitHub | Version control |

## 📂 Project Structure

```text
Student-Grade-Manager/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── nithish/
│                   └── StudentGradeManager.java
│
├── pom.xml
├── schema.sql
├── README.md
└── .gitignore
```

## ⚙️ Prerequisites

Before running this project, install:

- Java JDK 17 or higher
- Apache Maven
- MySQL Server 8.0 or higher
- Git

## 🚀 Installation & Setup

### 1. Clone the repository

```bash
git clone https://github.com/nithish2006-oss/Student-Grade-Manager.git
```

### 2. Navigate to the project directory

```bash
cd Student-Grade-Manager
```

### 3. Configure MySQL

- Start your MySQL server.
- Create the database and table using the provided `schema.sql` file.
- Update the database connection URL, username, and password in the Java source code to match your MySQL configuration.

**Important:** Never upload your actual database password to GitHub.

### 4. Build the project

```bash
mvn clean compile
```

### 5. Run the application

```bash
mvn exec:java
```

## 💻 Application Menu

```text
=== STUDENT GRADE MANAGER ===

1. Add student
2. View all students
3. Delete student
0. Exit

Choose:
```

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Java programming and object-oriented concepts
- MySQL database design
- JDBC connectivity
- CRUD operations
- Maven project management
- Git and GitHub version control

## 🔮 Future Enhancements

- Update student information
- Calculate total marks and average
- Generate student grade reports
- Add a graphical user interface
- Implement Spring Boot REST APIs

## 👨‍💻 Developer

**Nithish K.S**

Java Developer | Python Developer | Data Analyst

- GitHub: https://github.com/nithish2006-oss
- Portfolio:  https://nithish2006-oss.github.io/Nithish-Portfolio-/

---

⭐ If you find this project useful, feel free to explore the repository!
