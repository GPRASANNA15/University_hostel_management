package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.repositories.entity.RoomEntity;
import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

public class StudentDetailUpdateDTO {
    @Positive(message="room number should be positive ")
    private Long roomNumber;
    private AppConstants.StudentDetailStatus status;
    @Size(min=5,max=100,message="characters should be in limit between 5 and 100")
    private Long hostelId;
    @Size(min=2,max=5,message="character should be given between 2 and 5")
    private String community;
    @Digits(integer=10,fraction=0,message="phone number should be within 10 digits")
    private Long contactNumber;
    @Digits(integer=10,fraction=0,message="The phone number should be only 10 digits")
    private Long phoneNumber;
    @Size(min=5,max=50,message="the character should be within limit 5 and 50")
    private String nativePlace;
    @Size(min=5,max=50,message="the character should be within limit 5 and 50")
    private String currentAddress;
    @Email(message="invalid email ID")
    private String emailId;
    @Size(min=5,max=50,message="characters should be within the 5 and 50 ")
    private String occupation;
    @Size(min=5,max=50,message="characters should be within 5 and 50")
    private String guardianName;

    public AppConstants.StudentDetailStatus getStatus()
    {
        return status;
    }

    public void setStatus(AppConstants.StudentDetailStatus status)
    {
        this.status = status;
    }


    public String getCommunity()
    {
        return community;
    }

    public void setCommunity(String community)
    {
        this.community = community;
    }

    public java.lang.Long getContactNumber()
    {
        return contactNumber;
    }

    public void setContactNumber(java.lang.Long contactNumber)
    {
        this.contactNumber = contactNumber;
    }

    public java.lang.Long getPhoneNumber()
    {
        return phoneNumber;
    }

    public void setPhoneNumber(java.lang.Long phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }

    public String getNativePlace()
    {
        return nativePlace;
    }

    public void setNativePlace(String nativePlace)
    {
        this.nativePlace = nativePlace;
    }

    public String getCurrentAddress()
    {
        return currentAddress;
    }

    public void setCurrentAddress(String currentAddress)
    {
        this.currentAddress = currentAddress;
    }

    public String getEmailId()
    {
        return emailId;
    }

    public void setEmailId(String emailId)
    {
        this.emailId = emailId;
    }

    public String getOccupation()
    {
        return occupation;
    }

    public void setOccupation(String occupation)
    {
        this.occupation = occupation;
    }

    public String getGuardianName()
    {
        return guardianName;
    }

    public void setGuardianName(String guardianName)
    {
        this.guardianName = guardianName;
    }

    public Long getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Long roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Long getHostelId() {
        return hostelId;
    }

    public void setHostelId(Long hostelId) {
        this.hostelId = hostelId;
    }

    @AssertTrue(message = "At least one field is required for update.")
    @JsonIgnore
    public boolean isValid() {
        return (guardianName != null && !guardianName.isEmpty()) ||
                (phoneNumber != null) ||
                (occupation!= null && !occupation.isEmpty()) ||
                (status != null)||
                (roomNumber!=null)||
                (emailId!=null)||
                (community!=null&&!community.isEmpty())||
                (contactNumber != null) ||
                (hostelId != null ) ||
                (nativePlace != null && !nativePlace.isEmpty()) ||
                (currentAddress != null && !currentAddress.isEmpty());
    }
}
