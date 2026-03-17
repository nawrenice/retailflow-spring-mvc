package org.example.springwebMVC.controller;

import org.apache.poi.ss.usermodel.Workbook;
import org.example.springwebMVC.entity.User;
import org.example.springwebMVC.model.CategoryModel;
import org.example.springwebMVC.model.InventoryModel;
import org.example.springwebMVC.model.UserModel;
import org.example.springwebMVC.service.AdminService;
import org.example.springwebMVC.service.VendorService;
import org.example.springwebMVC.util.ExcelFileWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

@Controller
@RequestMapping("/vendor")
public class VendorController {

    @Autowired
    private VendorService vendorService;

    @Autowired
    private AdminService adminService;

    //display the vendor dashboard page
    @GetMapping("/dashboard")
    public ModelAndView showVendorDashboard(HttpSession session) {
        UserModel vendor = (UserModel) session.getAttribute("loggedInUser");
        if (!vendorService.isVendorLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }

        ModelAndView modelAndView = new ModelAndView("vendorDashboard");
        modelAndView.addObject("vendor", vendor);
        return modelAndView;
    }

    //****** ADD INVENTORY MANUALLY ******

    //display the addInventory page
    @GetMapping("/addInventoryPage")
    public ModelAndView showAddInventoryForm(HttpSession session) {
        if (!vendorService.isVendorLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }
        ModelAndView modelAndView = new ModelAndView("addInventory");
        modelAndView.addObject("inventoryModel", new InventoryModel());
        modelAndView.addObject("categoryModel", new CategoryModel());
        return modelAndView;
    }

    //handle the form submission
    @PostMapping("/addInventory")
    public ModelAndView addInventory(@ModelAttribute InventoryModel inventoryModel,
                                     @ModelAttribute CategoryModel categoryModel,
                                     HttpSession session) {
        if (!vendorService.isVendorLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }
        ModelAndView modelAndView = new ModelAndView("addInventory");
        boolean isSaved = vendorService.addInventory(inventoryModel, categoryModel);

        if (isSaved) {
            modelAndView.addObject("message", "Inventory added successfully....");

        } else {
            modelAndView.addObject("message", "Failed to add inventory......");
        }
        return modelAndView;
    }

    @RequestMapping("/viewInventory")
    public ModelAndView showInventoryList(HttpSession session) {
//        if (vendorService.isVendorLoggedIn(session) || adminService.isAdminLoggedIn(session)) {
//            ModelAndView modelAndView = new ModelAndView("viewAllInventory");
//            List<CategoryModel> categoryModelList = vendorService.getAllCategoriesWithInventories();
//            modelAndView.addObject("categoryModelList", categoryModelList);
//            return modelAndView;
//        } else {
//            return new ModelAndView("redirect:/user/login");
//        }

        if(vendorService.isVendorLoggedIn(session)) {
            session.setAttribute("userRole", "VENDOR");

        } else if (adminService.isAdminLoggedIn(session)) {
            session.setAttribute("userRole", "ADMIN");
        }else{
            return new ModelAndView("redirect:/user/login");
        }
        ModelAndView modelAndView = new ModelAndView("viewAllInventory");
            List<CategoryModel> categoryModelList = vendorService.getAllCategoriesWithInventories();
            modelAndView.addObject("categoryModelList", categoryModelList);
            return modelAndView;
    }


//****** ADD INVENTORY UPLOADING EXCEL FILE ******

    @GetMapping("/uploadExcelPage")
    public ModelAndView uploadExcelForm(HttpSession session) {
        if (!vendorService.isVendorLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }
        return new ModelAndView("uploadExcelPage");
    }

    @PostMapping("/uploadExcel")
    public ModelAndView uploadExcel(@RequestParam("file") MultipartFile file,
                                    HttpSession session) {
        if (!vendorService.isVendorLoggedIn(session)) {
            return new ModelAndView("redirect:/user/login");
        }
        ModelAndView modelAndView = new ModelAndView("uploadExcelPage");

        if (file.isEmpty()) {
            return modelAndView;
        }

        boolean isSuccess = this.vendorService.saveInventoryFromExcel(file);
        if (isSuccess) {
            modelAndView.addObject("message", "Inventory added successfully....");
        } else {
            modelAndView.addObject("message", "Failed to add inventory......");
        }

        //to refresh the inventory list
//        List<InventoryModel> inventoryModelList = vendorService.getAllInventories();
//        modelAndView.addObject("inventoryModelList", inventoryModelList);
        return modelAndView;


    }

    @GetMapping("/exportToExcel")
    public void exportToExcel(HttpServletResponse response,
                              HttpSession session) throws IOException {
//        if (!vendorService.isVendorLoggedIn(session)) {
//            response.sendRedirect("/user/login");
//            return;
//        }
        if (vendorService.isVendorLoggedIn(session) || adminService.isAdminLoggedIn(session)) {
            List<CategoryModel> categoryModelList = vendorService.getAllCategoriesWithInventories();
            Workbook workbook = ExcelFileWriter.createWorkbook(categoryModelList);

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=\"inventory.xlsx\"");

            try (OutputStream outputStream = response.getOutputStream()) {
                workbook.write(outputStream);
            }
        } else {
            response.sendRedirect("/user/login");
        }


    }







/*   //todo work later on update and delete and make sure use this part for Admin
    // Endpoint to handle the update inventory request
    @PostMapping("/update-inventory")
    public ModelAndView updateInventory(@ModelAttribute InventoryModel inventoryModel,
                                        @ModelAttribute CategoryModel categoryModel) {
        boolean isUpdated = vendorService.updateInventory(inventoryModel, categoryModel);

        ModelAndView modelAndView = new ModelAndView("viewAllInventory");
        if (isUpdated) {
            modelAndView.addObject("message", "Inventory updated successfully.");
        } else {
            modelAndView.addObject("error", "Failed to update inventory.");
        }

        // Refresh the inventory list
        List<InventoryModel> inventoryModelList = vendorService.getAllInventories();
        modelAndView.addObject("inventoryList", inventoryModelList);
        return modelAndView;
    }
    @DeleteMapping("/delete-inventory/{id}")
    public String deleteInventory(@PathVariable Integer id) {
        vendorService.deleteInventory(id); //  method to delete inventory
        return "redirect:/vendor/viewAllInventory"; // Redirect to the view All inventory
    }
    */

}
