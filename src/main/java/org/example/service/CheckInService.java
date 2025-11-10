package org.example.service;


import org.example.db.DatabaseUtil;
import org.example.model.CheckIn;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class CheckInService {

    public List<CheckIn> getAllCheckIns() {
        List<CheckIn> checkIns = new ArrayList<>();
        String sql = "SELECT * FROM Check_in";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                CheckIn checkIn = new CheckIn();
                checkIn.setCheckinId(rs.getInt("checkin_id"));
                checkIn.setStudentId(rs.getInt("student_id"));
                checkIn.setRoomId(rs.getInt("room_id"));
                checkIn.setCheckinDate(rs.getDate("checkin_date"));
                checkIn.setCheckoutDate(rs.getDate("checkout_date"));
                checkIns.add(checkIn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return checkIns;
    }

    public CheckIn getCheckInById(int checkinId) {
        CheckIn checkIn = null;
        String sql = "SELECT * FROM Check_in WHERE checkin_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, checkinId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                checkIn = new CheckIn();
                checkIn.setCheckinId(rs.getInt("checkin_id"));
                checkIn.setStudentId(rs.getInt("student_id"));
                checkIn.setRoomId(rs.getInt("room_id"));
                checkIn.setCheckinDate(rs.getDate("checkin_date"));
                checkIn.setCheckoutDate(rs.getDate("checkout_date"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return checkIn;
    }

    public boolean addCheckIn(CheckIn checkIn) {
        String sql = "INSERT INTO Check_in (checkin_id, student_id, room_id, checkin_date, checkout_date) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, checkIn.getCheckinId());
            pstmt.setInt(2, checkIn.getStudentId());
            pstmt.setInt(3, checkIn.getRoomId());
            pstmt.setDate(4, checkIn.getCheckinDate());
            pstmt.setDate(5, checkIn.getCheckoutDate());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateCheckIn(CheckIn checkIn) {
        String sql = "UPDATE Check_in SET student_id = ?, room_id = ?, checkin_date = ?, checkout_date = ? WHERE checkin_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, checkIn.getStudentId());
            pstmt.setInt(2, checkIn.getRoomId());
            pstmt.setDate(3, checkIn.getCheckinDate());
            pstmt.setDate(4, checkIn.getCheckoutDate());
            pstmt.setInt(5, checkIn.getCheckinId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteCheckIn(int checkinId) {
        String sql = "DELETE FROM Check_in WHERE checkin_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, checkinId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Методы поиска по всем полям
    public List<CheckIn> searchCheckInsByStudentId(int studentId) {
        List<CheckIn> checkIns = new ArrayList<>();
        String sql = "SELECT * FROM Check_in WHERE student_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                CheckIn checkIn = new CheckIn();
                checkIn.setCheckinId(rs.getInt("checkin_id"));
                checkIn.setStudentId(rs.getInt("student_id"));
                checkIn.setRoomId(rs.getInt("room_id"));
                checkIn.setCheckinDate(rs.getDate("checkin_date"));
                checkIn.setCheckoutDate(rs.getDate("checkout_date"));
                checkIns.add(checkIn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return checkIns;
    }

    public List<CheckIn> searchCheckInsByRoomId(int roomId) {
        List<CheckIn> checkIns = new ArrayList<>();
        String sql = "SELECT * FROM Check_in WHERE room_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, roomId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                CheckIn checkIn = new CheckIn();
                checkIn.setCheckinId(rs.getInt("checkin_id"));
                checkIn.setStudentId(rs.getInt("student_id"));
                checkIn.setRoomId(rs.getInt("room_id"));
                checkIn.setCheckinDate(rs.getDate("checkin_date"));
                checkIn.setCheckoutDate(rs.getDate("checkout_date"));
                checkIns.add(checkIn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return checkIns;
    }

    public List<CheckIn> searchCheckInsByDates(Date checkinDate, Date checkoutDate) {
        List<CheckIn> checkIns = new ArrayList<>();
        String sql = "SELECT * FROM Check_in WHERE checkin_date = ? OR checkout_date = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, checkinDate);
            pstmt.setDate(2, checkoutDate);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                CheckIn checkIn = new CheckIn();
                checkIn.setCheckinId(rs.getInt("checkin_id"));
                checkIn.setStudentId(rs.getInt("student_id"));
                checkIn.setRoomId(rs.getInt("room_id"));
                checkIn.setCheckinDate(rs.getDate("checkin_date"));
                checkIn.setCheckoutDate(rs.getDate("checkout_date"));
                checkIns.add(checkIn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return checkIns;
    }
}
