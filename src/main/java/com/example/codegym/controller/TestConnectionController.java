package com.example.codegym.controller;

import com.example.codegym.util.DatabaseConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet(name = "TestConnectionController", value = "/test-connection")
public class TestConnectionController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Test Database Connection</title></head><body>");
        out.println("<h1>Kiểm tra kết nối Database</h1>");
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            out.println("<p style='color: green;'>✓ Kết nối database thành công!</p>");
            
            DatabaseMetaData metaData = conn.getMetaData();
            out.println("<h2>Thông tin Database:</h2>");
            out.println("<ul>");
            out.println("<li>Database URL: " + metaData.getURL() + "</li>");
            out.println("<li>Database Product: " + metaData.getDatabaseProductName() + "</li>");
            out.println("<li>Database Version: " + metaData.getDatabaseProductVersion() + "</li>");
            out.println("<li>Driver Name: " + metaData.getDriverName() + "</li>");
            out.println("<li>Driver Version: " + metaData.getDriverVersion() + "</li>");
            out.println("</ul>");
            
            // Kiểm tra bảng promotions
            out.println("<h2>Kiểm tra bảng promotions:</h2>");
            ResultSet tables = metaData.getTables(null, null, "promotions", null);
            if (tables.next()) {
                out.println("<p style='color: green;'>✓ Bảng 'promotions' tồn tại</p>");
                
                // Đếm số bản ghi
                try (var stmt = conn.createStatement();
                     var rs = stmt.executeQuery("SELECT COUNT(*) as count FROM promotions")) {
                    if (rs.next()) {
                        int count = rs.getInt("count");
                        out.println("<p>Số bản ghi trong bảng: <strong>" + count + "</strong></p>");
                        
                        if (count > 0) {
                            out.println("<h3>Dữ liệu mẫu:</h3>");
                            try (var stmt2 = conn.createStatement();
                                 var rs2 = stmt2.executeQuery("SELECT * FROM promotions LIMIT 5")) {
                                out.println("<table border='1' cellpadding='5' cellspacing='0'>");
                                out.println("<tr><th>ID</th><th>Title</th><th>Start Date</th><th>End Date</th><th>Discount</th></tr>");
                                while (rs2.next()) {
                                    out.println("<tr>");
                                    out.println("<td>" + rs2.getLong("id") + "</td>");
                                    out.println("<td>" + rs2.getString("title") + "</td>");
                                    out.println("<td>" + rs2.getDate("start_date") + "</td>");
                                    out.println("<td>" + rs2.getDate("end_date") + "</td>");
                                    out.println("<td>" + rs2.getDouble("discount_amount") + "</td>");
                                    out.println("</tr>");
                                }
                                out.println("</table>");
                            }
                        } else {
                            out.println("<p style='color: orange;'>⚠ Bảng 'promotions' trống. Hãy chạy script SQL để thêm dữ liệu mẫu.</p>");
                        }
                    }
                }
            } else {
                out.println("<p style='color: red;'>✗ Bảng 'promotions' không tồn tại. Hãy chạy script SQL để tạo bảng.</p>");
            }
            
        } catch (SQLException e) {
            out.println("<p style='color: red;'>✗ Lỗi kết nối database:</p>");
            out.println("<pre style='background: #f5f5f5; padding: 10px; border: 1px solid #ddd;'>");
            out.println(e.getMessage());
            out.println("</pre>");
            out.println("<h3>Nguyên nhân có thể:</h3>");
            out.println("<ul>");
            out.println("<li>MySQL chưa được khởi động</li>");
            out.println("<li>Database 'cinema_promotion_db' chưa được tạo</li>");
            out.println("<li>Username/Password không đúng</li>");
            out.println("<li>Port MySQL không phải 3306</li>");
            out.println("</ul>");
            e.printStackTrace();
        }
        
        out.println("<hr>");
        out.println("<p><a href='" + request.getContextPath() + "/promotions'>← Quay lại danh sách khuyến mãi</a></p>");
        out.println("</body></html>");
    }
}

