package com.example.RoomioStayzy.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/owner")
public class OwnerController {
    @GetMapping()
    public String home(){
        return "owner/index";
    }
    @GetMapping("/detail")
        public String owner() {
        return "owner/owner_detail";
    }
}
