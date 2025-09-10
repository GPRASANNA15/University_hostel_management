package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.repositories.entity.AdmissionEntity;
import com.college.hostelmanagement.repositories.entity.ComplaintEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface AdmissionRepository extends JpaRepository<AdmissionEntity,Long> {
    List<AdmissionEntity> findByCreatedById(Long userId);
}
