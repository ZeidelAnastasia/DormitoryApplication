package org.example.service;


import org.example.db.DatabaseUtil;
import org.example.model.Benefit;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class BenefitService {

    public List<Benefit> getAllBenefits() {
        List<Benefit> benefits = new ArrayList<>();
        String sql = "SELECT * FROM Benefits";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Benefit benefit = new Benefit();
                benefit.setBenefitId(rs.getInt("benefit_id"));
                benefit.setBenefitName(rs.getString("benefit_name"));
                benefits.add(benefit);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return benefits;
    }

    public Benefit getBenefitById(int benefitId) {
        Benefit benefit = null;
        String sql = "SELECT * FROM Benefits WHERE benefit_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, benefitId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                benefit = new Benefit();
                benefit.setBenefitId(rs.getInt("benefit_id"));
                benefit.setBenefitName(rs.getString("benefit_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return benefit;
    }

    public boolean addBenefit(Benefit benefit) {
        String sql = "INSERT INTO Benefits (benefit_id, benefit_name) VALUES (?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, benefit.getBenefitId());
            pstmt.setString(2, benefit.getBenefitName());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    public boolean updateBenefit(Benefit benefit) {
        String sql = "UPDATE Benefits SET benefit_name = ? WHERE benefit_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, benefit.getBenefitName());
            pstmt.setInt(2, benefit.getBenefitId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteBenefit(int benefitId) {
        String sql = "DELETE FROM Benefits WHERE benefit_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, benefitId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Методы поиска по всем полям
    public List<Benefit> searchBenefitsByName(String benefitName) {
        List<Benefit> benefits = new ArrayList<>();
        String sql = "SELECT * FROM Benefits WHERE benefit_name LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + benefitName + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Benefit benefit = new Benefit();
                benefit.setBenefitId(rs.getInt("benefit_id"));
                benefit.setBenefitName(rs.getString("benefit_name"));
                benefits.add(benefit);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return benefits;
    }

    public Benefit searchBenefitById(int benefitId) {
        return getBenefitById(benefitId);
    }
}
