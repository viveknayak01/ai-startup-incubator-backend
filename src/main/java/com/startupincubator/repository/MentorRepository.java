package com.startupincubator.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.startupincubator.entity.Mentor;

@Repository
public interface MentorRepository extends MongoRepository<Mentor, String> {

}