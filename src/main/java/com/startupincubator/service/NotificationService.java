package com.startupincubator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.startupincubator.entity.Notification;
import com.startupincubator.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification save(Notification notification) {
        return repository.save(notification);
    }

    public List<Notification> getAll() {
        return repository.findAll();
    }
}