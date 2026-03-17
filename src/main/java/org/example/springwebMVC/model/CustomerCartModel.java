package org.example.springwebMVC.model;

import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class CustomerCartModel {
    private Integer cartId;
    private Integer userId;  //reference to the user
    private Integer inventoryId;
    private Set<CartItemModel> cartItemModelSet;

}
