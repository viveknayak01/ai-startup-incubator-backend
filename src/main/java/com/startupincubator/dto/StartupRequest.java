package com.startupincubator.dto;

import lombok.Data;

@Data
public class StartupRequest {

    private String startupName;
    private String founderName;
    private String industry;
    private String description;
    private double fundingGoal;
    private String stage;
    private String location;
    private String website;

}