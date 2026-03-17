package org.example.springwebMVC.dao;

import org.example.springwebMVC.entity.CustomerCart;

public interface CustomerCartDao {
    boolean saveCustomerCart(CustomerCart customerCart);

    CustomerCart getCustomerCartByCustomerId(Integer customerId);

    boolean removeItemById(Integer cartId,  Integer itemId);
}
