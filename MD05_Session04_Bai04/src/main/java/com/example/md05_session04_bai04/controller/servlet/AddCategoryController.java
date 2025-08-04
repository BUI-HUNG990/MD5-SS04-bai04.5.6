package com.example.md05_session04_bai04.controller.servlet;


import com.example.md05_session04_bai04.model.entity.Category;
import com.example.md05_session04_bai04.model.service.CategoryService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "AddCategoryController", value = "/add-category")
public class AddCategoryController extends HttpServlet {
    private final CategoryService categoryService = new CategoryService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/view/addCategory.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        boolean status = request.getParameter("status") != null;

        if (name == null || name.isEmpty()) {
            request.setAttribute("error", "Tên không được để trống");
            request.getRequestDispatcher("/view/addCategory.jsp").forward(request, response);
            return;
        }

        Category category = new Category(null, name, description, status);
        categoryService.addCategory(category);
        response.sendRedirect(request.getContextPath() + "/categories");
    }
}
