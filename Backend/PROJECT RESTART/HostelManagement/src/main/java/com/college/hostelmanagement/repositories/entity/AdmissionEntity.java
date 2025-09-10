package com.college.hostelmanagement.repositories.entity;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
@Entity
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Table(name="admissions")
@NoArgsConstructor
public class AdmissionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="room_id",referencedColumnName ="id")
    private RoomEntity room;
    @Column
    private Long studId;
    @Column
    private String name;
    @Column
    private String fatherName;
    @Column
    private String motherName;
    @Column
    private String nativePlace;
    @Column
    private Long parentNumber;
    @Column
    private Long contactNumber;
    @Column
    private String emailId;
    @Column
    private String occupation;
    @ManyToOne
    @JoinColumn(name="hostelId",referencedColumnName = "id")
    private HostelEntity hostel;
    @Column
    private String currentAddress;
    @Column
    private String community;
    @CreatedDate
    @Column(updatable = false)
    private Instant createdAt;
    @LastModifiedDate
    @Column
    private Instant updatedAt;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppConstants.AdmissionStatus status;
    @Column
    private String guardianName;
    @Column
    private String DOB;
    @ManyToOne
    @JoinColumn(name="createdBy",referencedColumnName = "id")
    private UserEntity createdBy;

    public UserEntity getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(UserEntity createdBy) {
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getNativePlace() {
        return nativePlace;
    }

    public void setNativePlace(String nativePlace) {
        this.nativePlace = nativePlace;
    }

    public Long getParentNumber() {
        return parentNumber;
    }

    public void setParentNumber(java.lang.Long parentNumber) {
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

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public RoomEntity getRoom() {
        return room;
    }

    public void setRoom(RoomEntity room) {
        this.room = room;
    }

    public HostelEntity getHostel() {
        return hostel;
    }

    public void setHostel(HostelEntity hostel) {
        this.hostel = hostel;
    }

    public String getCurrentAddress() {
        return currentAddress;
    }

    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public String getCommunity() {
        return community;
    }

    public void setCommunity(String community) {
        this.community = community;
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

    public AppConstants.AdmissionStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.AdmissionStatus status) {
        this.status = status;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public Long getStudId() {
        return studId;
    }

    public void setStudId(Long studId) {
        this.studId = studId;
    }

    public String getDOB() {
        return DOB;
    }

    public void setDOB(String DOB) {
        this.DOB = DOB;
    }


}
