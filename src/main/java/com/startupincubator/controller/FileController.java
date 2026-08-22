package com.startupincubator.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/files")
@CrossOrigin("*")
public class FileController {

    @GetMapping
    public String files() {
        return "File Upload Module";
    }
}