package com.askmate.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ask-mate/home")
public class HomeController {

    @GetMapping("/test")
    public String testHome(Model model){
        model.addAttribute("message", "Hello, World!");
        return "home/home";
    }
}
