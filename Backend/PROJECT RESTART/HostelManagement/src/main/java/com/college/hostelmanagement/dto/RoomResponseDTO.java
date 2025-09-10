package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.repositories.entity.HostelEntity;
import com.college.hostelmanagement.utils.AppConstants;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
//TODO createdBy,updatedBy
public class RoomResponseDTO {
    private Long number;
    private long hostelId;
    private String type;
    private List<String> picture;
    private int totalOccupancy;
    private int currentOccupancy;
    private AppConstants.RoomStatus status;
    private Instant createdAt;
    private Instant updatedAt;


    public Long getNumber() {
        return number;
    }

    public void setNumber(Long number) {
        this.number = number;
    }

    public long getHostelId() {
        return hostelId;
    }

    public void setHostelId(long hostelId) {
        this.hostelId = hostelId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<String> getPicture() {
        return picture;
    }

    public void setPicture(List<String> picture) {
        this.picture = picture;
    }

    public AppConstants.RoomStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.RoomStatus status) {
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

    public int getTotalOccupancy() {
        return totalOccupancy;
    }

    public void setTotalOccupancy(int totalOccupancy) {
        this.totalOccupancy = totalOccupancy;
    }

    public int getCurrentOccupancy() {
        return currentOccupancy;
    }

    public void setCurrentOccupancy(int currentOccupancy) {
        this.currentOccupancy = currentOccupancy;
    }


}
