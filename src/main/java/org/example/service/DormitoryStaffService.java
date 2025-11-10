package org.example.service;

import org.example.db.DatabaseUtil;
import org.example.model.DormitoryStaff;
import org.example.model.Student;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class DormitoryStaffService {

    public List<DormitoryStaff> getAllDormitoryStaff() {
        List<DormitoryStaff> staffList = new ArrayList<>();
        String sql = "SELECT * FROM dormitory_staff";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                DormitoryStaff staff = new DormitoryStaff();
                staff.setStaffId(rs.getInt("staff_id"));
                staff.setFirstName(rs.getString("first_name"));
                staff.setLastName(rs.getString("last_name"));
                staff.setPhoneNumber(rs.getString("phone_number"));
                staff.setEmail(rs.getString("email"));
                staff.setPassword(rs.getString("password_"));
                staffList.add(staff);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staffList;
    }

    public DormitoryStaff getDormitoryStaffById(int staffId) {
        DormitoryStaff staff = null;
        String sql = "SELECT * FROM dormitory_staff WHERE staff_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, staffId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                staff = new DormitoryStaff();
                staff.setStaffId(rs.getInt("staff_id"));
                staff.setFirstName(rs.getString("first_name"));
                staff.setLastName(rs.getString("last_name"));
                staff.setPhoneNumber(rs.getString("phone_number"));
                staff.setEmail(rs.getString("email"));
                staff.setPassword(rs.getString("password_"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staff;
    }

    public boolean addDormitoryStaff(DormitoryStaff staff) {
        String sql = "INSERT INTO dormitory_staff (staff_id, first_name, last_name, phone_number, email, password_) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, staff.getStaffId());
            pstmt.setString(2, staff.getFirstName());
            pstmt.setString(3, staff.getLastName());
            pstmt.setString(4, staff.getPhoneNumber());
            pstmt.setString(5, staff.getEmail());
            pstmt.setString(6, staff.getPassword());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateDormitoryStaff(DormitoryStaff staff) {
        String sql = "UPDATE dormitory_staff SET first_name = ?, last_name = ?, phone_number = ?, email = ?, password_ = ? WHERE staff_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, staff.getFirstName());
            pstmt.setString(2, staff.getLastName());
            pstmt.setString(3, staff.getPhoneNumber());
            pstmt.setString(4, staff.getEmail());
            pstmt.setString(5, staff.getPassword());
            pstmt.setInt(6, staff.getStaffId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteDormitoryStaff(int staffId) {
        String sql = "DELETE FROM dormitory_staff WHERE staff_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, staffId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Методы поиска по всем полям
    public List<DormitoryStaff> searchDormitoryStaffByFirstName(String firstName) {
        List<DormitoryStaff> staffList = new ArrayList<>();
        String sql = "SELECT * FROM dormitory_staff WHERE first_name LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + firstName + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                DormitoryStaff staff = new DormitoryStaff();
                staff.setStaffId(rs.getInt("staff_id"));
                staff.setFirstName(rs.getString("first_name"));
                staff.setLastName(rs.getString("last_name"));
                staff.setPhoneNumber(rs.getString("phone_number"));
                staff.setEmail(rs.getString("email"));
                staff.setPassword(rs.getString("password_"));
                staffList.add(staff);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staffList;
    }

    public List<DormitoryStaff> searchDormitoryStaffByLastName(String lastName) {
        List<DormitoryStaff> staffList = new ArrayList<>();
        String sql = "SELECT * FROM dormitory_staff WHERE last_name LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + lastName + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                DormitoryStaff staff = new DormitoryStaff();
                staff.setStaffId(rs.getInt("staff_id"));
                staff.setFirstName(rs.getString("first_name"));
                staff.setLastName(rs.getString("last_name"));
                staff.setPhoneNumber(rs.getString("phone_number"));
                staff.setEmail(rs.getString("email"));
                staff.setPassword(rs.getString("password_"));
                staffList.add(staff);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staffList;
    }

    public List<DormitoryStaff> searchDormitoryStaffByDormitoryId(int dormitoryId) {
        List<DormitoryStaff> staffList = new ArrayList<>();
        String sql = "SELECT * FROM dormitory_staff WHERE dormitory_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, dormitoryId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                DormitoryStaff staff = new DormitoryStaff();
                staff.setStaffId(rs.getInt("staff_id"));
                staff.setFirstName(rs.getString("first_name"));
                staff.setLastName(rs.getString("last_name"));
                staff.setPhoneNumber(rs.getString("phone_number"));
                staff.setEmail(rs.getString("email"));
                staff.setPassword(rs.getString("password_"));
                staffList.add(staff);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staffList;
    }

    public List<DormitoryStaff> searchDormitoryStaffByEmail(String email) {
        List<DormitoryStaff> staffList = new ArrayList<>();
        String sql = "SELECT * FROM dormitory_staff WHERE email LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + email + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                DormitoryStaff staff = new DormitoryStaff();
                staff.setStaffId(rs.getInt("staff_id"));
                staff.setFirstName(rs.getString("first_name"));
                staff.setLastName(rs.getString("last_name"));
                staff.setPhoneNumber(rs.getString("phone_number"));
                staff.setEmail(rs.getString("email"));
                staff.setPassword(rs.getString("password_"));
                staffList.add(staff);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staffList;
    }

    public List<DormitoryStaff> searchDormitoryStaffByPhoneNumber(String phoneNumber) {
        List<DormitoryStaff> staffList = new ArrayList<>();
        String sql = "SELECT * FROM dormitory_staff WHERE phone_number LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + phoneNumber + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                DormitoryStaff staff = new DormitoryStaff();
                staff.setStaffId(rs.getInt("staff_id"));
                staff.setFirstName(rs.getString("first_name"));
                staff.setLastName(rs.getString("last_name"));
                staff.setPhoneNumber(rs.getString("phone_number"));
                staff.setEmail(rs.getString("email"));
                staff.setPassword(rs.getString("password_"));
                staffList.add(staff);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staffList;
    }

    public DormitoryStaff getDormitoryStaffByEmailAndPassword(String email, String password) {
        DormitoryStaff dormitoryStaff = null;
        String sql = "SELECT * FROM dormitory_staff WHERE email = ? AND password_ = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // Initialize the dormitoryStaff object with data from the database
                dormitoryStaff = new DormitoryStaff();
                dormitoryStaff.setStaffId(rs.getInt("staff_id"));
                dormitoryStaff.setEmail(rs.getString("email"));
                dormitoryStaff.setPassword(rs.getString("password_"));
                dormitoryStaff.setFirstName(rs.getString("first_name"));
                dormitoryStaff.setLastName(rs.getString("last_name"));
                dormitoryStaff.setPhoneNumber(rs.getString("phone_number"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dormitoryStaff;
    }

}

