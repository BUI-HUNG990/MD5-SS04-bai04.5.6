package com.example.md05_session04_bai04.controller.servlet;

import com.example.md05_session04_bai04.model.entity.Category;
import com.example.md05_session04_bai04.model.service.CategoryService;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "EditCategoryController", value = "/edit-category")
public class EditCategoryController extends HttpServlet {
    private final CategoryService categoryService = new CategoryService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Category category = categoryService.getById(id);
        request.setAttribute("category", category);
        request.getRequestDispatcher("/view/editCategory.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            boolean status = request.getParameter("status") != null;

            if (name == null || name.isEmpty()) {
                request.setAttribute("error", "Tên không được để trống");
                doGet(request, response);
                return;
            }

            Category category = new Category(id, name, description, status);
            categoryService.updateCategory(category);
            response.sendRedirect(request.getContextPath() + "/categories");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra khi cập nhật.");
            doGet(request, response);
        }
    }
}
