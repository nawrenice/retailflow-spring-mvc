package org.example.springwebMVC.controller;

import org.example.springwebMVC.model.UserModel;
import org.example.springwebMVC.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/user/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userModel", new UserModel());
        return "register"; // JSP page name
    }

    @PostMapping("/user/registerUser")
    public String register(@ModelAttribute UserModel userModel, Model model) {
        try {
            userService.registerUser(userModel);
            model.addAttribute("success", "User registered successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Registration failed: " + e.getMessage());
        }
        return "register"; // Redirect back to the registration form
    }

    @GetMapping("/user/login")
    public String showLoginForm(Model model) {
        model.addAttribute("userModel", new UserModel());
        return "login"; // JSP page name for login
    }

    @PostMapping("/user/loginUser")
    public ModelAndView login(
            @RequestParam("userName") String userName,
            @RequestParam("password") String password,
            @RequestParam("selectedRole") String selectedRole,
            HttpSession session) {


        UserModel userModel = userService.login(userName, password, selectedRole);
//          userService.testPasswordEncoding();
        ModelAndView modelAndView = new ModelAndView();

        if (userModel != null) {
            //store user information in session
            session.setAttribute("loggedInUser", userModel);
            session.setAttribute("userRole", selectedRole);


                switch (selectedRole) {
                    case "ADMIN":
                        modelAndView.setViewName("redirect:/admin/dashboard");  //  admin page
                        break;
                    case "VENDOR":
                        modelAndView.setViewName("redirect:/vendor/dashboard"); //  vendor page
                        break;
                    case "CUSTOMER":
                        modelAndView.setViewName("redirect:/customer/dashboard"); //  customer page
                        break;
                    default:
                        modelAndView.setViewName("login"); // Redirect back to login on failure
                        break;
                }
                modelAndView.addObject("userModel", userModel);

        } else {
            modelAndView.setViewName("login");
            modelAndView.addObject("error", "Invalid credentials or role!!!");
        }
        return modelAndView;
    }


    @GetMapping("/user/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/user/login";
    }



}
