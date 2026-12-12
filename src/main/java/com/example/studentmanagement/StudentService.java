package com.example.studentmanagement;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/** Contains application rules and validation for student records. */
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() throws IOException {
        return repository.findAll().stream()
                .sorted(Comparator.comparingInt(Student::getId))
                .toList();
    }

    public Optional<Student> getStudent(int id) throws IOException {
        return repository.findById(id);
    }

    public void addStudent(Student student) throws IOException {
        validate(student);
        if (repository.findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("A student with this ID already exists.");
        }
        boolean emailExists = repository.findAll().stream()
                .anyMatch(existing -> existing.getEmail().equalsIgnoreCase(student.getEmail()));
        if (emailExists) throw new IllegalArgumentException("This email address is already registered.");
        repository.save(student);
    }

    public void updateStudent(Student student) throws IOException {
        validate(student);
        if (repository.findById(student.getId()).isEmpty()) {
            throw new IllegalArgumentException("No student found with this ID.");
        }
        boolean emailUsedByAnotherStudent = repository.findAll().stream()
                .anyMatch(existing -> existing.getId() != student.getId()
                        && existing.getEmail().equalsIgnoreCase(student.getEmail()));
        if (emailUsedByAnotherStudent) {
            throw new IllegalArgumentException("Another student is already using this email address.");
        }
        repository.update(student);
    }

    public boolean deleteStudent(int id) throws IOException {
        if (id <= 0) throw new IllegalArgumentException("Student ID must be a positive number.");
        return repository.deleteById(id);
    }

    public List<Student> searchStudents(String query) throws IOException {
        String search = query.trim().toLowerCase(Locale.ROOT);
        if (search.isEmpty()) throw new IllegalArgumentException("Search text cannot be empty.");
        return repository.findAll().stream()
                .filter(student -> student.getName().toLowerCase(Locale.ROOT).contains(search)
                        || student.getCourse().toLowerCase(Locale.ROOT).contains(search)
                        || student.getEmail().toLowerCase(Locale.ROOT).contains(search)
                        || Integer.toString(student.getId()).equals(search))
                .sorted(Comparator.comparingInt(Student::getId))
                .toList();
    }

    private void validate(Student student) {
        if (student.getId() <= 0) throw new IllegalArgumentException("Student ID must be positive.");
        if (student.getName() == null || student.getName().isBlank()) {
            throw new IllegalArgumentException("Student name is required.");
        }
        if (student.getCourse() == null || student.getCourse().isBlank()) {
            throw new IllegalArgumentException("Course name is required.");
        }
        if (student.getSemester() < 1 || student.getSemester() > 8) {
            throw new IllegalArgumentException("Semester must be between 1 and 8.");
        }
        if (student.getEmail() == null
                || !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
    }
}
