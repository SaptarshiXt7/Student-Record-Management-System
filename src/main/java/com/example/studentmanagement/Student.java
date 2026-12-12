package com.example.studentmanagement;

/** Represents one student's academic record. */
public class Student {
    private final int id;
    private String name;
    private String course;
    private int semester;
    private String email;

    public Student(int id, String name, String course, int semester, String email) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.semester = semester;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getSemester() { return semester; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setSemester(int semester) { this.semester = semester; }
    public void setEmail(String email) { this.email = email; }
}
