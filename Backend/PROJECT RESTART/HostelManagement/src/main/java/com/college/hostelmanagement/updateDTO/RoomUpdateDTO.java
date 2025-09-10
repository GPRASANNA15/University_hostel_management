package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.validation.constraints.AssertTrue;

import java.util.List;

public class RoomUpdateDTO {

    private String type;
    private AppConstants.RoomStatus status;
    private List<String> picture;
    private Long hostelId;
    private Integer totalOccupancy;

    public Long getHostelId() {
        return hostelId;
    }

    public void setHostelId(Long hostelId) {
        this.hostelId = hostelId;
    }

    public Integer getTotalOccupancy() {
        return totalOccupancy;
    }

    public void setTotalOccupancy(Integer totalOccupancy) {
        this.totalOccupancy = totalOccupancy;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public AppConstants.RoomStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.RoomStatus status) {
        this.status = status;
    }

    public List<String> getPicture() {
        return picture;
    }

    public void setPicture(List<String> picture) {
        this.picture = picture;
    }
    @AssertTrue(message = "At least one field is required for update.")
    @JsonIgnore
    public boolean isValid() {
        return (type!=null) ||
                (picture!= null && !picture.isEmpty()) ||
                (status != null)||
                (totalOccupancy>0)||
                (hostelId>0);
    }
}
