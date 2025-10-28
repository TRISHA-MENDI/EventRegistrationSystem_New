package com.example.demo1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ExamController {

    @GetMapping("/exam")
    public String showForm() {
        return "exam"; // exam.html from templates folder
    }

    @PostMapping("/register")
    public String registerExam(@RequestParam String name,
                               @RequestParam String rollNumber,
                               @RequestParam String subject,
                               Model model) {
        model.addAttribute("name", name);
        model.addAttribute("rollNumber", rollNumber);
        model.addAttribute("subject", subject);
        return "success"; // success.html after submission
    }
}
