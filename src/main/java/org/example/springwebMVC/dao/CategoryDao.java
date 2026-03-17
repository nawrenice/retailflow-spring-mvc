package org.example.springwebMVC.dao;

import org.example.springwebMVC.entity.Category;

import java.util.List;

public interface CategoryDao {

    void saveCategory(Category category);
    List<Category> getAllCategory();

    Category findCategoryById(Integer categoryId);

    Category findCategoryByName(String name);
}
