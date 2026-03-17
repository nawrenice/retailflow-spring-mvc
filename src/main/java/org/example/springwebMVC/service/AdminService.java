package org.example.springwebMVC.service;

import org.example.springwebMVC.dao.UserDao;
import org.example.springwebMVC.entity.Role;
import org.example.springwebMVC.entity.User;
import org.example.springwebMVC.model.UserModel;
import org.example.springwebMVC.util.EntityModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {
    @Autowired
    private UserDao userDao;

    @Transactional(readOnly = true)
    public List<UserModel> getAllUsers() {
        List<User> userList = userDao.findAllUsers();
        return userList.stream()
                .map(EntityModelMapper::toModel)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<UserModel> getAllVendors(){
        List<User> vendorList = userDao.findAllUsers();
        List<UserModel> vendorModelList = new ArrayList<>();

        for(User user : vendorList){
            if(user.getRoleSet().stream().anyMatch(role -> "VENDOR".equals(role.getRoleName()))){
                UserModel userModel = EntityModelMapper.toModel(user);
                vendorModelList.add(userModel);
            }
        }
        return vendorModelList;
    }


    @Transactional(readOnly = true)
    public List<UserModel> getAllCustomers() {
        List<User> customerList = userDao.findAllUsers();
        List<UserModel> customerModelList = new ArrayList<>();
        for(User user : customerList){
            if(user.getRoleSet().stream().anyMatch(role -> "CUSTOMER".equals(role.getRoleName()))){
                UserModel userModel = EntityModelMapper.toModel(user);
                customerModelList.add(userModel);
            }
        }
        return customerModelList;
    }



    @Transactional
    public void addRoleToUser(Integer userId, String roleName) {
        User user = userDao.findUserById(userId);
        if (user != null) {
            Role role = userDao.findByName(roleName);
            if (role == null) {
                role = new Role();
                role.setRoleName(roleName);
                userDao.saveRole(role);
            }
            user.getRoleSet().add(role);
            userDao.save(user);
        }else{
            throw new IllegalArgumentException("User not found with id: " + userId);
        }
    }

    @Transactional
    public void removeRoleFromUser(Integer userId, Integer roleId) {
        User user = userDao.findUserById(userId);
        if (user != null) {
            user.getRoleSet().removeIf(role -> role.getRoleId().equals(roleId));
            userDao.save(user);
        }else{
            throw new IllegalArgumentException("User not found with id: " + userId);
        }
    }

//    @Transactional
//    public UserModel deleteUser(Integer userId) {
//        User user = userDao.findUserById(userId);
//        if (user != null) {
//            userDao.deleteUserById(userId);
//            return EntityModelMapper.toModel(user);
//        }else{
//            throw new IllegalArgumentException("User not found with id: " + userId);
//        }
//    }



    public boolean isAdminLoggedIn(HttpSession session) {
        UserModel admin = (UserModel) session.getAttribute("loggedInUser");
        String userRole = (String)session.getAttribute("userRole");
        return admin != null && "ADMIN".equals(userRole);
    }



}
