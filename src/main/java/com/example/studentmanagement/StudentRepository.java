package com.example.studentmanagement;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/** Defines the operations used to store and retrieve student records. */
public interface StudentRepository {
    List<Student> findAll() throws IOException;
    Optional<Student> findById(int id) throws IOException;
    void save(Student student) throws IOException;
    void update(Student student) throws IOException;
    boolean deleteById(int id) throws IOException;
}
