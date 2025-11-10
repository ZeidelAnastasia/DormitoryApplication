package org.example.controller;

import org.example.model.DormitoryStaff;
import org.example.model.Student;
import org.example.service.DormitoryStaffService;
import org.example.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // Проверка студента
            Student student = studentService.getStudentByEmailAndPassword(request.getEmail(), request.getPassword());
            if (student != null) {
                return ResponseEntity.ok(new LoginResponse("STUDENT", student));
            }

            // Проверка персонала
            DormitoryStaff staff = dormitoryStaffService.getDormitoryStaffByEmailAndPassword(request.getEmail(), request.getPassword());
            if (staff != null) {
                return ResponseEntity.ok(new LoginResponse("ADMIN", staff));
            }

            // Неверные данные
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Неверный email или пароль");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка при авторизации: " + e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody DormitoryStaff staff) {
        try {
            boolean success = dormitoryStaffService.addDormitoryStaff(staff);
            if (success)
                return ResponseEntity.ok("OK");
            else
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Не удалось добавить сотрудника");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка при регистрации: " + e.getMessage());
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

    /* DTO для ответа */
    public static class LoginResponse {
        private String role;
        private Object user;

        public LoginResponse(String role, Object user) {
            this.role = role;
            this.user = user;
        }

        public String getRole() { return role; }
        public Object getUser() { return user; }
    }
}