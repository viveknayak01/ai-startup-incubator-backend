package com.startupincubator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.startupincubator.entity.Startup;
import com.startupincubator.service.StartupService;

@RestController
@RequestMapping("/api/startups")
@CrossOrigin("*")
public class StartupController {

    private final StartupService startupService;

    public StartupController(StartupService startupService) {
        this.startupService = startupService;
    }

    @PostMapping
    public Startup save(@RequestBody Startup startup) {
        return startupService.save(startup);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        startupService.delete(id);
    }

    @GetMapping
    public List<Startup> getAll() {
        return startupService.getAll();
    }
}