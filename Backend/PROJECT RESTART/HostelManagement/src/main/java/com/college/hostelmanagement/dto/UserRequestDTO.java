package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.validation.constraints.*;


public class UserRequestDTO {
    @NotBlank
    private String userName;

    @NotBlank
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&_])[A-Za-z\\d@$!%*?&_]{8,}$",
            message = "Password must be at least 8 characters long and include one uppercase letter, one lowercase letter, one number, and one special character."
    )
    private String password;
    @Email(message="invalid email ID")
    private String emailId;
    private AppConstants.Role role;


    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public AppConstants.Role getRole() {
        return role;
    }

    public void setRole(AppConstants.Role role) {
        this.role = role;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
}
