package com.example.codegym.controller;

import com.example.codegym.service.PromotionService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "PromotionDeleteController", value = "/promotions/delete")
public class PromotionDeleteController extends HttpServlet {
    private PromotionService promotionService = new PromotionService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Long id = Long.parseLong(idParam);
                promotionService.deletePromotion(id);
            } catch (NumberFormatException e) {
                // ID không hợp lệ, bỏ qua
            }
        }
        response.sendRedirect(request.getContextPath() + "/promotions?message=success");
    }
}

