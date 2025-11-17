package com.example.codegym.controller;

import com.example.codegym.dao.PromotionDAO;
import com.example.codegym.model.Promotion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "PromotionFormController", value = "/promotions/form")
public class PromotionFormController extends HttpServlet {
    private PromotionDAO promotionDAO = new PromotionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            Long id = Long.parseLong(idParam);
            Promotion promotion = promotionDAO.getById(id);
            request.setAttribute("promotion", promotion);
        }
        request.getRequestDispatcher("/WEB-INF/views/jsp/promotion-form.jsp").forward(request, response);
    }
}

