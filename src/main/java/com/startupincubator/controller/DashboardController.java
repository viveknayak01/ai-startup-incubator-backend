package com.startupincubator.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @GetMapping
    public Map<String, String> dashboard() {

        Map<String, String> map = new HashMap<>();

        map.put("message", "AI Startup Incubator Backend Running");

        return map;
    }
}