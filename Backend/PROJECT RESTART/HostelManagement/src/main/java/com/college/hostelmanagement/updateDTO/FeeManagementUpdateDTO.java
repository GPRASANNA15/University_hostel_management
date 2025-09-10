package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class FeeManagementUpdateDTO {
        private String feeName;
        private String feeCategory;
        @Size(min = 3, max = 10, message = "Currency code must be between 3 and 10 characters")
        private String currency;

        private String yearOfStudy;
        @Min(value = 1000, message = "Amount must be greater than 0")
        private Long amount;

        private AppConstants.FeeManagementStatus status;

        public String getFeeName() {
                return feeName;
        }

        public void setFeeName(String feeName) {
                this.feeName = feeName;
        }

        public String getFeeCategory() {
                return feeCategory;
        }

        public void setFeeCategory(String feeCategory) {
                this.feeCategory = feeCategory;
        }

        public String getYearOfStudy() {
                return yearOfStudy;
        }

        public void setYearOfStudy(String yearOfStudy) {
                this.yearOfStudy = yearOfStudy;
        }

        public String getCurrency() {
                return currency;
        }

        public void setCurrency(String currency) {
                this.currency = currency;
        }

        public Long getAmount() {
                return amount;
        }

        public void setAmount(Long amount) {
                this.amount = amount;
        }

        public AppConstants.FeeManagementStatus getStatus() {
                return status;
        }

        public void setStatus(AppConstants.FeeManagementStatus status) {
                this.status = status;
        }

        @AssertTrue(message = "At least one field is required for update.")
        @JsonIgnore
        public boolean isValid() {
            return (status != null) ||
                    (amount != null)||
                    (currency != null && !currency.isEmpty());
        }
    }


