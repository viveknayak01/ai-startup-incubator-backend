package com.startupincubator.dto;

public class DashboardResponse {

    private long totalStartups;
    private long totalInvestors;
    private long totalMentors;
    private long totalFundingRequests;
    private long totalDocuments;

    public DashboardResponse() {
    }

    public DashboardResponse(long totalStartups,
                             long totalInvestors,
                             long totalMentors,
                             long totalFundingRequests,
                             long totalDocuments) {
        this.totalStartups = totalStartups;
        this.totalInvestors = totalInvestors;
        this.totalMentors = totalMentors;
        this.totalFundingRequests = totalFundingRequests;
        this.totalDocuments = totalDocuments;
    }

    public long getTotalStartups() {
        return totalStartups;
    }

    public void setTotalStartups(long totalStartups) {
        this.totalStartups = totalStartups;
    }

    public long getTotalInvestors() {
        return totalInvestors;
    }

    public void setTotalInvestors(long totalInvestors) {
        this.totalInvestors = totalInvestors;
    }

    public long getTotalMentors() {
        return totalMentors;
    }

    public void setTotalMentors(long totalMentors) {
        this.totalMentors = totalMentors;
    }

    public long getTotalFundingRequests() {
        return totalFundingRequests;
    }

    public void setTotalFundingRequests(long totalFundingRequests) {
        this.totalFundingRequests = totalFundingRequests;
    }

    public long getTotalDocuments() {
        return totalDocuments;
    }

    public void setTotalDocuments(long totalDocuments) {
        this.totalDocuments = totalDocuments;
    }
}