package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.controller.GatepassController;
import com.college.hostelmanagement.repositories.entity.GatepassEntity;
import com.college.hostelmanagement.repositories.entity.HostelEntity;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GatepassRepository extends JpaRepository<GatepassEntity, Long> {
    Optional<GatepassEntity> findById(long id);
}
