package com.example.studentmanagement;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

/** Console entry point for the Student Record Management System. */
public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final StudentService service;

    private Main(StudentService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        Path dataFile = Path.of("data", "students.csv");
        try {
            StudentRepository repository = new CsvStudentRepository(dataFile);
            new Main(new StudentService(repository)).start();
        } catch (IOException ex) {
            System.err.println("Unable to start the application: " + ex.getMessage());
        }
    }

    private void start() {
        System.out.println("========================================");
        System.out.println("       STUDENT RECORD MANAGEMENT       ");
        System.out.println("========================================");
        boolean running = true;
        while (running) {
            showMenu();
            String choice = readLine("Choose an option: ");
            try {
                switch (choice) {
                    case "1" -> addStudent();
                    case "2" -> viewAllStudents();
                    case "3" -> searchStudent();
                    case "4" -> updateStudent();
                    case "5" -> deleteStudent();
                    case "0" -> {
                        running = false;
                        System.out.println("Application closed. Thank you.");
                    }
                    default -> System.out.println("Please select a valid menu option.");
                }
            } catch (IOException ex) {
                System.out.println("A file operation could not be completed: " + ex.getMessage());
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
            System.out.println();
        }
        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("0. Exit");
    }

    private void addStudent() throws IOException {
        System.out.println("\n-- Add Student --");
        Student student = readStudentDetails(readPositiveInt("Student ID: "));
        service.addStudent(student);
        System.out.println("Student record added successfully.");
    }

    private void viewAllStudents() throws IOException {
        System.out.println("\n-- Student Records --");
        List<Student> students = service.getAllStudents();
        printStudents(students);
    }

    private void searchStudent() throws IOException {
        String query = readLine("Enter student ID, name, course or email: ");
        List<Student> results = service.searchStudents(query);
        if (results.isEmpty()) System.out.println("No matching student was found.");
        else printStudents(results);
    }

    private void updateStudent() throws IOException {
        System.out.println("\n-- Update Student --");
        int id = readPositiveInt("Enter the ID of the student to update: ");
        service.getStudent(id).orElseThrow(
                () -> new IllegalArgumentException("No student found with this ID."));
        System.out.println("Enter the updated details:");
        Student updated = readStudentDetails(id);
        service.updateStudent(updated);
        System.out.println("Student record updated successfully.");
    }

    private void deleteStudent() throws IOException {
        int id = readPositiveInt("Enter the ID of the student to delete: ");
        if (service.deleteStudent(id)) System.out.println("Student record deleted successfully.");
        else System.out.println("No student found with this ID.");
    }

    private Student readStudentDetails(int id) {
        String name = readLine("Name: ");
        String course = readLine("Course: ");
        int semester = readPositiveInt("Semester (1-8): ");
        String email = readLine("Email: ");
        return new Student(id, name, course, semester, email);
    }

    private int readPositiveInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                int number = Integer.parseInt(value);
                if (number > 0) return number;
            } catch (NumberFormatException ignored) {
                // Ask again when the input is not a whole number.
            }
            System.out.println("Please enter a positive whole number.");
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private void printStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No student records are available.");
            return;
        }
        System.out.printf("%-8s %-22s %-18s %-10s %-28s%n", "ID", "NAME", "COURSE", "SEMESTER", "EMAIL");
        System.out.println("-----------------------------------------------------------------------------------------------");
        for (Student student : students) {
            System.out.printf("%-8d %-22s %-18s %-10d %-28s%n",
                    student.getId(), abbreviate(student.getName(), 21),
                    abbreviate(student.getCourse(), 17), student.getSemester(),
                    abbreviate(student.getEmail(), 27));
        }
    }

    private String abbreviate(String value, int maxLength) {
        if (value.length() <= maxLength) return value;
        return value.substring(0, maxLength - 3) + "...";
    }
}
