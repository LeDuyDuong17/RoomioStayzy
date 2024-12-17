package com.example.RoomioStayzy.controllers;

import com.example.RoomioStayzy.entities.Facility;
import com.example.RoomioStayzy.entities.Housing;
import com.example.RoomioStayzy.services.FacilityService;
import com.example.RoomioStayzy.services.HousingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/facilities")
public class FacilityController {

    private final FacilityService facilityService;
    private final HousingService housingService;

    public FacilityController(FacilityService facilityService, HousingService housingService) {
        this.facilityService = facilityService;
        this.housingService = housingService;
    }

    // Hiển thị danh sách Facilities
    @GetMapping
    public String getFacilities(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) Double minCost,
            @RequestParam(required = false) Double maxCost,
            @RequestParam(required = false) Long housingId,
            Model model) {

        List<Facility> facilities = facilityService.searchFacilities(name, available, minCost, maxCost);

        // Đưa danh sách Facilities vào Model
        model.addAttribute("facilities", facilities);
        model.addAttribute("housingList", housingService.getAllHousings()); // Danh sách Housing để filter
        return "facilities/list"; // Trả về template `facilities/list.html`
    }

    // Hiển thị form thêm mới Facility
    @GetMapping("/create")
    public String createFacilityForm(Model model) {
        model.addAttribute("facility", new Facility());
        model.addAttribute("housingList", housingService.getAllHousings()); // Danh sách Housing
        return "facilities/create";
    }

    // Lưu Facility mới
    @PostMapping
    public String saveFacility(@ModelAttribute Facility facility) {
        facilityService.saveFacility(facility);
        return "redirect:/facilities"; // Chuyển hướng về danh sách Facilities
    }

    // Xóa Facility
    @GetMapping("/delete/{id}")
    public String deleteFacility(@PathVariable Long id) {
        facilityService.deleteFacility(id);
        return "redirect:/facilities";
    }
}

