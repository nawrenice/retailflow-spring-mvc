package org.example.springwebMVC.controller;

import org.example.springwebMVC.exception.CustomException;
import org.example.springwebMVC.model.CategoryModel;
import org.example.springwebMVC.model.CustomerCartModel;
import org.example.springwebMVC.model.InventoryModel;
import org.example.springwebMVC.model.UserModel;
import org.example.springwebMVC.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;


    @PostMapping("/dashboard")
    public String setupDashboard(Model model,
                                 HttpSession session) {
        UserModel customer = (UserModel) session.getAttribute("loggedInUser");
        if (!customerService.isCustomerLoggedIn(session)) {
            return "redirect:user/login";
        }
        List<CategoryModel> categoryModelList = customerService.getCategories();
        model.addAttribute("categoryModelList", categoryModelList);
        return "customerDashboard";
    }


    @GetMapping("/dashboard")
    public String showCustomerDashboard(@RequestParam(value = "categoryId", required = false) Integer categoryId,
                                        Model model,
                                        HttpSession session) {

        UserModel customer = (UserModel) session.getAttribute("loggedInUser");
        if (!customerService.isCustomerLoggedIn(session)) {
            return "redirect:user/login";
        }
        List<CategoryModel> categoryModelList = customerService.getCategories();
        model.addAttribute("categoryModelList", categoryModelList);
        model.addAttribute("customer", customer);
        if (categoryId != null) {
            CategoryModel categoryModel = customerService.getInventoryByCategoryId(categoryId);
            model.addAttribute("categoryModel", categoryModel);

//            System.out.println("********** " + categoryModel);
        }
        return "customerDashboard";
    }


    @PostMapping("/getInventory")
    public String getInventory(@RequestParam("categoryId") Integer categoryId,
                               HttpSession session,
                               Model model) {
        if (!customerService.isCustomerLoggedIn(session)) {
            return "redirect:/user/login";
        }
        if (categoryId != null) {
            return "redirect:/customer/dashboard?categoryId=" + categoryId;
        } else {
            throw new CustomException("Invalid categoryId");
        }
    }

    @PostMapping("/addToCart/{inventoryId}")
    public String addToCart(@PathVariable("inventoryId") Integer inventoryId,
                            @RequestParam Integer quantity,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        UserModel customer = (UserModel) session.getAttribute("loggedInUser");
        if (!customerService.isCustomerLoggedIn(session)) {
            return "redirect:user/login";
        } else {
            boolean added = customerService.addInventoryToCart(customer, inventoryId, quantity);
            redirectAttributes.addFlashAttribute("message", added ? "Successfully added" : "Error adding to cart");

            return "redirect:/customer/dashboard";
        }
    }

    @GetMapping("/cart")
    public String showCart(HttpSession session,
                           Model model) {
        UserModel customer = (UserModel) session.getAttribute("loggedInUser");
        if (customer == null) {
            return "redirect:/user/login";
        } else {
            CustomerCartModel customerCartModel = customerService.getCartItems(customer);
            model.addAttribute("customerCartModel", customerCartModel);
            model.addAttribute("customerModel", customer);
            return "customerCart";  //jsp for displaying cart items

        }
    }


    @GetMapping("/removeFromCart/{itemId}/{cartId}")
    public String removeFromCart(@PathVariable("itemId") Integer itemId,
                                 @PathVariable("cartId") Integer cartId,
                                 HttpSession session) {
        UserModel customer = (UserModel) session.getAttribute("loggedInUser");
        if (customer == null) {
            return "redirect:/user/login";
        } else {
            customerService.removeFromCart(cartId, itemId);
            return "redirect:/customer/cart";
        }
    }
//
//    @GetMapping("/checkout")
//    public String checkoutPage(HttpSession session) {
//        UserModel customer = (UserModel) session.getAttribute("loggedInUser");
//        if(customer == null) {
//            return "redirect:/user/login";
//        }
//        return "checkout";
//    }


    @GetMapping("/checkout")
    public String checkout(HttpSession session,
                           Model model) {
        UserModel customer = (UserModel) session.getAttribute("loggedInUser");
        if (customer == null) {
            return "redirect:/user/login";
        }
        CustomerCartModel customerCartModel = customerService.getCartItems(customer);
        if (customerCartModel.getCartItemModelSet().isEmpty()) {
            model.addAttribute("message", "Your cart is empty");
            return "redirect:/customer/cart";
        }

        //clear the cart after checkout
        customerService.clearCart(customer);
        System.out.println("Cart cleared for user " + customer.getName());

        model.addAttribute("customerCartModel", customerCartModel);
        model.addAttribute("customerModel", customer);
        return "checkout";  //return to checkout jsp
    }


}
