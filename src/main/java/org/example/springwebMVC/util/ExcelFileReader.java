package org.example.springwebMVC.util;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.springwebMVC.entity.Category;
import org.example.springwebMVC.entity.Inventory;
import org.example.springwebMVC.model.CategoryModel;
import org.example.springwebMVC.model.InventoryModel;

import java.util.*;

public class ExcelFileReader {

    //method to convert excel data to a map of categories and their associated inventories

    public static Map<CategoryModel, List<InventoryModel>> excelToMap(XSSFWorkbook workbook) {
        Map<CategoryModel, List<InventoryModel>> map = new HashMap<>();
        XSSFSheet sheet = workbook.getSheetAt(0);
        Iterator<Row> rowIterator = sheet.iterator();
        rowIterator.next();   //skip the header row

        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            Iterator<Cell> cellIterator = row.cellIterator();
            InventoryModel inventoryModel = new InventoryModel();
            CategoryModel categoryModel = new CategoryModel();

            while (cellIterator.hasNext()) {
                Cell cell = cellIterator.next();
                int posOfCell = cell.getColumnIndex();
                switch (posOfCell) {
                    case 0: //category name
                        categoryModel.setCategoryName(cell.getStringCellValue().trim());
                        break;
                    case 1: // inventory name
                        inventoryModel.setInventoryName(cell.getStringCellValue().trim());
                        break;
                    case 2: //inventory quantity
                        if(cell.getCellType() == CellType.NUMERIC) {
                            inventoryModel.setQuantity((int) cell.getNumericCellValue());
                        }else{
                            inventoryModel.setQuantity(0);
                        }
                        break;
                    case 3: // inventory price
                        if(cell.getCellType() == CellType.NUMERIC) {
                            inventoryModel.setPrice(cell.getNumericCellValue());
                        }else{
                            inventoryModel.setPrice(0.0);
                        }
                        break;
                    case 4: // inventory description
                        inventoryModel.setDescription(cell.getStringCellValue().trim());
                        break;

                }
            }
            //Add inventory to the respective category in the map
            if(map.containsKey(categoryModel)){
                map.get(categoryModel).add(inventoryModel);
            }else{
                List<InventoryModel> inventoryModelList = new ArrayList<>();
                inventoryModelList.add(inventoryModel);
                map.put(categoryModel,inventoryModelList);
            }
        }
        return map;
    }
}
