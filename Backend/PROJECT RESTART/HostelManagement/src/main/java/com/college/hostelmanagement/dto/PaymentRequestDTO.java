package com.college.hostelmanagement.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public class PaymentRequestDTO {

        @NotNull
        private List<Long> feeManagementId;
        @NotNull
        private List<Long> feeManagementRuleId;
        @Positive(message = "ID is invalid")
        private Long admissionId;
        @Positive(message="Amount entered is invalid")
        private Long amountPaid;
        @NotBlank
        private String paymentDate;
        @NotBlank
        private String currency;
        @NotBlank
        @Pattern(regexp = "^TXN\\d{6}$", message = "Transaction ID must start with 'TXN' followed by 6 digits")
        private String transactionId;
        @Positive(message="give a valid ID")
        private Long studentId;
        @NotBlank(message = "Payment Method is required")
        private String paymentMode;

        public List<Long> getFeeManagementId() {
                return feeManagementId;
        }

        public void setFeeManagementId(List<Long> feeManagementId) {
                this.feeManagementId = feeManagementId;
        }

        public List<Long> getFeeManagementRuleId() {
                return feeManagementRuleId;
        }

        public void setFeeManagementRuleId(List<Long> feeManagementRuleId) {
                this.feeManagementRuleId = feeManagementRuleId;
        }

        public Long getStudentId() {
                return studentId;
        }

        public void setStudentId(Long studentId) {
                this.studentId = studentId;
        }

        public Long getAdmissionId() {
                return admissionId;
        }

        public void setAdmissionId(Long admissionId) {
                this.admissionId = admissionId;
        }

        public Long getAmountPaid() {
                return amountPaid;
        }

        public void setAmountPaid(Long amountPaid) {
                this.amountPaid = amountPaid;
        }

        public String getPaymentDate() {
                return paymentDate;
        }

        public void setPaymentDate(String paymentDate) {
                this.paymentDate = paymentDate;
        }

        public String getCurrency() {
                return currency;
        }

        public void setCurrency(String currency) {
                this.currency = currency;
        }

        public String getTransactionId() {
                return transactionId;
        }

        public void setTransactionId(String transactionId) {
                this.transactionId = transactionId;
        }

        public String getPaymentMode() {
                return paymentMode;
        }

        public void setPaymentMode(String paymentMode) {
                this.paymentMode = paymentMode;
        }

}

