package com.example.codegym.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Promotion {
    private Long id;
    private String title;
    private LocalDate startDate;
    private LocalDate endDate;
    private String discountType; // "AMOUNT" or "PERCENT"
    private Double discountAmount;
    private Double discountPercent;
    private String details;

    public Promotion() {
    }

    public Promotion(Long id, String title, LocalDate startDate, LocalDate endDate, Double discountAmount, String details) {
        this.id = id;
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
        this.discountAmount = discountAmount;
        this.details = details;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getFormattedStartDate() {
        if (startDate == null) {
            return "";
        }
        return startDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public String getFormattedEndDate() {
        if (endDate == null) {
            return "";
        }
        return endDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public String getDiscountType() {
        return discountType;
    }

    public void setDiscountType(String discountType) {
        this.discountType = discountType;
    }

    public Double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Double discountPercent) {
        this.discountPercent = discountPercent;
    }

    public String getFormattedDiscount() {
        if ("PERCENT".equals(discountType) && discountPercent != null) {
            return discountPercent + "%";
        } else if ("AMOUNT".equals(discountType) && discountAmount != null) {
            return String.format("%.0f", discountAmount) + " VNĐ";
        }
        return "";
    }
}

