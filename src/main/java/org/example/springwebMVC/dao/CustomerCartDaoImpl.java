package org.example.springwebMVC.dao;

import org.example.springwebMVC.entity.CartItems;
import org.example.springwebMVC.entity.CustomerCart;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.annotation.Transactional;

public class CustomerCartDaoImpl implements CustomerCartDao {
    private final SessionFactory sessionFactory;

    public CustomerCartDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    @Override
    @Transactional
    public boolean saveCustomerCart(CustomerCart customerCart) {
        Session session = sessionFactory.getCurrentSession();
        session.merge(customerCart);
        return true;
    }

    @Override
    @Transactional
    public CustomerCart getCustomerCartByCustomerId(Integer customerId) {
     Session session = sessionFactory.getCurrentSession();
     String hql = "from CustomerCart where customer.userId = :userId";
     Query query = session.createQuery(hql);
     query.setParameter("userId", customerId);
     return (CustomerCart) query.uniqueResult();
    }

    @Override
    @Transactional
    public boolean removeItemById(Integer cartId, Integer itemId) {
       Session session = sessionFactory.getCurrentSession();
       String hql = "DELETE FROM CartItems c WHERE c.customerCart.cartId = :cartId AND c.itemId = :itemId";

       Query query = session.createQuery(hql);
       query.setParameter("itemId", itemId);
       query.setParameter("cartId", cartId);
       int result = query.executeUpdate();
       return result > 0;
    }
}
