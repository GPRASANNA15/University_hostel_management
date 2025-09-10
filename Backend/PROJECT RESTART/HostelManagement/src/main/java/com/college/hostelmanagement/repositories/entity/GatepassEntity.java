package com.college.hostelmanagement.repositories.entity;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name="gatepasses")
@NoArgsConstructor
public class GatepassEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="studentId",referencedColumnName = "id")
    private  StudentDetailEntity student;
    @ManyToOne
    @JoinColumn(name="roomNumber",referencedColumnName = "id")
    private RoomEntity room;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppConstants.GatepassType gatepassType;
    @Column
    private String arrivalDate;
    @Column
    private String departureDate;
    @Column
    private Long parentNumber;
    @Column
    private String place;
    @Column
    private String purpose;
    @Column
    private String date;
    @Column
    private String exitTime;
    @Column
    private String entryTime;
    @Column
    private Long phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppConstants.ParentApproval guardianApproval;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppConstants.GatepassStatus status;

    @CreatedDate
    @Column(updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column
    private Instant updatedAt;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StudentDetailEntity getStudent() {
        return student;
    }

    public void setStudent(StudentDetailEntity student) {
        this.student = student;
    }

    public RoomEntity getRoom() {
        return room;
    }

    public void setRoom(RoomEntity room) {
        this.room = room;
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

    public AppConstants.ParentApproval getGuardianApproval() {
        return guardianApproval;
    }

    public void setGuardianApproval(AppConstants.ParentApproval guardianApproval) {
        this.guardianApproval = guardianApproval;
    }

    public AppConstants.GatepassStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.GatepassStatus status) {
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
