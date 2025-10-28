package com.example.demo1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

	@GetMapping("/home")
    public String home() {
        return "index"; // should open index.html from templates
    }

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "✅ Spring Boot is working!";
    }
}
