package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.utils.AppConstants;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;
//TODO createdBy,updatedBy

public class UserResponseDTO {
    private long id;
    private String userName;
    private String password;
    private AppConstants.Role role;
    private String approvedBy;
    private String emailId;
    private AppConstants.UserStatus status;
    private Instant createdAt;
    private Instant updatedAt;

    private String createdBy;
    private String updatedBy;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public AppConstants.Role getRole() {
        return role;
    }

    public void setRole(AppConstants.Role role) {
        this.role = role;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    public AppConstants.UserStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.UserStatus status) {
        this.status = status;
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

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }


    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}