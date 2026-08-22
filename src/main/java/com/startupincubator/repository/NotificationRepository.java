package com.startupincubator.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.startupincubator.entity.Notification;

public interface NotificationRepository extends MongoRepository<Notification, String> {

}