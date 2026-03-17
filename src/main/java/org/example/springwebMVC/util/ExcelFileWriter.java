package org.example.springwebMVC.util;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.springwebMVC.model.CategoryModel;
import org.example.springwebMVC.model.InventoryModel;

import java.util.List;

public class ExcelFileWriter {

    //Method to write inventory data to Excel Workbook
    public static Workbook createWorkbook(List<CategoryModel> categoryModelList) {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Inventory");

        //create header row
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Category");
        headerRow.createCell(1).setCellValue("Inventory Name");
        headerRow.createCell(2).setCellValue("Quantity");
        headerRow.createCell(3).setCellValue("Price");
        headerRow.createCell(4).setCellValue("Description");

        //populate the data rows
        int rowCount = 1;
        for (CategoryModel categoryModel : categoryModelList) {
            //handle null category name
            String categoryName = categoryModel.getCategoryName() != null ? categoryModel.getCategoryName() : "";

            for (InventoryModel inventoryModel : categoryModel.getInventoryList()) {
                Row row = sheet.createRow(rowCount++);
                row.createCell(0).setCellValue(categoryName);

                //handle null inventoryName
                String inventoryName = inventoryModel.getInventoryName() != null ? inventoryModel.getInventoryName() : "";

                row.createCell(1).setCellValue(inventoryName);

                //handle null values for quantity
                Integer quantity = inventoryModel.getQuantity() != null ? inventoryModel.getQuantity() : 0;

                row.createCell(2).setCellValue(quantity);

                //handle null price
                Double price = inventoryModel.getPrice() != null ? inventoryModel.getPrice() : 0.0;

                row.createCell(3).setCellValue(price);

                //handle null description
                String description = inventoryModel.getDescription() != null ? inventoryModel.getDescription() : "";
                row.createCell(4).setCellValue(description);

            }
        }
        return workbook;


    }
}
