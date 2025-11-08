package com.example.demo.controller;
import com.example.demo.dto.request.StudentRequest;
import com.example.demo.service.StudentService;
import com.example.demo.table.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Create
    @PostMapping
    public Student create(@RequestBody StudentRequest student) {
        return studentService.createStudent(student);
    }

    // Get 1
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return studentService.getStudent(id);
    }

    // Get List
    @GetMapping
    public List<Student> getAll() {
        return studentService.getAllStudents();
    }

    // Update
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody StudentRequest student) {
        return studentService.updateStudent(id, student);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Deleted successfully!";
    }
}

