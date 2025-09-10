package com.college.hostelmanagement.dto;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.*;

import java.sql.Time;
import java.util.Date;

public class GatepassRequestDTO {

    private  Long studentId;
    private long roomNumber;
    @Enumerated(EnumType.STRING)
    private AppConstants.GatepassType gatepassType;
   @NotBlank
    private String place;
   @NotBlank
    private String purpose;
   @NotBlank
    private String date;
   @NotBlank
    private String exitTime;
@NotBlank
    private String departureDate;
@NotBlank
    private String arrivalDate;
    @Digits(integer = 10,fraction = 0,message = "parent Number should be 10 digits")
    private Long parentNumber;
    @Digits(integer=10,message="phone number should be 10 digits",fraction=0)
    private Long phoneNumber;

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


    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    public long getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(long roomNumber) {
        this.roomNumber = roomNumber;
    }

    public AppConstants.GatepassType getGatepassType() {
        return gatepassType;
    }

    public void setGatepassType(AppConstants.GatepassType gatepassType) {
        this.gatepassType = gatepassType;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }

    public String getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(String arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public Long getParentNumber() {
        return parentNumber;
    }

    public void setParentNumber(Long parentNumber) {
        this.parentNumber = parentNumber;
    }
}
