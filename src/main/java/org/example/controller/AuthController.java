package org.example.controller;

import org.example.model.DormitoryStaff;
import org.example.model.Student;
import org.example.service.DormitoryStaffService;
import org.example.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final StudentService studentService;
    private final DormitoryStaffService dormitoryStaffService;

    public AuthController(StudentService studentService, DormitoryStaffService dormitoryStaffService) {
        this.studentService = studentService;
        this.dormitoryStaffService = dormitoryStaffService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        try {
            // Проверяем студента
            Student student = studentService.getStudentByEmailAndPassword(request.getEmail(), request.getPassword());
            if (student != null) {
                return "STUDENT";
            }

            // Проверяем персонал
            DormitoryStaff staff = dormitoryStaffService.getDormitoryStaffByEmailAndPassword(request.getEmail(), request.getPassword());
            if (staff != null) {
                return "ADMIN";
            }

            return "INVALID";
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка при авторизации: " + e.getMessage());
        }
    }

    @PostMapping("/register")
    public String register(@RequestBody DormitoryStaff staff) {
        try {
            boolean success = dormitoryStaffService.addDormitoryStaff(staff);
            return success ? "OK" : "ERROR";
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка при регистрации: " + e.getMessage());
        }
    }

    /* DTO для логина */
    public static class LoginRequest {
        private String email;
        private String password;

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}