package org.example.service;


import org.example.db.DatabaseUtil;
import org.example.model.Dormitory;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class DormitoryService {

    public List<Dormitory> getAllDormitories() {
        List<Dormitory> dormitories = new ArrayList<>();
        String sql = "SELECT * FROM Dormitories";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Dormitory dormitory = new Dormitory();
                dormitory.setDormitoryId(rs.getInt("dormitory_id"));
                dormitory.setDormitoryName(rs.getString("dormitory_name"));
                dormitories.add(dormitory);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dormitories;
    }

    public Dormitory getDormitoryById(int dormitoryId) {
        Dormitory dormitory = null;
        String sql = "SELECT * FROM Dormitories WHERE dormitory_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, dormitoryId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                dormitory = new Dormitory();
                dormitory.setDormitoryId(rs.getInt("dormitory_id"));
                dormitory.setDormitoryName(rs.getString("dormitory_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dormitory;
    }

    public boolean addDormitory(Dormitory dormitory) {
        String sql = "INSERT INTO Dormitories (dormitory_id, dormitory_name) VALUES (?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, dormitory.getDormitoryId());
            pstmt.setString(2, dormitory.getDormitoryName());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateDormitory(Dormitory dormitory) {
        String sql = "UPDATE Dormitories SET dormitory_name = ? WHERE dormitory_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dormitory.getDormitoryName());
            pstmt.setInt(2, dormitory.getDormitoryId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteDormitory(int dormitoryId) {
        String sql = "DELETE FROM Dormitories WHERE dormitory_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, dormitoryId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Методы поиска по всем полям
    public List<Dormitory> searchDormitoriesByName(String name) {
        List<Dormitory> dormitories = new ArrayList<>();
        String sql = "SELECT * FROM Dormitories WHERE dormitory_name LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Dormitory dormitory = new Dormitory();
                dormitory.setDormitoryId(rs.getInt("dormitory_id"));
                dormitory.setDormitoryName(rs.getString("dormitory_name"));
                dormitories.add(dormitory);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dormitories;
    }

    public Dormitory searchDormitoryById(int dormitoryId) {
        return getDormitoryById(dormitoryId);
    }
}
