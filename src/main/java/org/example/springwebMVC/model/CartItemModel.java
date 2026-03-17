package org.example.springwebMVC.model;

import lombok.Data;

@Data
public class CartItemModel {
    private Integer itemId;
    private Integer quantity;
    private InventoryModel inventoryModel; //reference to inventory model
//    private CustomerCartModel customerCartModel; //reference to customer cart model

}
