package com.startupincubator.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.startupincubator.entity.Investor;

public interface InvestorRepository extends MongoRepository<Investor, String> {

}