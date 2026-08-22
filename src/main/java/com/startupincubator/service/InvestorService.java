package com.startupincubator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.startupincubator.entity.Investor;
import com.startupincubator.repository.InvestorRepository;

@Service
public class InvestorService {

    private final InvestorRepository investorRepository;

    public InvestorService(InvestorRepository investorRepository) {
        this.investorRepository = investorRepository;
    }

    public Investor addInvestor(Investor investor) {
        return investorRepository.save(investor);
    }

    public List<Investor> getAllInvestors() {
        return investorRepository.findAll();
    }

    public Investor getInvestor(String id) {
        return investorRepository.findById(id).orElse(null);
    }

    public void deleteInvestor(String id) {
        investorRepository.deleteById(id);
    }
}