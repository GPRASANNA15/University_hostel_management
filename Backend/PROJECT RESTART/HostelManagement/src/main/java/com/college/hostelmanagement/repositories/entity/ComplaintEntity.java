package com.college.hostelmanagement.repositories.entity;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.time.Instant;

@Entity
@Table(name="complaints")
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class ComplaintEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String complaintType;
    @ManyToOne
    @JoinColumn
    private HostelEntity hostel;
    @ManyToOne
    @JoinColumn(name="roomNumber",referencedColumnName = "id")
    private RoomEntity room;

    @ManyToOne
    @JoinColumn(name="studentId",referencedColumnName = "id")
    private StudentDetailEntity student;
    @Column
    private String date;
    @Column
    private String studentName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppConstants.ComplaintStatus status;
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

    public String getComplaintType() {
        return complaintType;
    }

    public void setComplaintType(String complaintType) {
        this.complaintType = complaintType;
    }

    public RoomEntity getRoom() {
        return room;
    }

    public void setRoom(RoomEntity room) {
        this.room = room;
    }

    public StudentDetailEntity getStudent() {
        return student;
    }

    public void setStudent(StudentDetailEntity student) {
        this.student = student;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public AppConstants.ComplaintStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.ComplaintStatus status) {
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

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public HostelEntity getHostel() {
        return hostel;
    }

    public void setHostel(HostelEntity hostel) {
        this.hostel = hostel;
    }
}
