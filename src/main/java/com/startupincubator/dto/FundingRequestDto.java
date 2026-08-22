package com.startupincubator.dto;

import lombok.Data;

@Data
public class FundingRequestDto {

    private String startupId;
    private String investorId;
    private double requestedAmount;
    private String remarks;

}