package com.example.codegym.controller;

import com.example.codegym.model.Promotion;
import com.example.codegym.service.PromotionService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet(name = "PromotionSearchController", value = "/promotions/search")
public class PromotionSearchController extends HttpServlet {
    private PromotionService promotionService = new PromotionService();
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String discountAmountStr = request.getParameter("discountAmount");
        String discountPercentStr = request.getParameter("discountPercent");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");

        Double discountAmount = null;
        Double discountPercent = null;
        LocalDate startDate = null;
        LocalDate endDate = null;

        if (discountAmountStr != null && !discountAmountStr.trim().isEmpty()) {
            try {
                discountAmount = Double.parseDouble(discountAmountStr.trim());
            } catch (NumberFormatException e) {
                // Ignore invalid number
            }
        }

        if (discountPercentStr != null && !discountPercentStr.trim().isEmpty()) {
            try {
                discountPercent = Double.parseDouble(discountPercentStr.trim());
            } catch (NumberFormatException e) {
                // Ignore invalid number
            }
        }

        if (startDateStr != null && !startDateStr.trim().isEmpty()) {
            try {
                startDate = LocalDate.parse(startDateStr.trim(), DATE_FORMATTER);
            } catch (Exception e) {
                // Ignore invalid date
            }
        }

        if (endDateStr != null && !endDateStr.trim().isEmpty()) {
            try {
                endDate = LocalDate.parse(endDateStr.trim(), DATE_FORMATTER);
            } catch (Exception e) {
                // Ignore invalid date
            }
        }

        List<Promotion> promotions = promotionService.searchPromotions(discountAmount, discountPercent, startDate, endDate);
        
        request.setAttribute("promotions", promotions);
        request.setAttribute("searchDiscountAmount", discountAmountStr);
        request.setAttribute("searchDiscountPercent", discountPercentStr);
        request.setAttribute("searchStartDate", startDateStr);
        request.setAttribute("searchEndDate", endDateStr);
        request.getRequestDispatcher("/WEB-INF/views/jsp/promotion-list.jsp").forward(request, response);
    }
}

