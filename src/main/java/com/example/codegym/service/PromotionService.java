package com.example.codegym.service;

import com.example.codegym.dao.PromotionDAO;
import com.example.codegym.model.Promotion;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class PromotionService {
    private PromotionDAO promotionDAO;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public PromotionService() {
        this.promotionDAO = new PromotionDAO();
    }

    /**
     * Lấy tất cả khuyến mãi
     */
    public List<Promotion> getAllPromotions() {
        try {
            return promotionDAO.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Lấy khuyến mãi theo ID
     */
    public Promotion getPromotionById(Long id) {
        if (id == null) {
            return null;
        }
        return promotionDAO.getById(id);
    }

    /**
     * Tìm kiếm khuyến mãi
     */
    public List<Promotion> searchPromotions(Double discountAmount, Double discountPercent, LocalDate startDate, LocalDate endDate) {
        try {
            return promotionDAO.search(discountAmount, discountPercent, startDate, endDate);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Validate và lưu khuyến mãi (thêm mới hoặc cập nhật)
     */
    public PromotionSaveResult savePromotion(String idParam, String title, String startDateStr, String endDateStr,
                                             String discountType, String discountAmountStr, String discountPercentStr,
                                             String details) {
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

        // Validate tiêu đề
        if (title == null || title.trim().isEmpty()) {
            errors.add("Tiêu đề là bắt buộc");
        } else {
            promotion.setTitle(title.trim());
        }

        // Validate và parse dates
        LocalDate startDate = null;
        LocalDate endDate = null;
        
        if (startDateStr == null || startDateStr.trim().isEmpty()) {
            errors.add("Thời gian bắt đầu là bắt buộc");
        } else {
            try {
                startDate = LocalDate.parse(startDateStr.trim(), DATE_FORMATTER);
                promotion.setStartDate(startDate);
                
                if (startDate.isBefore(LocalDate.now())) {
                    errors.add("Thời gian bắt đầu phải lớn hơn hoặc bằng thời gian hiện tại");
                }
            } catch (DateTimeParseException e) {
                errors.add("Thời gian bắt đầu không đúng định dạng dd/MM/yyyy");
            }
        }

        if (endDateStr == null || endDateStr.trim().isEmpty()) {
            errors.add("Thời gian kết thúc là bắt buộc");
        } else {
            try {
                endDate = LocalDate.parse(endDateStr.trim(), DATE_FORMATTER);
                promotion.setEndDate(endDate);
                
                if (startDate != null && !endDate.isAfter(startDate)) {
                    errors.add("Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
                }
            } catch (DateTimeParseException e) {
                errors.add("Thời gian kết thúc không đúng định dạng dd/MM/yyyy");
            }
        }

        // Validate loại khuyến mãi
        if (discountType == null || discountType.trim().isEmpty()) {
            errors.add("Loại khuyến mãi là bắt buộc");
        } else {
            promotion.setDiscountType(discountType.trim());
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

        // Validate chi tiết
        if (details == null || details.trim().isEmpty()) {
            errors.add("Chi tiết là bắt buộc");
        } else {
            promotion.setDetails(details.trim());
        }

        // Nếu có lỗi, trả về kết quả với lỗi
        if (!errors.isEmpty()) {
            return new PromotionSaveResult(false, errors, promotion);
        }

        // Lưu vào database
        boolean success;
        if (promotion.getId() != null) {
            success = promotionDAO.update(promotion);
        } else {
            success = promotionDAO.insert(promotion);
        }

        if (!success) {
            errors.add("Có lỗi xảy ra khi lưu dữ liệu");
            return new PromotionSaveResult(false, errors, promotion);
        }

        return new PromotionSaveResult(true, new ArrayList<>(), promotion);
    }

    /**
     * Xóa khuyến mãi
     */
    public boolean deletePromotion(Long id) {
        if (id == null) {
            return false;
        }
        return promotionDAO.delete(id);
    }

    /**
     * Class để trả về kết quả của việc lưu khuyến mãi
     */
    public static class PromotionSaveResult {
        private boolean success;
        private List<String> errors;
        private Promotion promotion;

        public PromotionSaveResult(boolean success, List<String> errors, Promotion promotion) {
            this.success = success;
            this.errors = errors;
            this.promotion = promotion;
        }

        public boolean isSuccess() {
            return success;
        }

        public List<String> getErrors() {
            return errors;
        }

        public Promotion getPromotion() {
            return promotion;
        }
    }
}

