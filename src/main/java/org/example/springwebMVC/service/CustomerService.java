package org.example.springwebMVC.service;

import org.example.springwebMVC.dao.CategoryDao;
import org.example.springwebMVC.dao.CustomerCartDao;
import org.example.springwebMVC.dao.InventoryDao;
import org.example.springwebMVC.dao.UserDao;
import org.example.springwebMVC.entity.*;
import org.example.springwebMVC.model.*;
import org.example.springwebMVC.util.CartMapper;
import org.example.springwebMVC.util.EntityModelMapper;
import org.example.springwebMVC.util.InventoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpSession;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.example.springwebMVC.util.EntityModelMapper.toModel;

@Service
public class CustomerService {

    @Autowired
    private CustomerCartDao customerCartDao;


    @Autowired
    private InventoryDao inventoryDao;

    @Autowired
    private CategoryDao categoryDao;

    @Autowired
    private UserDao userDao;


    //Category list
    public List<CategoryModel> getCategories() {
        List<Category> categories = categoryDao.getAllCategory();
        return categories.stream()
                .map(InventoryMapper::toCategoryModel)
                .collect(Collectors.toList());
    }

    //all roles
    public List<RoleModel> getAllRoles() {
        List<Role> roles = userDao.findAllRoles();
        return roles.stream()
                .map(EntityModelMapper::toRoleModel)
                .collect(Collectors.toList());
    }

    public CategoryModel getInventoryByCategoryId(Integer categoryId) {
        Category category = categoryDao.findCategoryById(categoryId);

        //check if category is null
        if(category == null) {
            System.out.println("Category not found for id " + categoryId);
            return null;
        }
        return InventoryMapper.toCategoryModel(category);
//        CategoryModel categoryModel = InventoryMapper.toCategoryModel(category);
//        System.out.println("***** FETCHED INVENTORY *** " + categoryModel);
//        return categoryModel;
    }


    public boolean addInventoryToCart(UserModel customer, Integer inventoryId, Integer quantity) {
        Inventory inventory = inventoryDao.findByInventoryId(inventoryId);
        if (inventory != null && inventory.getQuantity() >= quantity) {
            CustomerCart customerCart = customerCartDao.getCustomerCartByCustomerId(customer.getUserId());

            //check if customer cart exists
            if(customerCart == null) {

                //debug:
                System.out.println("Customer cart does not exist for user ID: " + customer.getUserId());

                customerCart = new CustomerCart();
                customerCart.setCustomer(userDao.findUserById(customer.getUserId()));
                customerCart.setCartItemsSet(new HashSet<>());
            }else{
                System.out.println("Customer cart found: " + customerCart);
            }

            //create new cartItem
            CartItems cartItem = new CartItems();
            cartItem.setInventory(inventory);
            cartItem.setQuantity(quantity);
            cartItem.setCustomerCart(customerCart);

            //add the cart item to the cart
            customerCart.getCartItemsSet().add(cartItem);

            //save the updated cart
            customerCartDao.saveCustomerCart(customerCart);
            return true;
        }
        return false;
    }


    public CustomerCartModel getCartItems(UserModel customer) {
        CustomerCart customerCart = customerCartDao.getCustomerCartByCustomerId(customer.getUserId());
        // Convert CustomerCart to CustomerCartModel
        // Add conversion logic here...
        return convertToModel(customerCart);
    }


    public boolean removeFromCart(Integer cartId, Integer itemId) {
        return customerCartDao.removeItemById(cartId, itemId);
    }


    private CustomerCartModel convertToModel(CustomerCart customerCart) {
        if (customerCart == null) {
            return null; // Handle the case where the customer cart is null
        }

        CustomerCartModel cartModel = new CustomerCartModel();
        cartModel.setCartId(customerCart.getCartId());

        // Convert the set of CartItems to CartItemModels
        Set<CartItemModel> cartItemModels = new HashSet<>();
        for (CartItems cartItem : customerCart.getCartItemsSet()) {
            CartItemModel itemModel = new CartItemModel();
            itemModel.setItemId(cartItem.getItemId());
            itemModel.setQuantity(cartItem.getQuantity());

            // Convert Inventory to InventoryModel
            InventoryModel inventoryModel = new InventoryModel();
            inventoryModel.setInventoryId(cartItem.getInventory().getInventoryId());
            inventoryModel.setInventoryName(cartItem.getInventory().getInventoryName());
            inventoryModel.setQuantity(cartItem.getInventory().getQuantity());
            inventoryModel.setPrice(cartItem.getInventory().getPrice());
            inventoryModel.setDescription(cartItem.getInventory().getDescription());

            itemModel.setInventoryModel(inventoryModel);
            cartItemModels.add(itemModel);
        }

        cartModel.setCartItemModelSet(cartItemModels);
        return cartModel;
    }

    public void clearCart(UserModel customer) {
        CustomerCart customerCart = customerCartDao.getCustomerCartByCustomerId(customer.getUserId());
        if(customerCart != null) {
            customerCart.getCartItemsSet().clear();  //clear the items
            System.out.println("Successfully cleared cart for user : " + customerCart);
            customerCartDao.saveCustomerCart(customerCart); //save the cart

        }else{
            System.out.println("Customer cart does not exist for user: " + customer.getName());
        }
    }














    public boolean isCustomerLoggedIn(HttpSession session) {
        UserModel customer = (UserModel) session.getAttribute("loggedInUser");
        String userRole = (String)session.getAttribute("userRole");
        return customer != null && "CUSTOMER".equals(userRole);
    }


}

