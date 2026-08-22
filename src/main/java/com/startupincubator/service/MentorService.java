package com.startupincubator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.startupincubator.entity.Mentor;
import com.startupincubator.repository.MentorRepository;

@Service
public class MentorService {

    private final MentorRepository repository;

    public MentorService(MentorRepository repository) {
        this.repository = repository;
    }

    public Mentor save(Mentor mentor) {
        return repository.save(mentor);
    }

    public List<Mentor> getAll() {
        return repository.findAll();
    }

    public Mentor getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public Mentor update(String id, Mentor mentor) {
        mentor.setId(id);
        return repository.save(mentor);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}