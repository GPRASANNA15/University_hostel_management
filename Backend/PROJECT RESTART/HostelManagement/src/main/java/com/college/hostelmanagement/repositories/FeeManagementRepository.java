package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.repositories.entity.FeeManagementEntity;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FeeManagementRepository extends JpaRepository<FeeManagementEntity,Long> {
    Optional<FeeManagementEntity>findById(long id);
    Optional<FeeManagementEntity>findByStatus(AppConstants.FeeManagementStatus feeManagementStatus);
}
