package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.utils.AppConstants;

public class AuthenticateResponseDTO {
    private String userName;
    private AppConstants.UserStatus status;
    private AppConstants.Role role;
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public AppConstants.UserStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.UserStatus status) {
        this.status = status;
    }

    public AppConstants.Role getRole() {
        return role;
    }

    public void setRole(AppConstants.Role role) {
        this.role = role;
    }
}
