package org.example.springwebMVC.dao;

import org.example.springwebMVC.entity.Role;
import org.example.springwebMVC.entity.User;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class UserDaoImpl implements UserDao {
    private SessionFactory sessionFactory;

    public UserDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    @Override
    @Transactional
    public void save(User user) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User findByUsername(String userName) {
        User user = null;
        Session session = sessionFactory.getCurrentSession();
        String hql= "from User where userName= :userName";
        try {
            Query query = session.createQuery(hql);
            query.setParameter("userName", userName);
            user = (User) query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error finding user by username: " + e.getMessage());
        }
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public User findUserById(Integer userId) {
        Session session = sessionFactory.getCurrentSession();
        return (User) session.get(User.class, userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAllUsers() {
        List<User> users;
        Session session = sessionFactory.getCurrentSession();
        String hql= "from User";
        try{
            Query query = session.createQuery(hql);
            users = query.list();

        }catch (Exception e){
            System.err.println("Error finding all users: " + e.getMessage());
            return null;
        }
        return users;
    }

//    @Override
//    @Transactional
//    public void deleteUserById(Integer id) {
//        Session session = sessionFactory.getCurrentSession();
//        session.delete(findUserById(id));
//    }

    @Override
    public Role findByName(String roleName) {
        Session session = sessionFactory.getCurrentSession();
        Role role= null;
        String hql= "from Role where roleName = :roleName";
        try{
            Query query = session.createQuery(hql);
            query.setParameter("roleName", roleName);
            role = (Role) query.uniqueResult();
            System.out.println("Role: " + role);
        } catch (Exception e) {
            System.err.println("Error finding role by name: " + e.getMessage());
          //  return role;
        }
        return role;
    }

    @Override
    public void saveRole(Role role) {
        Session session = sessionFactory.getCurrentSession();
        session.save(role);
    }

    @Override
    public List<Role> findAllRoles() {
        List<Role> roles;
        Session session = sessionFactory.getCurrentSession();
        String hql= "from Role";
        try{
            roles = session.createQuery(hql).list();
        }catch (Exception e){
            System.err.println("Error finding all roles: " + e.getMessage());
            return null;
        }
        return roles;
    }
}
