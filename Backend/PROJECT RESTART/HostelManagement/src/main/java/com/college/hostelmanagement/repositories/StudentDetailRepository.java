package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.repositories.entity.StudentDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentDetailRepository extends JpaRepository<StudentDetailEntity,Long> {
    Optional<StudentDetailEntity> findById(long id);
    Optional<StudentDetailEntity>findByName(String name);
}
