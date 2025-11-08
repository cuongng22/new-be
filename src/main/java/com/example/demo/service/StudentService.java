package com.example.demo.service;

import com.example.demo.dto.request.StudentRequest;
import com.example.demo.table.Student;

import java.util.List;

public interface StudentService {
    Student createStudent(StudentRequest student);

    Student getStudent(Long id);

    List<Student> getAllStudents();

    Student updateStudent(Long id, StudentRequest student);

    void deleteStudent(Long id);
}
