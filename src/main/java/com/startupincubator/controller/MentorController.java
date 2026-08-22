package com.startupincubator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.startupincubator.entity.Mentor;
import com.startupincubator.service.MentorService;

@RestController
@RequestMapping("/api/mentors")
@CrossOrigin("*")
public class MentorController {

    private final MentorService mentorService;

    public MentorController(MentorService mentorService) {
        this.mentorService = mentorService;
    }

    @PostMapping
    public Mentor save(@RequestBody Mentor mentor) {
        return mentorService.save(mentor);
    }

    @GetMapping
    public List<Mentor> getAll() {
        return mentorService.getAll();
    }

    @GetMapping("/{id}")
    public Mentor getById(@PathVariable String id) {
        return mentorService.getById(id);
    }

    @PutMapping("/{id}")
    public Mentor update(@PathVariable String id,
                         @RequestBody Mentor mentor) {
        return mentorService.update(id, mentor);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        mentorService.delete(id);
        return "Mentor deleted successfully";
    }
}