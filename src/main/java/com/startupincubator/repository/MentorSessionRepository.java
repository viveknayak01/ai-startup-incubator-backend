package com.startupincubator.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.startupincubator.entity.MentorSession;

@Repository
public interface MentorSessionRepository extends MongoRepository<MentorSession, String> {

}