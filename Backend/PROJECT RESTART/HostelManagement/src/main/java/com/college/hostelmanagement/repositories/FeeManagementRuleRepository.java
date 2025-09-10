package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.repositories.entity.FeeManagementRuleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FeeManagementRuleRepository extends JpaRepository<FeeManagementRuleEntity,Long> {
Optional<FeeManagementRuleEntity> findById(long id);

}
