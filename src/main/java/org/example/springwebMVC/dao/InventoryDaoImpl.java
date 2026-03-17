package org.example.springwebMVC.dao;

import org.example.springwebMVC.entity.Inventory;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public class InventoryDaoImpl implements InventoryDao {

    private final SessionFactory sessionFactory;

    public InventoryDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    @Transactional
    public void saveOrUpdate(Inventory inventory) {
        Session session = sessionFactory.getCurrentSession();
        session.saveOrUpdate(inventory);
    }

    @Override
    @Transactional
    public void deleteInventory(Inventory inventory) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(inventory);
    }

    @Override
    @Transactional(readOnly = true)
    public Inventory findByInventoryName(String inventoryName) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "FROM Inventory WHERE inventoryName = :inventoryName";

        Query query = session.createQuery(hql);
        query.setParameter("inventoryName", inventoryName);
        return (Inventory) query.uniqueResult();
    }

    @Override
    @Transactional(readOnly = true)
    public Inventory findByInventoryId(Integer inventoryId) {
       Session session = sessionFactory.openSession();
       return (Inventory) session.get(Inventory.class, inventoryId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Inventory> findAllInventory() {
       List<Inventory> inventoryList;
       Session session = sessionFactory.getCurrentSession();
       String hql = "FROM Inventory";
       try{
           inventoryList = session.createQuery(hql).list();

       }catch (Exception e){
           System.err.println(e.getMessage());
           return null;
       }
       return inventoryList;
    }
}
