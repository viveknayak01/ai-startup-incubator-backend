package com.startupincubator.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.startupincubator.entity.Document;

@Repository
public interface DocumentRepository extends MongoRepository<Document, String> {

}