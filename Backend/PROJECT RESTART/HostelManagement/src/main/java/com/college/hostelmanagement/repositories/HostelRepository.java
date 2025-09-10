package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.repositories.entity.HostelEntity;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface HostelRepository extends JpaRepository<HostelEntity, Long> {
    Optional<HostelEntity> findById(Long id);
    Optional<HostelEntity>findByName(String name);


}
