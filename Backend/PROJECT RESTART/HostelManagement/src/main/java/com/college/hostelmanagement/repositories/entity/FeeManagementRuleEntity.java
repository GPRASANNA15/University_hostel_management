package com.college.hostelmanagement.repositories.entity;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.time.Instant;
import java.util.Date;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name="feeManagementRule")
@AllArgsConstructor
@NoArgsConstructor
public class FeeManagementRuleEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
       @ManyToOne
       @JoinColumn(name="feeManagementId",referencedColumnName = "id")
        private FeeManagementEntity feeManagement;
        @Column
        private String rule;
        @Column
        private String description;
        @Column
        private AppConstants.FeeManagementRuleStatus status;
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
        @Column
        private Date validFrom;
        @Column
        private Date validTo;
        @Column
        private long amount;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public FeeManagementEntity getFeeManagement() {
        return feeManagement;
    }

    public void setFeeManagement(FeeManagementEntity feeManagement) {
        this.feeManagement = feeManagement;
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

