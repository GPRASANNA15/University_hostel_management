package com.college.hostelmanagement.repositories.entity;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.List;

@Entity
@AllArgsConstructor
@Table(name="payments")
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class PaymentEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column
        private Long id;
    @ManyToMany
    @JoinTable(
            name = "payment_fee_management", // Join table name
            joinColumns = @JoinColumn(name = "payment_id"), // FK pointing to this entity (PaymentEntity)
            inverseJoinColumns = @JoinColumn(name = "id") // FK pointing to FeeManagementEntity
    )
        private List<FeeManagementEntity> feeManagementIds;
    @ManyToMany
    @JoinTable(
            name = "payment_fee_management_rule", // Join table name
            joinColumns = @JoinColumn(name = "payment_id"),
            inverseJoinColumns = @JoinColumn(name = "fee_management_rule_id")
    )
        private List<FeeManagementRuleEntity> rule;
        @ManyToOne
        @JoinColumn(name="admissionId",referencedColumnName = "id")
        private AdmissionEntity admission;
        @ManyToOne
        @JoinColumn(name="studentId",referencedColumnName = "id")
        private StudentDetailEntity student;
        @Column
        private String transactionId;
        @Column
        private String paymentDate;
        @Column
        private String currency;
        @Column
        private Long amountPaid;
        @Column
        private String paymentMode;
        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private AppConstants.PaymentStatus status;
        @Column
        private String createdUser;
        @Column
        private String updatedUser;
        @CreatedDate
        @Column(updatable = false)
        private Instant createdAt;
        @LastModifiedDate
        @Column
        private Instant updatedAt;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<FeeManagementEntity> getFeeManagementIds() {
        return feeManagementIds;
    }

    public void setFeeManagementIds(List<FeeManagementEntity> feeManagementIds) {
        this.feeManagementIds = feeManagementIds;
    }

    public StudentDetailEntity getStudent() {
        return student;
    }

    public void setStudent(StudentDetailEntity student) {
        this.student = student;
    }

    public List<FeeManagementRuleEntity> getRule() {
        return rule;
    }

    public void setRule(List<FeeManagementRuleEntity> rule) {
        this.rule = rule;
    }

    public AdmissionEntity getAdmission() {
        return admission;
    }

    public void setAdmission(AdmissionEntity admission) {
        this.admission = admission;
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


