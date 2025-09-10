package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.util.List;

public class PaymentUpdateDTO{

        private List<Long> feeManagementRuleId;
        private List<Long> feeManagementId;
        private Long amountPaid;
        private Long admissionId;
        private String currency;
        private Long studentId;
        private String paymentDate;
        private String paymentMode;
        private String transactionId;
        private AppConstants.PaymentStatus status;

    public List<Long> getFeeManagementRuleId() {
        return feeManagementRuleId;
    }

    public void setFeeManagementRuleId(List<Long> feeManagementRuleId) {
        this.feeManagementRuleId = feeManagementRuleId;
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

    public AppConstants.PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.PaymentStatus status) {
        this.status = status;
    }

    public List<Long> getFeeManagementId() {
        return feeManagementId;
    }

    public void setFeeManagementId(List<Long> feeManagementId) {
        this.feeManagementId = feeManagementId;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Long getAdmissionId() {
        return admissionId;
    }

    public void setAdmissionId(Long admissionId) {
        this.admissionId = admissionId;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    @AssertTrue(message = "At least one field is required for update.")
        @JsonIgnore
        public boolean isValid() {
            return  (amountPaid > 0) ||
                    (status != null) ||
                    (feeManagementRuleId != null&&!feeManagementId.isEmpty()) ||
                    (paymentMode != null && !paymentMode.isEmpty())||
                    (feeManagementId!=null&&!feeManagementId.isEmpty())||
                    (paymentDate!=null&&!paymentDate.isEmpty())||
                    (transactionId!=null&&!transactionId.isEmpty())||
                    (studentId>0)||
                    (admissionId>0)||
                    (currency!=null);
    }
    }
