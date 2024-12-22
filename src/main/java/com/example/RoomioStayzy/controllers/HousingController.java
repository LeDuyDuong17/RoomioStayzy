package com.example.RoomioStayzy.controllers;

import com.example.RoomioStayzy.entities.Housing;
import com.example.RoomioStayzy.services.HousingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/house/")
public class HousingController {

    private static final String HOUSING_PATH = "house/";

    @Autowired
    private HousingService housingService;

    @GetMapping("add")
    public String showAddHousingForm(Model model) {
        model.addAttribute("housing", new Housing());
        return HOUSING_PATH + "add";
    }
    @PostMapping("add")
    public String addHousing(@ModelAttribute Housing housing, Model model, @RequestParam("image") MultipartFile image) {
        try {
            if (housing.getFacilities() != null) {
                housing.getFacilities().removeIf(facility -> facility.getName() == null || facility.getName().isEmpty());
            }
            if (!image.isEmpty()) {
                String imagePath = saveImage(image);
                housing.setImage_url(imagePath);
            }
            housingService.addHousingAndFacilities(housing);
            model.addAttribute("message", "Housing and Facilities added successfully!");
            return "redirect:/owner";
        } catch (Exception e) {
            System.out.println(e.getMessage());
            model.addAttribute("message", "Error adding Housing or Facilities: " + e.getMessage());
            return "error";
        }
    }
    @GetMapping("/list")
    public String listHousings(
            @RequestParam(value = "address", required = false) String address,
            @RequestParam(value = "status", required = false) Housing.Status status,
            @RequestParam(value = "houseType", required = false) Housing.HouseType houseType,
            Model model) {
        List<Housing> housings = housingService.getHousingsByCriteria(address, status, houseType);
        model.addAttribute("housings", housings);
        model.addAttribute("address", address);
        model.addAttribute("status", status);
        model.addAttribute("houseType", houseType);
        return "house/list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Housing housing = housingService.getHousingById(id);
        if (housing == null) {
            model.addAttribute("message", "Housing not found!");
            return "error";
        }
        model.addAttribute("housing", housing);
        return "house/edit";
    }
    @PostMapping("/edit")
    public String updateHousing(@ModelAttribute Housing housing, Model model) {
        try {
            housingService.updateHousing(housing);
            model.addAttribute("message", "Housing updated successfully!");
            return "redirect:/house/list";
        } catch (Exception e) {
            model.addAttribute("message", "Error updating Housing: " + e.getMessage());
            return "error";
        }
    }
    @GetMapping("/delete/{id}")
    public String deleteHousing(@PathVariable Long id, Model model) {
        try {
            housingService.deleteHousing(id);
            model.addAttribute("message", "Housing deleted successfully!");
            return "redirect:/house/list";
        } catch (Exception e) {
            model.addAttribute("message", "Error deleting Housing: " + e.getMessage());
            return "error";
        }
    }
    private String saveImage(MultipartFile image) throws IOException {
        String uploadDir = System.getProperty("user.dir") + "/uploads/images/";
        File uploadDirPath = new File(uploadDir);
        if (!uploadDirPath.exists()) {
            uploadDirPath.mkdirs(); // Tạo thư mục nếu chưa tồn tại
        }
        String imageName = UUID.randomUUID() + "_" + image.getOriginalFilename();
        File imageFile = new File(uploadDir + imageName);
        image.transferTo(imageFile);
        return "/uploads/images/" + imageName;
    }

}
