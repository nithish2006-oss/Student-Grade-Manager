# Student Grade Manager

A Java console application that stores student details in MySQL using JDBC and calculates averages and letter grades.

## Features
- Add students with name, email and three subject marks
- List students with average and grade
- Delete a student by ID
- Prepared statements, input validation (name, email, marks) and duplicate-email handling

## Requirements
- JDK 17+
- Maven
- MySQL 8+

## Project structure
```
student-grade-manager/
├── pom.xml
├── schema.sql
└── src/main/java/com/nithish/StudentGradeManager.java
```

## Run
1. Execute `schema.sql` in MySQL (`mysql -u root -p < schema.sql`).
2. Set database environment variables if needed:
   - `DB_URL=jdbc:mysql://localhost:3306/student_manager`
   - `DB_USER=root`
   - `DB_PASSWORD=your_password`
3. From this folder run:
   ```
   mvn compile exec:java
   ```

## Grade scale
A+ >= 90, A >= 80, B >= 70, C >= 60, D >= 50, otherwise F.

This is a portfolio project; test with sample records before using real student data.
