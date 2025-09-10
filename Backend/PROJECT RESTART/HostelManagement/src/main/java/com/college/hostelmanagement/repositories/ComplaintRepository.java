package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.repositories.entity.ComplaintEntity;
import com.college.hostelmanagement.repositories.entity.GatepassEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComplaintRepository extends JpaRepository<ComplaintEntity,Long> {
    Optional<ComplaintEntity> findById(Long id);
}
