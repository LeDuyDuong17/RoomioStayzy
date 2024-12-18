package com.example.RoomioStayzy.controllers;

import com.example.RoomioStayzy.entities.Housing;
import com.example.RoomioStayzy.services.HousingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/housing")
public class HousingController {

    @Autowired
    private HousingService housingService;

    // 1. CREATE - Hiển thị form thêm Housing
    @GetMapping("/add")
    public String showAddHousingForm(Model model) {
        model.addAttribute("housing", new Housing());
        return "housing/add"; // Trả về trang thêm Housing (add.html)
    }

    @PostMapping("/add")
    public String addHousing(@ModelAttribute Housing housing, Model model) {
        try {
            if (housing.getFacilities() != null) {
                housing.getFacilities().removeIf(facility -> facility.getName() == null || facility.getName().isEmpty());
            }
            housingService.addHousingAndFacilities(housing);
            model.addAttribute("message", "Housing and Facilities added successfully!");
            return "redirect:/housing/list";
        } catch (Exception e) {
            model.addAttribute("message", "Error adding Housing or Facilities: " + e.getMessage());
            return "error";
        }
    }

    // 2. READ - Hiển thị danh sách tất cả Housing
    @GetMapping("/list")
    public String listHousings(Model model) {
        List<Housing> housings = housingService.getAllHousings();
        model.addAttribute("housings", housings);
        return "housing/list"; // Trả về trang danh sách Housing (list.html)
    }

    // 3. UPDATE - Hiển thị form chỉnh sửa Housing
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Housing housing = housingService.getHousingById(id);
        if (housing == null) {
            model.addAttribute("message", "Housing not found!");
            return "error";
        }
        model.addAttribute("housing", housing);
        return "housing/edit"; // Trả về trang chỉnh sửa Housing (edit.html)
    }

    @PostMapping("/edit")
    public String updateHousing(@ModelAttribute Housing housing, Model model) {
        try {
            housingService.updateHousing(housing);
            model.addAttribute("message", "Housing updated successfully!");
            return "redirect:/housing/list";
        } catch (Exception e) {
            model.addAttribute("message", "Error updating Housing: " + e.getMessage());
            return "error";
        }
    }

    // 4. DELETE - Xóa Housing theo ID
    @GetMapping("/delete/{id}")
    public String deleteHousing(@PathVariable Long id, Model model) {
        try {
            housingService.deleteHousing(id);
            model.addAttribute("message", "Housing deleted successfully!");
            return "redirect:/housing/list";
        } catch (Exception e) {
            model.addAttribute("message", "Error deleting Housing: " + e.getMessage());
            return "error";
        }
    }
}
