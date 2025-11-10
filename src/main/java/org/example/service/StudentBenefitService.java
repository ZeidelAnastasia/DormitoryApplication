package org.example.service;


import org.example.db.DatabaseUtil;
import org.example.model.StudentBenefit;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentBenefitService {

    public List<StudentBenefit> getAllStudentBenefits() {
        List<StudentBenefit> studentBenefits = new ArrayList<>();
        String sql = "SELECT * FROM student_benefits";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                StudentBenefit studentBenefit = new StudentBenefit();
                studentBenefit.setStudentBenefitId(rs.getInt("student_benefit_id"));
                studentBenefit.setStudentId(rs.getInt("student_id"));
                studentBenefit.setBenefitId(rs.getInt("benefit_id"));
                studentBenefits.add(studentBenefit);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentBenefits;
    }

    public StudentBenefit getStudentBenefitById(int studentBenefitId) {
        StudentBenefit studentBenefit = null;
        String sql = "SELECT * FROM student_benefits WHERE student_benefit_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentBenefitId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                studentBenefit = new StudentBenefit();
                studentBenefit.setStudentBenefitId(rs.getInt("student_benefit_id"));
                studentBenefit.setStudentId(rs.getInt("student_id"));
                studentBenefit.setBenefitId(rs.getInt("benefit_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentBenefit;
    }

    public boolean addStudentBenefit(StudentBenefit studentBenefit) {
        String sql = "INSERT INTO student_benefits ( student_id, benefit_id) VALUES ( ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentBenefit.getStudentId());
            pstmt.setInt(2, studentBenefit.getBenefitId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateStudentBenefit(StudentBenefit studentBenefit) {
        String sql = "UPDATE student_benefits SET student_id = ?, benefit_id = ? WHERE student_benefit_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentBenefit.getStudentId());
            pstmt.setInt(2, studentBenefit.getBenefitId());
            pstmt.setInt(3, studentBenefit.getStudentBenefitId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteStudentBenefit(int studentBenefitId) {
        String sql = "DELETE FROM student_benefits WHERE student_benefit_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentBenefitId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Методы поиска по всем полям
    public List<StudentBenefit> searchStudentBenefitsByStudentId(int studentId) {
        List<StudentBenefit> studentBenefits = new ArrayList<>();
        String sql = "SELECT * FROM student_benefits WHERE student_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                StudentBenefit studentBenefit = new StudentBenefit();
                studentBenefit.setStudentBenefitId(rs.getInt("student_benefit_id"));
                studentBenefit.setStudentId(rs.getInt("student_id"));
                studentBenefit.setBenefitId(rs.getInt("benefit_id"));

                studentBenefits.add(studentBenefit);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return studentBenefits;
    }

    public StudentBenefit searchStudentBenefitsByBenefitId(int benefitId) {
        StudentBenefit studentBenefit = new StudentBenefit();
        String sql = "SELECT * FROM student_benefits WHERE benefit_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, benefitId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                studentBenefit.setStudentBenefitId(rs.getInt("student_benefit_id"));
                studentBenefit.setStudentId(rs.getInt("student_id"));
                studentBenefit.setBenefitId(rs.getInt("benefit_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentBenefit;
    }
}
