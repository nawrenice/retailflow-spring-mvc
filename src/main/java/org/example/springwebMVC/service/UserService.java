package org.example.springwebMVC.service;

import org.example.springwebMVC.dao.UserDao;
import org.example.springwebMVC.entity.Role;
import org.example.springwebMVC.entity.User;
import org.example.springwebMVC.model.UserModel;
import org.example.springwebMVC.util.EntityModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private UserDao userDao;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Transactional
    public void registerUser(UserModel userModel) {
        User user = EntityModelMapper.toEntity(userModel);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        //fetch role from the db
        Role role = userDao.findByName(userModel.getSelectedRole());
        if (role != null) {
            user.getRoleSet().add(role);
        }else{
            // If the role does not exist, create a new one (if required)
            role = new Role();
            role.setRoleName(userModel.getSelectedRole());
            userDao.saveRole(role); // Save new role
            user.getRoleSet().add(role);
        }

        userDao.save(user);
    }
/*
    @Transactional
    public UserModel login(String username, String password, String selectedRole) {
        System.out.println("******Inside the user service******");
        System.out.println("Username : " + username);
        System.out.println("Password : " + password);
        System.out.println("Selected Role : " + selectedRole);
        // Check if any input is null
        if (username == null || password == null || selectedRole == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }

        User user = userDao.findByUsername(username);

        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        // Check if the role matches
        boolean roleExists = user.getRoleSet().stream()
                .anyMatch(role -> role.getRoleName().equals(selectedRole));
        if (!roleExists) {
            throw new IllegalArgumentException("Role does not match");
        }

        return EntityModelMapper.toModel(user);
    }*/

    @Transactional
    public UserModel login(String userName, String password, String selectedRole) {
        User user = userDao.findByUsername(userName); // Fetch user by username

        if (user != null) {
            // Print for debugging
            System.out.println("Stored Password: " + user.getPassword());
            System.out.println("Input Password: " + password);

            // Check if the provided password matches the stored password
            if (passwordEncoder.matches(password, user.getPassword())) {
                // Password matches, now check for role
                for (Role role : user.getRoleSet()) {
                    if (role.getRoleName().equals(selectedRole)) {
                        return EntityModelMapper.toModel(user); // Return UserModel
                    }
                }
            } else {
                System.out.println("Password does not match.");
            }
        } else {
            System.out.println("User not found.");
        }
        return null; // If user is null or password doesn't match
    }

   /* //Testing if encoder works properly
    public void testPasswordEncoding() {
        String rawPassword = "naren123"; // The password you want to test
        String encodedPassword = passwordEncoder.encode(rawPassword);
        System.out.println("Encoded Password: " + encodedPassword);

        // Simulate login check
        boolean matches = passwordEncoder.matches(rawPassword, encodedPassword);
        System.out.println("Passwords match: " + matches); // Should print true
    }*/

    @Transactional(readOnly = true)
    public List<UserModel> getAllUsers() {
        List<User> userList = userDao.findAllUsers();
        return userList.stream()
                .map(EntityModelMapper::toModel) //convert User to UserModel
                .collect(Collectors.toList());
    }



}
