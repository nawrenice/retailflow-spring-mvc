package org.example.springwebMVC.service;

import org.example.springwebMVC.dao.CategoryDao;
import org.example.springwebMVC.dao.InventoryDao;
import org.example.springwebMVC.entity.Category;
import org.example.springwebMVC.entity.Inventory;
import org.example.springwebMVC.model.InventoryModel;
import org.example.springwebMVC.util.InventoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    @Autowired
    private InventoryDao inventoryDao;

    @Autowired
    private CategoryDao categoryDao;

    @Transactional
    public void addInventory(InventoryModel inventoryModel) {
        Inventory inventory = new Inventory();
        inventory.setInventoryName(inventoryModel.getInventoryName());
        inventory.setQuantity(inventoryModel.getQuantity());
        inventory.setPrice(inventoryModel.getPrice());
        inventory.setDescription(inventoryModel.getDescription());

        // Retrieve the existing category instead of creating a new one
        Category category = categoryDao.findCategoryById(inventoryModel.getCategoryId()); // Implement this method in CategoryDao
        if (category == null) {
            throw new IllegalArgumentException("Category with ID " + inventoryModel.getCategoryId() + " does not exist.");
        }
        inventory.setCategory(category);

        inventoryDao.saveOrUpdate(inventory);
    }

    @Transactional(readOnly = true)
    public List<InventoryModel> getAllInventories() {
        List<Inventory> inventories = inventoryDao.findAllInventory(); // Ensure you have this method in your InventoryDao
        return inventories.stream().map(InventoryMapper::toInventoryModel).collect(Collectors.toList());
    }

}
