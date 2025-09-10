package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.utils.AppConstants;

import java.time.Instant;
import java.util.List;

public class PaymentResponseDTO {
        private  long id;
        private List<Long> feeManagementId;
        private List<Long> feeManagementRuleId;
        private Long admissionId;
        private Long amountPaid;
        private String paymentMode;
        private String transactionId;
        private String paymentDate;
        private String currency;
        private Long studentId;
        private AppConstants.PaymentStatus status;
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

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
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

    public AppConstants.PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.PaymentStatus status) {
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

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
}
