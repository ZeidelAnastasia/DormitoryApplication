package org.example.service;


import org.example.db.DatabaseUtil;
import org.example.model.AccommodationApplication;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Service
public class AccommodationApplicationService {

    public List<AccommodationApplication> getAllApplications() {
        List<AccommodationApplication> applications = new ArrayList<>();
        String sql = "SELECT * FROM Accommodation_Applications";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                AccommodationApplication application = new AccommodationApplication();
                application.setApplicationId(rs.getInt("application_id"));
                application.setType_applic(rs.getString("type_applic"));
                application.setStudentId(rs.getInt("student_id"));
                application.setDormitoryId(rs.getInt("dormitory_id"));
                application.setApplicationDate(rs.getString("application_date"));
                application.setStatus(rs.getString("status"));
                applications.add(application);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }

    public AccommodationApplication getApplicationById(int applicationId) {
        AccommodationApplication application = null;
        String sql = "SELECT * FROM Accommodation_Applications WHERE application_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, applicationId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                application = new AccommodationApplication();
                application.setApplicationId(rs.getInt("application_id"));
                application.setStudentId(rs.getInt("student_id"));
                application.setDormitoryId(rs.getInt("dormitory_id"));
                application.setApplicationDate(rs.getString("application_date"));
                application.setStatus(rs.getString("status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return application;
    }

    public boolean addApplication(AccommodationApplication application) {
        String sql = "INSERT INTO Accommodation_Applications ( student_id, dormitory_id, application_date,type_applic, status) VALUES ( ?, ?, ?, ?,?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, application.getStudentId());
            pstmt.setInt(2, application.getDormitoryId());

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date parsedDate = sdf.parse(application.getApplicationDate());
            pstmt.setDate(3, new java.sql.Date(parsedDate.getTime()));
            pstmt.setString(4, application.getType_applic());
            pstmt.setString(5, application.getStatus());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateApplication(AccommodationApplication application) {
        String sql = "UPDATE Accommodation_Applications SET  dormitory_id = ?,status = ?,room_id=?,propysk=? WHERE application_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, application.getDormitoryId());
            pstmt.setString(2, application.getStatus());
            pstmt.setInt(3, application.getRoom_id());
            pstmt.setBoolean(4, application.isPropysk());
            pstmt.setInt(5, application.getApplicationId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteApplication(int applicationId) {
        String sql = "DELETE FROM Accommodation_Applications WHERE application_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, applicationId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Методы поиска по всем полям
    public List<AccommodationApplication> searchApplicationsByStudentId(int studentId) {
        List<AccommodationApplication> applications = new ArrayList<>();
        String sql = "SELECT * FROM Accommodation_Applications WHERE student_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                AccommodationApplication application = new AccommodationApplication();
                application.setType_applic(rs.getString("type_applic"));
                application.setApplicationId(rs.getInt("application_id"));
                application.setStudentId(rs.getInt("student_id"));
                application.setDormitoryId(rs.getInt("dormitory_id"));
                application.setApplicationDate(rs.getString("application_date"));
                application.setStatus(rs.getString("status"));
                application.setRoom_id(rs.getInt("room_id"));
                application.setPropysk(rs.getBoolean("propysk"));


                applications.add(application);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return applications;
    }


    public List<AccommodationApplication> searchApplicationsByDormitoryId(int dormitoryId) {
        List<AccommodationApplication> applications = new ArrayList<>();
        String sql = "SELECT * FROM Accommodation_Applications WHERE dormitory_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, dormitoryId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                AccommodationApplication application = new AccommodationApplication();
                application.setApplicationId(rs.getInt("application_id"));
                application.setStudentId(rs.getInt("student_id"));
                application.setDormitoryId(rs.getInt("dormitory_id"));
                application.setApplicationDate(rs.getString("application_date"));
                application.setStatus(rs.getString("status"));
                applications.add(application);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }

    public List<AccommodationApplication> searchApplicationsByStatus(String status) {
        List<AccommodationApplication> applications = new ArrayList<>();
        String sql = "SELECT * FROM Accommodation_Applications WHERE status LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + status + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                AccommodationApplication application = new AccommodationApplication();
                application.setApplicationId(rs.getInt("application_id"));
                application.setStudentId(rs.getInt("student_id"));
                application.setDormitoryId(rs.getInt("dormitory_id"));
                application.setApplicationDate(rs.getString("application_date"));
                application.setStatus(rs.getString("status"));
                applications.add(application);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }
}
