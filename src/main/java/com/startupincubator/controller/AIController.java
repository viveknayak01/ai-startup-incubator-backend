package com.startupincubator.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin("*")
public class AIController {

    @GetMapping("/status")
    public String status() {
        return "AI Module Active";
    }
}