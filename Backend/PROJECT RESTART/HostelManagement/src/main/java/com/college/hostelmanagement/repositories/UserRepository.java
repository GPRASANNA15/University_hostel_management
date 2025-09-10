package com.college.hostelmanagement.repositories;
import com.college.hostelmanagement.repositories.entity.UserEntity;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findById(Long id);
    Optional<UserEntity> findByUserNameAndPassword(String userName , String password);

}
