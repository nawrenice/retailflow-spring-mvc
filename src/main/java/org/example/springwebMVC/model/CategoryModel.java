package org.example.springwebMVC.model;

import lombok.Data;

import java.util.List;

@Data
public class CategoryModel {
    private Integer categoryId;
    private String categoryName;
    private List<InventoryModel> inventoryList;
}
