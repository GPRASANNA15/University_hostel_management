package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.repositories.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<PaymentEntity,Long> {
    Optional<PaymentEntity>findById(long id);
}
