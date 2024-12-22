package com.example.RoomioStayzy.controllers;

import com.example.RoomioStayzy.entities.Housing;
import com.example.RoomioStayzy.services.HousingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {
    @Autowired
    private HousingService housingService;
    @GetMapping("/home")
    public String homePage(Model model) {
        List<Housing> housingList = housingService.getHousingsByStatus(Housing.Status.APPROVED);
        model.addAttribute("houses", housingList);
        return "user/homepage";
    }
//    @GetMapping("/owner")
//    public String owner() {
//        return "user/owner_detail";
//    }
}
