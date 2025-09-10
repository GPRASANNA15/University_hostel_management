package com.college.hostelmanagement.repositories;

import com.college.hostelmanagement.repositories.entity.RoomEntity;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomRepository  extends JpaRepository<RoomEntity, Long> {
        Optional<RoomEntity> findFirstByStatus(AppConstants.RoomStatus roomStatus);

         Optional<RoomEntity> findById(Long number);


}