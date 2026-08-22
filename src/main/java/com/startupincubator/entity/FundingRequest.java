package com.startupincubator.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "funding_requests")
public class FundingRequest {

    @Id
    private String id;

    private String startupName;
    private String founderName;
    private double amount;
    private String purpose;
    private String status;

    public FundingRequest() {
    }

    public FundingRequest(String startupName, String founderName,
                          double amount, String purpose,
                          String status) {
        this.startupName = startupName;
        this.founderName = founderName;
        this.amount = amount;
        this.purpose = purpose;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStartupName() {
        return startupName;
    }

    public void setStartupName(String startupName) {
        this.startupName = startupName;
    }

    public String getFounderName() {
        return founderName;
    }

    public void setFounderName(String founderName) {
        this.founderName = founderName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}