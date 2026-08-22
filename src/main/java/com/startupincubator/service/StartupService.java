package com.startupincubator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.startupincubator.entity.Startup;
import com.startupincubator.repository.StartupRepository;

@Service
public class StartupService {

    private final StartupRepository repository;

    public StartupService(StartupRepository repository) {
        this.repository = repository;
    }

    public Startup save(Startup startup) {
        return repository.save(startup);
    }

    public List<Startup> getAll() {
        return repository.findAll();
    }

    public Startup getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}