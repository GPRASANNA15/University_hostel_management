package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.utils.AppConstants;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
//TODO createdAt,updated to UTC,createdBy,updatedBy

public class HostelResponseDTO {
    private long id;

    private String name;
    private int capacity;
    private List<String> pictures;

    private String hostelTimings;


    private AppConstants.HostelStatus status;

    private Instant createdAt;
    private Instant updatedAt;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<String> getPictures() {
        return pictures;
    }

    public void setPictures(List<String> pictures) {
        this.pictures = pictures;
    }

    public String getHostelTimings() {
        return hostelTimings;
    }

    public void setHostelTimings(String hostelTimings) {
        this.hostelTimings = hostelTimings;
    }

    public AppConstants.HostelStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.HostelStatus status) {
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

   }
