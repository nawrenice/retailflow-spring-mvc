package org.example.springwebMVC.service;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.springwebMVC.dao.CategoryDao;
import org.example.springwebMVC.dao.InventoryDao;
import org.example.springwebMVC.entity.Category;
import org.example.springwebMVC.entity.Inventory;
import org.example.springwebMVC.model.CategoryModel;
import org.example.springwebMVC.model.InventoryModel;
import org.example.springwebMVC.model.UserModel;
import org.example.springwebMVC.util.ExcelFileReader;
import org.example.springwebMVC.util.InventoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class VendorService {

    @Autowired
    private InventoryDao inventoryDao;

    @Autowired
    private CategoryDao categoryDao;


    public boolean addInventory(InventoryModel inventoryModel, CategoryModel categoryModel) {

        try {
            //check if category exists, and if not, create it
            Category existingCategory = categoryDao.findCategoryByName(categoryModel.getCategoryName());
            if (existingCategory == null) {
                //create a new category if does not exist
                existingCategory = InventoryMapper.toCategoryEntity(categoryModel);
                categoryDao.saveCategory(existingCategory);
            }
            //Using Inventory mapper converting Inventory model to inventory entity
            Inventory inventory = InventoryMapper.toInventoryEntity(inventoryModel, existingCategory);

            //check if the inventory exists
            Inventory existngInventory = inventoryDao.findByInventoryName(inventory.getInventoryName());
            if (existngInventory == null) {
                inventoryDao.saveOrUpdate(inventory); //save the new inventory
            }
            return true;
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            return false;
        }
    }


    public List<CategoryModel> getAllCategoriesWithInventories() {
        List<Category> categoryList = categoryDao.getAllCategory();
        return categoryList.stream()
                .map(category -> {
                    CategoryModel categoryModel = new CategoryModel();
                    categoryModel.setCategoryName(category.getCategoryName());

                    //convert inventory entities to inventoryModel
                    List<InventoryModel> inventoryList = category.getInventoryList().stream()
                            .map(inventory -> InventoryMapper.toInventoryModel(inventory))
                            .collect(Collectors.toList());
                    categoryModel.setInventoryList(inventoryList);
                    return categoryModel;
                })
                .collect(Collectors.toList());
    }

    public boolean saveInventoryFromExcel(MultipartFile file) {
        try {
            //call helper method to process file
            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            Map<CategoryModel, List<InventoryModel>> map = ExcelFileReader.excelToMap(workbook);

            for (Map.Entry<CategoryModel, List<InventoryModel>> entry : map.entrySet()) {
                CategoryModel categoryModel = entry.getKey();
                List<InventoryModel> inventoryModelList = entry.getValue();

                //handle category persistence
                Category existingCategory = categoryDao.findCategoryByName(categoryModel.getCategoryName());
                if (existingCategory == null) {
                    existingCategory = new Category();
                    existingCategory.setCategoryName(categoryModel.getCategoryName());
                    categoryDao.saveCategory(existingCategory);
                }

                //handle inventory persistence
                for (InventoryModel inventoryModel : inventoryModelList) {
                    Inventory inventory = InventoryMapper.toInventoryEntity(inventoryModel, existingCategory);

                   //Ensure quantity and prices are not null
                    if(inventory.getQuantity() == null){
                        inventory.setQuantity(0);
                    }
                    if(inventory.getPrice() == null){
                        inventory.setPrice(0.0);
                    }

                    Inventory existngInventory = inventoryDao.findByInventoryName(inventory.getInventoryName());
                    if (existngInventory == null) {
                        inventoryDao.saveOrUpdate(inventory);
                    }
                }
            }


        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + e.getMessage());
            throw new RuntimeException("Failed to process the Excel file.");

        }
        return true;
    }




    // Method to find an inventory item by ID
    public InventoryModel findInventoryById(Integer inventoryId) {
        Inventory inventory = inventoryDao.findByInventoryId(inventoryId);
        return InventoryMapper.toInventoryModel(inventory); // Convert to InventoryModel
    }

/*  //todo work later on update and delete and make sure use this part for Admin
    public boolean updateInventory(InventoryModel inventoryModel, CategoryModel categoryModel) {
        try {
            // Fetch the existing inventory by ID
            Inventory existingInventory = inventoryDao.findByInventoryId(inventoryModel.getInventoryId());
            if (existingInventory == null) {
                return false; // Inventory not found
            }

            // Update the inventory properties using the mapper
            InventoryMapper.updateInventoryEntity(existingInventory, inventoryModel);

            // Handle category update
            Category existingCategory = categoryDao.findCategoryByName(categoryModel.getCategoryName());
            if (existingCategory == null) {
                // Create a new category if it doesn't exist
                existingCategory = new Category();
                existingCategory.setCategoryName(categoryModel.getCategoryName());
                categoryDao.saveCategory(existingCategory);
            }

            // Update the inventory's category
            existingInventory.setCategory(existingCategory);

            // Save the updated inventory
            inventoryDao.saveOrUpdate(existingInventory);
            return true; // Successfully updated
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            return false; // Update failed
        }
    }

    public boolean updateInventory(InventoryModel inventoryModel, CategoryModel categoryModel) {
        try {
            // Fetch the existing inventory item by ID
            Inventory existingInventory = inventoryDao.findByInventoryId(inventoryModel.getInventoryId());
            if (existingInventory == null) {
                // If the inventory is not found, log an error and return false
                System.err.println("Inventory not found for ID: " + inventoryModel.getInventoryId());
                return false;
            }

            // Update the existing inventory properties using the mapper
            InventoryMapper.updateInventoryEntity(existingInventory, inventoryModel);

            // Check if the category exists; if not, create a new category
            Category existingCategory = categoryDao.findCategoryByName(categoryModel.getCategoryName());
            if (existingCategory == null) {
                // Create a new category if it doesn't exist
                existingCategory = new Category();
                existingCategory.setCategoryName(categoryModel.getCategoryName());
                categoryDao.saveCategory(existingCategory); // Save the new category
            }

            // Update the inventory's category to the existing or newly created category
            existingInventory.setCategory(existingCategory);

            // Save the updated inventory back to the database
            inventoryDao.saveOrUpdate(existingInventory);
            return true; // Successfully updated
        } catch (Exception e) {
            // Log any exceptions that occur during the update process
            System.err.println("Error updating inventory: " + e.getMessage());
            return false; // Update failed
        }
    }

    public void deleteInventory(Integer inventoryId) {
        // Fetch the inventory item to be deleted by ID
        Inventory inventory = inventoryDao.findByInventoryId(inventoryId);
        if (inventory != null) {
            // If the inventory is found, delete it from the database
            inventoryDao.deleteInventory(inventory);
        } else {
            // If the inventory is not found, log an error
            System.err.println("Inventory not found for ID: " + inventoryId);
        }
    }

*/

    public List<InventoryModel> getAllInventories() {
        List<Inventory> inventoryList = inventoryDao.findAllInventory();
        return inventoryList.stream()
                .map(InventoryMapper::toInventoryModel)
                .collect(Collectors.toList());
    }



    public boolean isVendorLoggedIn(HttpSession session) {
        UserModel vendor = (UserModel) session.getAttribute("loggedInUser");
        String userRole = (String)session.getAttribute("userRole");
        return vendor != null && "VENDOR".equals(userRole);
    }


}

