package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

import java.util.Date;

public class FeeManagementRuleUpdateDTO {
        @Size(min = 5, max = 255, message = "Rule details must be between 5 and 255 characters")
        private String rule;

        @Size(max = 500, message = "Description cannot exceed 500 characters")
        private String description;

        private AppConstants.FeeManagementRuleStatus status;
         private Long feeManagementId;

        private long amount;
        private Date validFrom;

        private Date validTo;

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

    @AssertTrue(message = "At least one field is required for update.")
        @JsonIgnore
        public boolean isValid() {
            return  (status != null) ||
                    (description != null && !description.isEmpty()) ||
                    (rule != null&& !rule.isEmpty())||
                    (validFrom!=null)||
                    (validTo!=null)||
                    (amount>0)||
                    (feeManagementId>0);
}

}

