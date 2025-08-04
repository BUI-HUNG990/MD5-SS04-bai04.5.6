package com.example.md05_session04_bai04.model.service;

import com.example.md05_session04_bai04.model.dao.CategoryDAO;
import com.example.md05_session04_bai04.model.entity.Category;

public class CategoryService {
    private final CategoryDAO categoryDAO = new CategoryDAO();

    public Category getById(int id) {
        return categoryDAO.findById(id);
    }

    public void updateCategory(Category category) {
        categoryDAO.update(category);
    }
    public void addCategory(Category category) {
        categoryDAO.insert(category);
    }
    public void deleteCategory(int id) {
        if (categoryDAO.hasProduct(id)) {
            categoryDAO.deactivateById(id);
        } else {
            categoryDAO.deleteById(id);
        }
    }

}
