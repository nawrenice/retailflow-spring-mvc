package org.example.springwebMVC.dao;

import org.example.springwebMVC.entity.Role;
import org.example.springwebMVC.entity.User;

import java.util.List;

public interface UserDao {

    //user methods
    void save(User user);
    User findByUsername(String userName);
    User findUserById(Integer id);
    List<User> findAllUsers();
//    void deleteUserById(Integer id);


    //role methods
    Role findByName(String roleName);
    void saveRole(Role role);
    List<Role> findAllRoles();
}
