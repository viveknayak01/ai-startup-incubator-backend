package com.startupincubator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.startupincubator.entity.FundingRequest;
import com.startupincubator.service.FundingRequestService;

@RestController
@RequestMapping("/api/funding")
@CrossOrigin("*")
public class FundingRequestController {

    private final FundingRequestService fundingRequestService;

    public FundingRequestController(FundingRequestService fundingRequestService) {
        this.fundingRequestService = fundingRequestService;
    }

    @PostMapping
    public FundingRequest create(@RequestBody FundingRequest request) {
        return fundingRequestService.save(request);
    }

    @GetMapping
    public List<FundingRequest> getAll() {
        return fundingRequestService.getAll();
    }

    @GetMapping("/{id}")
    public FundingRequest getById(@PathVariable String id) {
        return fundingRequestService.getById(id);
    }

    @PutMapping("/{id}")
    public FundingRequest update(@PathVariable String id,
                                 @RequestBody FundingRequest request) {
        return fundingRequestService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        fundingRequestService.delete(id);
        return "Funding Request Deleted Successfully";
    }
}