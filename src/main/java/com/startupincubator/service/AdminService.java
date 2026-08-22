package com.startupincubator.service;

import org.springframework.stereotype.Service;

import com.startupincubator.dto.DashboardResponse;
import com.startupincubator.repository.DocumentRepository;
import com.startupincubator.repository.FundingRequestRepository;
import com.startupincubator.repository.InvestorRepository;
import com.startupincubator.repository.MentorRepository;
import com.startupincubator.repository.StartupRepository;

@Service
public class AdminService {

    private final StartupRepository startupRepository;
    private final InvestorRepository investorRepository;
    private final MentorRepository mentorRepository;
    private final FundingRequestRepository fundingRequestRepository;
    private final DocumentRepository documentRepository;

    public AdminService(
            StartupRepository startupRepository,
            InvestorRepository investorRepository,
            MentorRepository mentorRepository,
            FundingRequestRepository fundingRequestRepository,
            DocumentRepository documentRepository) {

        this.startupRepository = startupRepository;
        this.investorRepository = investorRepository;
        this.mentorRepository = mentorRepository;
        this.fundingRequestRepository = fundingRequestRepository;
        this.documentRepository = documentRepository;
    }

    public DashboardResponse getDashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalStartups(startupRepository.count());
        response.setTotalInvestors(investorRepository.count());
        response.setTotalMentors(mentorRepository.count());
        response.setTotalFundingRequests(fundingRequestRepository.count());
        response.setTotalDocuments(documentRepository.count());

        return response;
    }
}