package com.project.cloudproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class HelloController {
    @GetMapping("/")
    public String home() {
        return "Cloud App is Running";
    }
    
    
}
