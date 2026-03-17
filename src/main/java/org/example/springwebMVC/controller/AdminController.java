package org.example.springwebMVC.controller;

import org.example.springwebMVC.entity.User;
import org.example.springwebMVC.model.UserModel;
import org.example.springwebMVC.service.AdminService;
import org.example.springwebMVC.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public ModelAndView showAdminDashboard(HttpSession session) {
        UserModel admin = (UserModel) session.getAttribute("loggedInUser");
        if (!adminService.isAdminLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }
    ModelAndView modelAndView = new ModelAndView("adminDashboard");

    //fetch all customers and vendors from the service
        List<UserModel> vendors  = adminService.getAllVendors();
        List<UserModel> customers = adminService.getAllCustomers();
        modelAndView.addObject("vendors", vendors);
        modelAndView.addObject("customers", customers);
        modelAndView.addObject("userModel", admin);
        return modelAndView;
    }

    @GetMapping("/viewAllUsersPage")
    public ModelAndView showAllUsers(HttpSession session) {
        if (!adminService.isAdminLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }
        ModelAndView modelAndView = new ModelAndView("viewAllUsers");
        List<UserModel> userModels = adminService.getAllUsers();
        modelAndView.addObject("userModels", userModels);
        return modelAndView;
    }

    @PostMapping("/addRole/{userId}")
    public ModelAndView addRole(@PathVariable String userId,
                                String role,
                                HttpSession session) {
        if (!adminService.isAdminLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }

        Integer id;
        try{
            id = Integer.parseInt(userId); //parse userId to Integer
        }catch (NumberFormatException e){
            return new ModelAndView("errorPage").addObject("message", "Invalid user ID");
        }

        ModelAndView modelAndView = new ModelAndView();
        // Check if a valid role is selected
        if (role == null || role.isEmpty() || role.equals("Select Role")) {
            // Optionally add an error message
            modelAndView.setViewName("redirect:/admin/viewAllUsersPage"); // Redirect back to same page
            modelAndView.addObject("error", "Please select a valid role.");
            return modelAndView;
        }

        adminService.addRoleToUser(id, role);
        return showAllUsers(session); //refresh the admin dashboard
    }

    @GetMapping("/deleteRole/{userId}/{roleId}")
    public ModelAndView removeRole(@PathVariable String userId,
                                   @PathVariable String roleId,
                                   HttpSession session) {
        if (!adminService.isAdminLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }
        Integer userIdInt, roleIdInt;
        try{
            userIdInt = Integer.parseInt(userId);
            roleIdInt = Integer.parseInt(roleId);
        }catch (NumberFormatException e){
            return new ModelAndView("errorPage").addObject("message", "Invalid user ID or role Id");
        }
        adminService.removeRoleFromUser(userIdInt, roleIdInt);
        return showAllUsers(session); //refresh admin dashboard
    }

//    @PostMapping("/deleteUser/{userId}")
//    public ModelAndView deleteUser(@PathVariable String userId) {
//        Integer userIdInt;
//        try {
//            userIdInt = Integer.parseInt(userId);
//        }catch (NumberFormatException e){
//            return new ModelAndView("errorPage").addObject("message", "Invalid user ID");
//        }
//        adminService.deleteUser(userIdInt);
//        return showAllUsers();
//    }
}
