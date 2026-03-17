package org.example.springwebMVC.dao;

import org.example.springwebMVC.entity.Category;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class CategoryDaoImpl implements CategoryDao {

    private final SessionFactory sessionFactory;

    public CategoryDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    @Transactional
    public void saveCategory(Category category) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getAllCategory() {
        List<Category> categoryList; ;
        Session session = sessionFactory.getCurrentSession();
        String hql= "from Category";
        try{
            Query query = session.createQuery(hql);
            categoryList = query.list();

        }catch (Exception e){
            System.err.println("Error finding all Categories: " + e.getMessage());
            return null;
        }
        return categoryList;
    }

    @Override
    @Transactional(readOnly = true)
    public Category findCategoryById(Integer categoryId) {
        Session session = sessionFactory.getCurrentSession();
        return (Category) session.get(Category.class, categoryId); // Fetch the category by ID
    }

    @Override
    @Transactional(readOnly = true)
    public Category findCategoryByName(String categoryName) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "from Category where categoryName=:categoryName";
        Query query = session.createQuery(hql);
        query.setParameter("categoryName", categoryName);
        return (Category) query.uniqueResult();

    }
}
