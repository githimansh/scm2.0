package com.scm.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {
 @RequestMapping("/home")
     public String home(Model model){
        System.out.println("Home page handler");
        model.addAttribute("name", "Substring");
        model.addAttribute("youtubeChannel", "Learn Code With Durgesh");
    return "home";
     }

//about
@RequestMapping("/about")
public String aboutPage(){
    System.out.println("About page laoding");
    return "about";
}

//services
@RequestMapping("/services")
public String servicesPage(){
    System.out.println("services page loading");
    return "services";
}
}