package org.example.springwebMVC.util;

import org.example.springwebMVC.entity.Category;
import org.example.springwebMVC.entity.Inventory;
import org.example.springwebMVC.model.CategoryModel;
import org.example.springwebMVC.model.InventoryModel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryMapper {

   //convert Inventory entity to inventory model
    public static InventoryModel toInventoryModel(Inventory inventory) {
        InventoryModel inventoryModel = new InventoryModel();

        inventoryModel.setInventoryId(inventory.getInventoryId());
        inventoryModel.setInventoryName(inventory.getInventoryName());
        inventoryModel.setPrice(inventory.getPrice());
        inventoryModel.setQuantity(inventory.getQuantity());
        inventoryModel.setDescription(inventory.getDescription());
        inventoryModel.setCategoryId(inventory.getCategory().getCategoryId());
        return inventoryModel;
    }


    //convert Inventory model to inventory entity
    public static Inventory toInventoryEntity(InventoryModel inventoryModel, Category existingCategory) {
        Inventory inventory = new Inventory();
        inventory.setInventoryId(inventoryModel.getInventoryId());
        inventory.setInventoryName(inventoryModel.getInventoryName());
        inventory.setPrice(inventoryModel.getPrice());
        inventory.setQuantity(inventoryModel.getQuantity());
        inventory.setDescription(inventoryModel.getDescription());
        inventory.setCategory(existingCategory);
        return inventory;
    }

    //convert Category to categoryModel
    public static CategoryModel toCategoryModel(Category category) {
        if (category == null) {
            return null; // Handle null case
        }

        CategoryModel categoryModel = new CategoryModel();
        categoryModel.setCategoryId(category.getCategoryId());
        categoryModel.setCategoryName(category.getCategoryName());

        //convert inventoryItems to inventoryModel
        List<InventoryModel> inventoryModels = category.getInventoryList().stream()
                .map(InventoryMapper::toInventoryModel)
                .collect(Collectors.toList());

        categoryModel.setInventoryList(inventoryModels);
        return categoryModel;
    }

    //convert categoryModel to category
    public static Category toCategoryEntity(CategoryModel categoryModel) {
        Category category = new Category();
        category.setCategoryId(categoryModel.getCategoryId());
        category.setCategoryName(categoryModel.getCategoryName());
        return category;
    }

    public static void updateInventoryEntity(Inventory inventory, InventoryModel inventoryModel) {
        inventory.setInventoryName(inventoryModel.getInventoryName());
        inventory.setPrice(inventoryModel.getPrice());
        inventory.setQuantity(inventoryModel.getQuantity());
        inventory.setDescription(inventoryModel.getDescription());
    }

}
