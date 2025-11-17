package com.example.codegym.controller;

import com.example.codegym.dao.PromotionDAO;
import com.example.codegym.model.Promotion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "PromotionListController", value = "/promotions")
public class PromotionListController extends HttpServlet {
    private PromotionDAO promotionDAO = new PromotionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<String> errors = new ArrayList<>();
        List<Promotion> promotions = new ArrayList<>();
        
        try {
            promotions = promotionDAO.getAll();
        } catch (Exception e) {
            errors.add("Lỗi kết nối database: " + e.getMessage());
            e.printStackTrace();
        }
        
        request.setAttribute("promotions", promotions);
        request.setAttribute("errors", errors);
        request.getRequestDispatcher("/WEB-INF/views/jsp/promotion-list.jsp").forward(request, response);
    }
}

