package com.example.codegym.controller;

import com.example.codegym.model.Promotion;
import com.example.codegym.service.PromotionService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "PromotionFormController", value = "/promotions/form")
public class PromotionFormController extends HttpServlet {
    private PromotionService promotionService = new PromotionService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Long id = Long.parseLong(idParam);
                Promotion promotion = promotionService.getPromotionById(id);
                request.setAttribute("promotion", promotion);
            } catch (NumberFormatException e) {
                // ID không hợp lệ, không set promotion
            }
        }
        request.getRequestDispatcher("/WEB-INF/views/jsp/promotion-form.jsp").forward(request, response);
    }
}

