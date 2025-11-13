package com.example.eventmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/about")
    public String about(){
        return "about";
    }

    @GetMapping("/Contact")
    public String Contact(){
        return "Contact";
    }


    @GetMapping("/book")
    public String Book(){
        return "book";
    }
    @GetMapping("/index")
    public String index(){

        return "index";
    }
    @GetMapping("/event-dashboard")
    public String event_dashboard(){
        return "event-dashboard";
    }

}
