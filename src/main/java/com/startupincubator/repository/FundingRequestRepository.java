package com.startupincubator.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.startupincubator.entity.FundingRequest;

@Repository
public interface FundingRequestRepository extends MongoRepository<FundingRequest, String> {

}