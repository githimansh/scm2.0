package com.scm.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageContoller {
 @RequestMapping("/home")
     public String home(Model model){
        System.out.println("Home page handler");
        model.addAttribute("name", "Substring");
        model.addAttribute("youtubeChannel", "Learn Code With Durgesh");
    return "home";
     }
}
