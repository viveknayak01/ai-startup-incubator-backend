package com.startupincubator.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "startups")
public class Startup {

    @Id
    private String id;

    private String startupName;
    private String founderName;
    private String industry;
    private String description;
    private double fundingRequired;

    // Default Constructor
    public Startup() {
    }

    // Parameterized Constructor
    public Startup(String startupName, String founderName,
                   String industry, String description,
                   double fundingRequired) {
        this.startupName = startupName;
        this.founderName = founderName;
        this.industry = industry;
        this.description = description;
        this.fundingRequired = fundingRequired;
    }

    // Getters and Setters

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

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getFundingRequired() {
        return fundingRequired;
    }

    public void setFundingRequired(double fundingRequired) {
        this.fundingRequired = fundingRequired;
    }
}