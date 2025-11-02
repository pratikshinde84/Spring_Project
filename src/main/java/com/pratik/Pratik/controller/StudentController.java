package com.pratik.Pratik.controller;

import com.pratik.Pratik.model.Student;
import com.pratik.Pratik.repositary.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PutMapping
    public Student updateStudent(@RequestBody Student student) {
        if (studentRepository.existsById(student.getId())) {
            return studentRepository.save(student);
        }
        return null;
    }

    @DeleteMapping
    public String deleteStudent(@RequestBody Student student) {
        if (studentRepository.existsById(student.getId())) {
            studentRepository.deleteById(student.getId());
            return "Deleted successfully!";
        }
        return "Student not found!";
    }
}
