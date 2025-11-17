package com.example.codegym.controller;

import com.example.codegym.dao.PromotionDAO;
import com.example.codegym.model.Promotion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "PromotionSaveController", value = "/promotions/save")
public class PromotionSaveController extends HttpServlet {
    private PromotionDAO promotionDAO = new PromotionDAO();
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        String title = request.getParameter("title");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        String discountType = request.getParameter("discountType");
        String discountAmountStr = request.getParameter("discountAmount");
        String discountPercentStr = request.getParameter("discountPercent");
        String details = request.getParameter("details");

        List<String> errors = new ArrayList<>();
        Promotion promotion = new Promotion();
        
        // Set ID nếu đang sửa
        if (idParam != null && !idParam.isEmpty()) {
            try {
                promotion.setId(Long.parseLong(idParam));
            } catch (NumberFormatException e) {
                errors.add("ID không hợp lệ");
            }
        }

        // Validate required fields
        if (title == null || title.trim().isEmpty()) {
            errors.add("Tiêu đề là bắt buộc");
        } else {
            promotion.setTitle(title.trim());
        }

        if (startDateStr == null || startDateStr.trim().isEmpty()) {
            errors.add("Thời gian bắt đầu là bắt buộc");
        }

        if (endDateStr == null || endDateStr.trim().isEmpty()) {
            errors.add("Thời gian kết thúc là bắt buộc");
        }

        if (discountType == null || discountType.trim().isEmpty()) {
            errors.add("Loại khuyến mãi là bắt buộc");
        } else {
            promotion.setDiscountType(discountType.trim());
        }

        if (details == null || details.trim().isEmpty()) {
            errors.add("Chi tiết là bắt buộc");
        } else {
            promotion.setDetails(details.trim());
        }

        // Validate and parse dates
        LocalDate startDate = null;
        LocalDate endDate = null;
        if (startDateStr != null && !startDateStr.trim().isEmpty()) {
            try {
                startDate = LocalDate.parse(startDateStr.trim(), DATE_FORMATTER);
                promotion.setStartDate(startDate);
                
                // Validate start date >= current date
                if (startDate.isBefore(LocalDate.now())) {
                    errors.add("Thời gian bắt đầu phải lớn hơn hoặc bằng thời gian hiện tại");
                }
            } catch (DateTimeParseException e) {
                errors.add("Thời gian bắt đầu không đúng định dạng dd/MM/yyyy");
            }
        }

        if (endDateStr != null && !endDateStr.trim().isEmpty()) {
            try {
                endDate = LocalDate.parse(endDateStr.trim(), DATE_FORMATTER);
                promotion.setEndDate(endDate);
                
                // Validate end date > start date by at least 1 day
                if (startDate != null && !endDate.isAfter(startDate)) {
                    errors.add("Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
                }
            } catch (DateTimeParseException e) {
                errors.add("Thời gian kết thúc không đúng định dạng dd/MM/yyyy");
            }
        }

        // Validate discount based on type
        if ("AMOUNT".equals(discountType)) {
            if (discountAmountStr == null || discountAmountStr.trim().isEmpty()) {
                errors.add("Mức giảm giá (số tiền) là bắt buộc");
            } else {
                try {
                    Double discountAmount = Double.parseDouble(discountAmountStr.trim());
                    if (discountAmount <= 10000) {
                        errors.add("Mức giảm giá phải lớn hơn 10.000 VNĐ");
                    } else {
                        promotion.setDiscountAmount(discountAmount);
                        promotion.setDiscountPercent(null);
                    }
                } catch (NumberFormatException e) {
                    errors.add("Mức giảm giá không hợp lệ");
                }
            }
        } else if ("PERCENT".equals(discountType)) {
            if (discountPercentStr == null || discountPercentStr.trim().isEmpty()) {
                errors.add("Mức giảm giá (phần trăm) là bắt buộc");
            } else {
                try {
                    Double discountPercent = Double.parseDouble(discountPercentStr.trim());
                    if (discountPercent <= 0 || discountPercent > 100) {
                        errors.add("Mức giảm giá phần trăm phải từ 1% đến 100%");
                    } else {
                        promotion.setDiscountPercent(discountPercent);
                        promotion.setDiscountAmount(null);
                    }
                } catch (NumberFormatException e) {
                    errors.add("Mức giảm giá phần trăm không hợp lệ");
                }
            }
        }

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("promotion", promotion);
            request.getRequestDispatcher("/WEB-INF/views/jsp/promotion-form.jsp").forward(request, response);
            return;
        }

        // Save promotion
        boolean success;
        if (promotion.getId() != null) {
            // Update existing promotion
            success = promotionDAO.update(promotion);
        } else {
            // Insert new promotion
            success = promotionDAO.insert(promotion);
        }

        if (success) {
            response.sendRedirect(request.getContextPath() + "/promotions?message=success");
        } else {
            errors.add("Có lỗi xảy ra khi lưu dữ liệu");
            request.setAttribute("errors", errors);
            request.setAttribute("promotion", promotion);
            request.getRequestDispatcher("/WEB-INF/views/jsp/promotion-form.jsp").forward(request, response);
        }
    }
}

