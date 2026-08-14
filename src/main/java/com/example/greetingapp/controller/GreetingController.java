package com.example.greetingapp.controller;

import com.example.greetingapp.service.GreetingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping
    public String getGreeting(){
        return greetingService.getGreeting();
    }

    @PostMapping
    public String postGreeting(){
        return greetingService.getGreeting();
    }

    @PutMapping
    public String putGreeting(){
        return greetingService.getGreeting();
    }

    @DeleteMapping
    public String deleteGreeting(){
        return greetingService.getGreeting();
    }
}
