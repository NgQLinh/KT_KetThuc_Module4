package com.example.codegym.controller;

import com.example.codegym.model.Promotion;
import com.example.codegym.service.PromotionService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "PromotionSaveController", value = "/promotions/save")
public class PromotionSaveController extends HttpServlet {
    private PromotionService promotionService = new PromotionService();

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

        PromotionService.PromotionSaveResult result = promotionService.savePromotion(
                idParam, title, startDateStr, endDateStr, discountType, 
                discountAmountStr, discountPercentStr, details
        );

        if (!result.isSuccess()) {
            request.setAttribute("errors", result.getErrors());
            request.setAttribute("promotion", result.getPromotion());
            request.getRequestDispatcher("/WEB-INF/views/jsp/promotion-form.jsp").forward(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/promotions?message=success");
    }
}

