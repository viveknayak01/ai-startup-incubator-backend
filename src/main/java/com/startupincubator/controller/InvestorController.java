package com.startupincubator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.startupincubator.entity.Investor;
import com.startupincubator.service.InvestorService;

@RestController
@RequestMapping("/api/investors")
@CrossOrigin(origins = "*")
public class InvestorController {

    private final InvestorService investorService;

    public InvestorController(InvestorService investorService) {
        this.investorService = investorService;
    }

    @PostMapping
    public Investor addInvestor(@RequestBody Investor investor) {
        return investorService.addInvestor(investor);
    }

    @GetMapping
    public List<Investor> getAllInvestors() {
        return investorService.getAllInvestors();
    }

    @GetMapping("/{id}")
    public Investor getInvestor(@PathVariable String id) {
        return investorService.getInvestor(id);
    }

    @DeleteMapping("/{id}")
    public void deleteInvestor(@PathVariable String id) {
        investorService.deleteInvestor(id);
    }
}