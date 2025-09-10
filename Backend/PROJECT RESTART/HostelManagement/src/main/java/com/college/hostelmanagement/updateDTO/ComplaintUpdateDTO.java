package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

public class ComplaintUpdateDTO {

    private Long roomNumber;

    private Long studentId;
    private String date;
    private String complaintType;

    private AppConstants.ComplaintStatus status;

    public Long getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Long roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }


    public AppConstants.ComplaintStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.ComplaintStatus status) {
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getComplaintType() {
        return complaintType;
    }

    public void setComplaintType(String complaintType) {
        this.complaintType = complaintType;
    }

    @AssertTrue(message = "At least one field is required for update.")
    @JsonIgnore
    public boolean isValid() {
        return (roomNumber!=null ) ||
                (studentId!= null ) ||
                (status != null)||
                (date!=null)||
                (complaintType!=null);
    }
}
