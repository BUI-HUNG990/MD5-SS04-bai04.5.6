package com.example.md05_session04_bai04.controller.servlet;

import com.example.md05_session04_bai04.model.service.CategoryService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "DeleteCategoryController", value = "/delete-category")
public class DeleteCategoryController extends HttpServlet {
    private final CategoryService categoryService = new CategoryService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            categoryService.deleteCategory(id);
        } catch (Exception e) {
            e.printStackTrace();
            // Bạn có thể xử lý lỗi ở đây nếu cần
        }
        response.sendRedirect(request.getContextPath() + "/categories");
    }
}
