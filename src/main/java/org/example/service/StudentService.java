package org.example.service;


import org.example.db.DatabaseUtil;
import org.example.model.Student;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setBirthDate(rs.getDate("birth_date"));
                student.setFaculty(rs.getString("faculty"));
                student.setCourse(rs.getInt("course"));
                student.setPhoneNumber(rs.getString("phone_number"));
                student.setEmail(rs.getString("email"));
                student.setGender(rs.getString("gender"));
                student.setPassword(rs.getString("password_"));
                student.setGroup(rs.getString("group"));
                student.setPatronymic(rs.getString("patronymic"));
                student.setRoomId(rs.getInt("room_id"));
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public Student getStudentById(int studentId) {
        Student student = null;
        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setBirthDate(rs.getDate("birth_date"));
                student.setFaculty(rs.getString("faculty"));
                student.setCourse(rs.getInt("course"));
                student.setPhoneNumber(rs.getString("phone_number"));
                student.setEmail(rs.getString("email"));
                student.setGender(rs.getString("gender"));
                student.setPassword(rs.getString("password_"));
                student.setGroup(rs.getString("group_"));
                student.setPatronymic(rs.getString("patronymic"));
                student.setRoomId(rs.getInt("room_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }

    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (first_name, last_name, birth_date, faculty, course, phone_number, email, gender, password_,group, patronymic, room_id, benefit_id) VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?,?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

//            pstmt.setInt(1, student.getStudentId());
            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setDate(3, student.getBirthDate());
            pstmt.setString(4, student.getFaculty());
            pstmt.setInt(5, student.getCourse());
            pstmt.setString(6, student.getPhoneNumber());
            pstmt.setString(7, student.getEmail());
            pstmt.setString(8, student.getGender());
            pstmt.setString(9, student.getPassword());
            pstmt.setString(10,student.getGroup());
            pstmt.setString(11,student.getPatronymic());
            pstmt.setInt(12, student.getRoomId());
            pstmt.setInt(13, student.getBenefitId());
            System.out.println(student.getBenefitId());
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET first_name = ?, last_name = ?, birth_date = ?, faculty = ?, course = ?, phone_number = ?, email = ?, gender = ?, password_ = ?,group =?,patronymic=?, room_id = ? WHERE student_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setDate(3, student.getBirthDate());
            pstmt.setString(4, student.getFaculty());
            pstmt.setInt(5, student.getCourse());
            pstmt.setString(6, student.getPhoneNumber());
            pstmt.setString(7, student.getEmail());
            pstmt.setString(8, student.getGender());
            pstmt.setString(9, student.getPassword());
            pstmt.setString(10,student.getGroup());
            pstmt.setString(11,student.getPatronymic());
            pstmt.setInt(12, student.getRoomId());
            pstmt.setInt(13, student.getStudentId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Student> findStudentsByField(String fieldName, String value) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE " + fieldName + " LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + value + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setBirthDate(rs.getDate("birth_date"));
                student.setFaculty(rs.getString("faculty"));
                student.setCourse(rs.getInt("course"));
                student.setPhoneNumber(rs.getString("phone_number"));
                student.setEmail(rs.getString("email"));
                student.setGender(rs.getString("gender"));
                student.setPassword(rs.getString("password_"));
                student.setGroup("group_");
                student.setPatronymic("patronymic");
                student.setRoomId(rs.getInt("room_id"));
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
    public Student getStudentByEmailAndPassword(String email, String password) {
        Student student = null;
        String sql = "SELECT * FROM students WHERE email = ? AND password_ = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setBirthDate(rs.getDate("birth_date"));
                student.setFaculty(rs.getString("faculty"));
                student.setCourse(rs.getInt("course"));
                student.setPhoneNumber(rs.getString("phone_number"));
                student.setEmail(rs.getString("email"));
                student.setGender(rs.getString("gender"));
                student.setGroup("group");
                student.setPatronymic("patronymic");
                student.setRoomId(rs.getInt("room_id"));
                student.setPassword(rs.getString("password_"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }

    public int findLast() {
        String sql = "SELECT MAX(student_id) FROM students";
        int lastStudentId = -1;
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                lastStudentId = rs.getInt(1);
                System.out.println("Последний ID студента: " + lastStudentId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lastStudentId;
    }


}
