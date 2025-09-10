package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

public class AdmissionUpdateDTO {

private String name;
private String fatherName;
private String motherName;

private String guardianName;
@Size(max=50,message="enter the place less than character limit 50")
private String nativePlace;

@Digits(integer=10,message = "phone number should be 10 digits",fraction=0)
private Long parentNumber;

@Digits(integer = 10,message="length cannot be greater than 10",fraction = 0)
private Long contactNumber;

@Email(message="The valid email should be given")
private String emailId;

@Size(max=5,message="give the characters in limit less than 5")
private String community;

@Size(max=100,message="characters should be less than 100")
private String occupation;

private Long hostelId;

@Size(max=250,message="enter the address within the limit")
private String currentAddress;
private String dateOfBirth;
private AppConstants.AdmissionStatus status;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public String getNativePlace() {
        return nativePlace;
    }

    public void setNativePlace(String nativePlace) {
        this.nativePlace = nativePlace;
    }

    public Long getParentNumber() {
        return parentNumber;
    }

    public void setParentNumber(Long parentNumber) {
        this.parentNumber = parentNumber;
    }

    public Long getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(Long contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getCommunity() {
        return community;
    }

    public void setCommunity(String community) {
        this.community = community;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public Long getHostelId() {
        return hostelId;
    }

    public void setHostelId(Long hostelId) {
        this.hostelId = hostelId;
    }

    public String getCurrentAddress() {
        return currentAddress;
    }

    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public AppConstants.AdmissionStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.AdmissionStatus status) {
        this.status = status;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @AssertTrue(message = "At least one field is required for update.")
    @JsonIgnore
    public boolean isValid() {
        return (hostelId != null ) ||
                (parentNumber !=null) ||
                (nativePlace != null && !nativePlace.isEmpty()) ||
                (status != null)||
                (currentAddress!=null && !currentAddress.isEmpty())||
                (occupation!=null && !occupation.isEmpty())||
                (emailId!=null && !emailId.isEmpty())||
                (community!=null &&!community.isEmpty())||
                (contactNumber!=null)||
                (dateOfBirth!=null)||
                (name!=null)||
                (fatherName!=null)||
                (motherName!=null)||
                (guardianName!=null);
    }

}
