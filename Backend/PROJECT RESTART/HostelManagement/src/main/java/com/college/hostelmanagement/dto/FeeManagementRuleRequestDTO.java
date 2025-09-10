package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.repositories.entity.FeeManagementEntity;
import jakarta.validation.constraints.*;

import java.util.Date;
import java.util.List;

public class FeeManagementRuleRequestDTO {

        @Min(value = 1,message = "value should be more than 0")
        private Long feeManagementId;
        @NotBlank(message = "Rule details are required")
        private String rule;
        @NotBlank
        private String description;
        @Positive(message = "enter the amount properly")
        @NotNull
        private long amount;

        private Date validFrom;

        private Date validTo;

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public Date getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(Date validFrom) {
        this.validFrom = validFrom;
    }

    public Date getValidTo() {
        return validTo;
    }

    public void setValidTo(Date validTo) {
        this.validTo = validTo;
    }

    public Long getFeeManagementId() {
        return feeManagementId;
    }

    public void setFeeManagementId(Long feeManagementId) {
        this.feeManagementId = feeManagementId;
    }

    public String getRule() {
        return rule;
    }

    public void setRule(String rule) {
        this.rule = rule;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

