package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.repositories.entity.FeeManagementEntity;
import com.college.hostelmanagement.repositories.entity.FeeManagementRuleEntity;
import com.college.hostelmanagement.utils.AppConstants;

import java.time.Instant;
import java.util.Date;
import java.util.List;

public class FeeManagementRuleResponseDTO {
    private long id;
    private Long feeManagementId;
    private String rule;
    private String description;
    private Date validFrom;
    private Date validTo;
    private long amount;
    private AppConstants.FeeManagementRuleStatus status;
    private String createdUser;
    private String updatedUser;
    private Instant createdAt;
    private Instant updatedAt;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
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

    public AppConstants.FeeManagementRuleStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.FeeManagementRuleStatus status) {
        this.status = status;
    }

    public String getCreatedUser() {
        return createdUser;
    }

    public void setCreatedUser(String createdUser) {
        this.createdUser = createdUser;
    }

    public String getUpdatedUser() {
        return updatedUser;
    }

    public void setUpdatedUser(String updatedUser) {
        this.updatedUser = updatedUser;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
