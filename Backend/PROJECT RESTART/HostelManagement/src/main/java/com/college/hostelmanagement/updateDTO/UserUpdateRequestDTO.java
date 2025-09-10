package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserUpdateRequestDTO {

    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&_])[A-Za-z\\d@$!%*?&_]{8,}$",
            message = "Password must be at least 8 characters long and include one uppercase letter, one lowercase letter, one number, and one special character.")
    private String password;
    private AppConstants.Role role;
    private String approvedBy;
    private AppConstants.UserStatus status;
    private String emailId;
    private String userName;
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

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

    public AppConstants.UserStatus getStatus() { return status; }
    public void setStatus(AppConstants.UserStatus status) { this.status = status; }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    // Validation method to ensure at least one field is provided
    @AssertTrue(message = "At least one field is required for update.")
     @JsonIgnore
    public boolean isValid() {
        return  (password != null && !password.isEmpty()) ||
                (role != null) ||
                (approvedBy != null) ||
                (status != null) ||
                (emailId != null && !emailId.isEmpty()) ||
                (userName != null);
    }

}
