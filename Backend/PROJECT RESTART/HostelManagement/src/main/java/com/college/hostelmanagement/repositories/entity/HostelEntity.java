package com.college.hostelmanagement.repositories.entity;

import com.college.hostelmanagement.utils.AppConstants;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.List;
//TODO createdBy,updatedBy
@Entity
@Table(name="hostels")
@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
@NoArgsConstructor
public class HostelEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique =true, nullable = false)
    private  String name;
    @Column
    private int capacity;
    @Column
    private List<String> pictures;
@Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppConstants.HostelStatus status;
    @Column
    private String hostelTimings;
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

    public AppConstants.HostelStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.HostelStatus status) {
        this.status = status;
    }




}
