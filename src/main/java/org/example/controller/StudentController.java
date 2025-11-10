package org.example.controller;

import org.example.model.Student;
import org.example.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService = new StudentService();

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

    @PostMapping
    public boolean addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @PutMapping
    public boolean updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/{id}")
    public boolean deleteStudent(@PathVariable int id) {
        return studentService.deleteStudent(id);
    }

    @GetMapping("/search")
    public Student getStudentByEmailAndPassword(
            @RequestParam String email,
            @RequestParam String password) {
        return studentService.getStudentByEmailAndPassword(email, password);
    }

    @GetMapping("/last")
    public int findLastStudentId() {
        return studentService.findLast();
    }
}