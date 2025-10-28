package com.example.demo1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demo1.model.Event;
import com.example.demo1.repository.EventRepository;

@Controller
public class EventController {

    @Autowired
    private EventRepository eventRepository;

    // Show event form when the app loads
    @GetMapping("/")
    public String showEventForm(Model model) {
        model.addAttribute("event", new Event());
        return "event"; // loads event.html
    }

    // Handle form submission and show success page
    @PostMapping("/registerEvent")
    public String registerEvent(@ModelAttribute Event event, Model model) {
        eventRepository.save(event);
        model.addAttribute("name", event.getName());
        model.addAttribute("eventName", event.getEventName());
        model.addAttribute("eventDate", event.getEventDate());
        model.addAttribute("email", event.getEmail());
        return "success"; // loads success.html
    }
}
