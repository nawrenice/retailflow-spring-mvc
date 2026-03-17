package org.example.springwebMVC.service;

import org.example.springwebMVC.dao.CategoryDao;
import org.example.springwebMVC.entity.Category;
import org.example.springwebMVC.model.CategoryModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoryService {

    @Autowired
    private CategoryDao categoryDao;

    @Transactional
    public Integer addCategory(CategoryModel categoryModel) {
        Category category = new Category();
        category.setCategoryName(categoryModel.getCategoryName());
        categoryDao.saveCategory(category);
        System.out.println("Created Category ID: " + category.getCategoryId()); // Log the ID
        return category.getCategoryId();   //return id of new category
    }


}
