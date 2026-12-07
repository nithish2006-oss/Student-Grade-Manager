package com.nithish;

import java.sql.*;
import java.util.Scanner;

public class StudentGradeManager {
    private static final String URL = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/student_manager");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASS = System.getenv().getOrDefault("DB_PASSWORD", "");
    private static final String EMAIL_REGEX = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$";

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private static String grade(double average) {
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F";
    }

    private static void addStudent(Scanner sc) throws SQLException {
        System.out.print("Student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty() || name.length() > 100) {
            System.out.println("Name must be 1-100 characters.");
            return;
        }

        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        if (email.length() > 150 || !email.matches(EMAIL_REGEX)) {
            System.out.println("Please enter a valid email address.");
            return;
        }

        double[] marks = new double[3];
        for (int i = 0; i < 3; i++) {
            while (true) {
                System.out.print("Subject " + (i + 1) + " mark (0-100): ");
                try {
                    marks[i] = Double.parseDouble(sc.nextLine().trim());
                    if (marks[i] >= 0 && marks[i] <= 100) break;
                } catch (NumberFormatException ignored) { }
                System.out.println("Enter a valid mark between 0 and 100.");
            }
        }

        String sql = "INSERT INTO students(name,email,mark1,mark2,mark3) VALUES(?,?,?,?,?)";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            for (int i = 0; i < 3; i++) ps.setDouble(i + 3, marks[i]);
            ps.executeUpdate();
            System.out.println("Student saved successfully.");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("A student with that email already exists.");
        }
    }

    private static void listStudents() throws SQLException {
        String sql = "SELECT id, name, email, mark1, mark2, mark3 FROM students ORDER BY id DESC";
        try (Connection c = connect(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.printf("%-5s %-22s %-28s %-8s %-8s %-8s %-9s %-6s%n",
                    "ID", "NAME", "EMAIL", "MARK 1", "MARK 2", "MARK 3", "AVERAGE", "GRADE");
            boolean any = false;
            while (rs.next()) {
                any = true;
                double a = rs.getDouble("mark1"), b = rs.getDouble("mark2"), d = rs.getDouble("mark3");
                double avg = (a + b + d) / 3.0;
                System.out.printf("%-5d %-22s %-28s %-8.1f %-8.1f %-8.1f %-9.1f %-6s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getString("email"), a, b, d, avg, grade(avg));
            }
            if (!any) System.out.println("No students found.");
        }
    }

    private static void deleteStudent(Scanner sc) throws SQLException {
        System.out.print("Student ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement("DELETE FROM students WHERE id=?")) {
            ps.setInt(1, id);
            int count = ps.executeUpdate();
            System.out.println(count == 1 ? "Student deleted." : "No student found with that ID.");
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== STUDENT GRADE MANAGER ===");
                System.out.println("1. Add student\n2. View all students\n3. Delete student\n0. Exit");
                System.out.print("Choose: ");
                if (!sc.hasNextLine()) return;
                String choice = sc.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> addStudent(sc);
                        case "2" -> listStudents();
                        case "3" -> deleteStudent(sc);
                        case "0" -> { System.out.println("Goodbye!"); return; }
                        default -> System.out.println("Choose 0, 1, 2 or 3.");
                    }
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                    System.out.println("Check MySQL is running and DB_URL / DB_USER / DB_PASSWORD are correct.");
                }
            }
        }
    }
}
