package org.example.springwebMVC.model;

import lombok.Data;

@Data
public class InventoryExportModel {
    private String categoryName;
    private String inventoryName;
    private Integer quantity;
    private Double price;
    private String description;
}
