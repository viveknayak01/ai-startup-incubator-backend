package com.startupincubator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.startupincubator.entity.FundingRequest;
import com.startupincubator.repository.FundingRequestRepository;

@Service
public class FundingRequestService {

    private final FundingRequestRepository repository;

    public FundingRequestService(FundingRequestRepository repository) {
        this.repository = repository;
    }

    public FundingRequest save(FundingRequest request) {
        request.setStatus("PENDING");
        return repository.save(request);
    }

    public List<FundingRequest> getAll() {
        return repository.findAll();
    }

    public FundingRequest getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public FundingRequest update(String id, FundingRequest request) {
        request.setId(id);
        return repository.save(request);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}