package com.startupincubator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.startupincubator.entity.MentorSession;
import com.startupincubator.repository.MentorSessionRepository;

@Service
public class MentorSessionService {

    private final MentorSessionRepository repository;

    public MentorSessionService(MentorSessionRepository repository) {
        this.repository = repository;
    }

    public MentorSession save(MentorSession session) {
        return repository.save(session);
    }

    public List<MentorSession> getAll() {
        return repository.findAll();
    }
}