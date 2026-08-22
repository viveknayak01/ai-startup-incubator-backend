package com.startupincubator.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.startupincubator.entity.Startup;

public interface StartupRepository extends MongoRepository<Startup, String> {

}