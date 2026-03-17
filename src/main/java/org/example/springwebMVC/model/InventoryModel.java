package org.example.springwebMVC.model;

import lombok.Data;

@Data
public class InventoryModel {
    private Integer inventoryId;
    private String inventoryName;
    private Integer quantity;
    private Double price;
    private String description;
    private Integer categoryId;  // Foreign key reference to Category
}
