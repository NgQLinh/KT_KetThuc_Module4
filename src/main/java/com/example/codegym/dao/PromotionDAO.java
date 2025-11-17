package com.example.codegym.dao;

import com.example.codegym.model.Promotion;
import com.example.codegym.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PromotionDAO {
    private static final String SELECT_ALL = "SELECT * FROM promotions ORDER BY id DESC";
    private static final String SELECT_BY_ID = "SELECT * FROM promotions WHERE id = ?";
    private static final String INSERT = "INSERT INTO promotions (title, start_date, end_date, discount_type, discount_amount, discount_percent, details) VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE = "UPDATE promotions SET title = ?, start_date = ?, end_date = ?, discount_type = ?, discount_amount = ?, discount_percent = ?, details = ? WHERE id = ?";
    private static final String DELETE = "DELETE FROM promotions WHERE id = ?";

    public List<Promotion> getAll() throws SQLException {
        List<Promotion> promotions = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                promotions.add(mapResultSetToPromotion(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all promotions: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
        return promotions;
    }

    public Promotion getById(Long id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPromotion(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(Promotion promotion) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {
            ps.setString(1, promotion.getTitle());
            ps.setDate(2, Date.valueOf(promotion.getStartDate()));
            ps.setDate(3, Date.valueOf(promotion.getEndDate()));
            ps.setString(4, promotion.getDiscountType());
            if ("AMOUNT".equals(promotion.getDiscountType())) {
                ps.setObject(5, promotion.getDiscountAmount());
                ps.setObject(6, null);
            } else {
                ps.setObject(5, null);
                ps.setObject(6, promotion.getDiscountPercent());
            }
            ps.setString(7, promotion.getDetails());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Promotion promotion) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {
            ps.setString(1, promotion.getTitle());
            ps.setDate(2, Date.valueOf(promotion.getStartDate()));
            ps.setDate(3, Date.valueOf(promotion.getEndDate()));
            ps.setString(4, promotion.getDiscountType());
            if ("AMOUNT".equals(promotion.getDiscountType())) {
                ps.setObject(5, promotion.getDiscountAmount());
                ps.setObject(6, null);
            } else {
                ps.setObject(5, null);
                ps.setObject(6, promotion.getDiscountPercent());
            }
            ps.setString(7, promotion.getDetails());
            ps.setLong(8, promotion.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(Long id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Promotion> search(Double discountAmount, Double discountPercent, LocalDate startDate, LocalDate endDate) {
        List<Promotion> promotions = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM promotions WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (discountAmount != null) {
            query.append(" AND discount_amount = ?");
            params.add(discountAmount);
        }
        
        if (discountPercent != null) {
            query.append(" AND discount_percent = ?");
            params.add(discountPercent);
        }
        
        if (startDate != null) {
            query.append(" AND start_date = ?");
            params.add(Date.valueOf(startDate));
        }
        
        if (endDate != null) {
            query.append(" AND end_date = ?");
            params.add(Date.valueOf(endDate));
        }
        
        query.append(" ORDER BY id DESC");
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    promotions.add(mapResultSetToPromotion(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return promotions;
    }

    private Promotion mapResultSetToPromotion(ResultSet rs) throws SQLException {
        Promotion promotion = new Promotion();
        promotion.setId(rs.getLong("id"));
        promotion.setTitle(rs.getString("title"));
        promotion.setStartDate(rs.getDate("start_date").toLocalDate());
        promotion.setEndDate(rs.getDate("end_date").toLocalDate());
        
        String discountType = rs.getString("discount_type");
        promotion.setDiscountType(discountType != null ? discountType : "AMOUNT");
        
        if ("AMOUNT".equals(discountType)) {
            promotion.setDiscountAmount(rs.getDouble("discount_amount"));
            promotion.setDiscountPercent(null);
        } else {
            promotion.setDiscountPercent(rs.getDouble("discount_percent"));
            promotion.setDiscountAmount(null);
        }
        
        promotion.setDetails(rs.getString("details"));
        return promotion;
    }
}

