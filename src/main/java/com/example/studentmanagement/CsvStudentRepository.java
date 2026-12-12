package com.example.studentmanagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Stores records in a local UTF-8 CSV file. */
public class CsvStudentRepository implements StudentRepository {
    private static final String HEADER = "id,name,course,semester,email";
    private final Path file;

    public CsvStudentRepository(Path file) throws IOException {
        this.file = file;
        Path parent = file.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        if (Files.notExists(file)) {
            try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                writer.write(HEADER);
                writer.newLine();
            }
        }
    }

    @Override
    public List<Student> findAll() throws IOException {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line = reader.readLine(); // Skip the header.
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                List<String> fields = parseCsvLine(line);
                if (fields.size() != 5) {
                    throw new IOException("Invalid record in data file: " + line);
                }
                try {
                    students.add(new Student(
                            Integer.parseInt(fields.get(0)),
                            fields.get(1),
                            fields.get(2),
                            Integer.parseInt(fields.get(3)),
                            fields.get(4)));
                } catch (NumberFormatException ex) {
                    throw new IOException("Invalid numeric value in data file: " + line, ex);
                }
            }
        }
        return students;
    }

    @Override
    public Optional<Student> findById(int id) throws IOException {
        return findAll().stream().filter(student -> student.getId() == id).findFirst();
    }

    @Override
    public void save(Student student) throws IOException {
        List<Student> students = findAll();
        students.add(student);
        writeAll(students);
    }

    @Override
    public void update(Student updatedStudent) throws IOException {
        List<Student> students = findAll();
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == updatedStudent.getId()) {
                students.set(i, updatedStudent);
                found = true;
                break;
            }
        }
        if (!found) throw new IOException("Student record not found.");
        writeAll(students);
    }

    @Override
    public boolean deleteById(int id) throws IOException {
        List<Student> students = findAll();
        boolean removed = students.removeIf(student -> student.getId() == id);
        if (removed) writeAll(students);
        return removed;
    }

    private void writeAll(List<Student> students) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write(HEADER);
            writer.newLine();
            for (Student student : students) {
                writer.write(String.join(",",
                        Integer.toString(student.getId()),
                        escapeCsv(student.getName()),
                        escapeCsv(student.getCourse()),
                        Integer.toString(student.getSemester()),
                        escapeCsv(student.getEmail())));
                writer.newLine();
            }
        }
    }

    private String escapeCsv(String value) {
        String escaped = value.replace("\"", "\"\"");
        if (escaped.contains(",") || escaped.contains("\"") || escaped.contains("\n") || escaped.contains("\r")) {
            return "\"" + escaped + "\"";
        }
        return escaped;
    }

    /** Parses a single CSV row, including commas and escaped quotes inside quoted fields. */
    private List<String> parseCsvLine(String line) throws IOException {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean insideQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char current = line.charAt(i);
            if (current == '"') {
                if (insideQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    insideQuotes = !insideQuotes;
                }
            } else if (current == ',' && !insideQuotes) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(current);
            }
        }
        if (insideQuotes) throw new IOException("Unclosed quoted field in data file.");
        fields.add(field.toString());
        return fields;
    }
}
