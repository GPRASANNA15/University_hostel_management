package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public class GatepassResponseDTO {
    private long id;
    private  Long studentId;
    private String place;
    private long roomNumber;
    private AppConstants.GatepassType gatepassType;
    private String arrivalDate;
    private String departureDate;
    private Long parentNumber;
    private AppConstants.ParentApproval guardianApproval;
    private String purpose;
    private String date;
    private String exitTime;
    private String entryTime;
    private Long phoneNumber;
    private AppConstants.GatepassStatus status;
    private Instant createdAt;
    private Instant updatedAt;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getExitTime() {
        return exitTime;
    }

    public void setExitTime(String exitTime) {
        this.exitTime = exitTime;
    }

    public String getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(String entryTime) {
        this.entryTime = entryTime;
    }

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public AppConstants.GatepassStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.GatepassStatus status) {
        this.status = status;
    }

    public long getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(long roomNumber) {
        this.roomNumber = roomNumber;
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

    public AppConstants.GatepassType getGatepassType() {
        return gatepassType;
    }

    public void setGatepassType(AppConstants.GatepassType gatepassType) {
        this.gatepassType = gatepassType;
    }

    public String getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(String arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }

    public Long getParentNumber() {
        return parentNumber;
    }

    public void setParentNumber(Long parentNumber) {
        this.parentNumber = parentNumber;
    }

    public AppConstants.ParentApproval getGuardianApproval() {
        return guardianApproval;
    }

    public void setGuardianApproval(AppConstants.ParentApproval guardianApproval) {
        this.guardianApproval = guardianApproval;
    }
}
