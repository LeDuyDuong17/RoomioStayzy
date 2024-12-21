package com.example.RoomioStayzy.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class HomepageController {
    @GetMapping("/home")
    public String home() {
        return "user/homepage";
    }
//    @GetMapping("/owner")
//    public String owner() {
//        return "user/owner_detail";
//    }
}
