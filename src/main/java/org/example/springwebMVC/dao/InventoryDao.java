package org.example.springwebMVC.dao;

import org.example.springwebMVC.entity.Inventory;

import java.util.List;

public interface InventoryDao {
    void saveOrUpdate(Inventory inventory);
    void deleteInventory(Inventory inventory);
    Inventory findByInventoryName(String inventoryName);
    Inventory findByInventoryId(Integer inventoryId);

    List<Inventory> findAllInventory();
}
