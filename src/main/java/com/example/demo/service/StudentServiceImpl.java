package com.example.demo.service;
import com.example.demo.dto.request.StudentRequest;
import com.example.demo.repository.IStudentRepository;
import com.example.demo.table.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private IStudentRepository studentRepository;

    @Override
    public Student createStudent(StudentRequest student) {
        // nhận request về map qua object mới rồi save
        Student studentCreate = new Student();
        // nghiên cứu dung lệnh map giữa 2 opject
        studentCreate.setName(student.getName());
        return studentRepository.save(studentCreate);
    }

    @Override
    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student updateStudent(Long id, StudentRequest student) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        //dùng lệnh map ở đây
        existing.setName(student.getName());
        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}

