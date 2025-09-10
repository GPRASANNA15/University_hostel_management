package com.college.hostelmanagement.service;

import com.college.hostelmanagement.dto.FeeManagementRequestDTO;
import com.college.hostelmanagement.dto.FeeManagementResponseDTO;
import com.college.hostelmanagement.repositories.FeeManagementRepository;
import com.college.hostelmanagement.repositories.entity.FeeManagementEntity;
import com.college.hostelmanagement.repositories.entity.StudentDetailEntity;
import com.college.hostelmanagement.updateDTO.FeeManagementUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FeeManagementService {
    @Autowired
        private FeeManagementRepository feeManagementRepository;
    @Autowired
    private StudentDetailService studentDetailService;

        public FeeManagementResponseDTO createFees(FeeManagementRequestDTO model) {
            FeeManagementEntity feeManagementEntity = new  FeeManagementEntity();
                    feeManagementEntity.setFeeName(model.getFeeName());
                    feeManagementEntity.setFeeCategory(model.getFeeCategory());
                    feeManagementEntity.setCurrency(model.getCurrency());
                     feeManagementEntity.setAmount(model.getAmount());
                    feeManagementEntity.setYearOfStudy(model.getYearOfStudy());
                    feeManagementEntity.setStatus(AppConstants.FeeManagementStatus.PENDING);

            FeeManagementEntity savedEntity = feeManagementRepository.save(feeManagementEntity);
            return mapToFeeManagementResponseDTO(savedEntity);
        }
        public List<FeeManagementResponseDTO> getAllFees() {
            return feeManagementRepository.findAll().stream()
                    .map(this::mapToFeeManagementResponseDTO)
                    .collect(Collectors.toList());
        }
        public FeeManagementResponseDTO getFeeById(long id) {
            FeeManagementEntity feeManagementEntity = feeManagementRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("fees  not found with id: " + id));
            return mapToFeeManagementResponseDTO(feeManagementEntity);
        }

        public FeeManagementResponseDTO updateFeeById(long id, FeeManagementUpdateDTO feeManagement) {
            FeeManagementEntity existingFeeManagement = feeManagementRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("fees not found with id: " + id));
            Optional.ofNullable(feeManagement.getStatus()).ifPresent(existingFeeManagement::setStatus);
            Optional.ofNullable(feeManagement.getCurrency()).ifPresent(existingFeeManagement::setCurrency);
            Optional.ofNullable(feeManagement.getAmount()).ifPresent(existingFeeManagement::setAmount);
            Optional.ofNullable(feeManagement.getFeeCategory()).ifPresent(existingFeeManagement::setFeeCategory);
            Optional.ofNullable(feeManagement.getFeeName()).ifPresent(existingFeeManagement::setFeeName);
            Optional.ofNullable(feeManagement.getYearOfStudy()).ifPresent(existingFeeManagement::setYearOfStudy);
            FeeManagementEntity updatedFeeManagement = feeManagementRepository.save(existingFeeManagement);
            return mapToFeeManagementResponseDTO(updatedFeeManagement);
        }
        public void deleteFee(long id) {
            FeeManagementEntity feeManagementEntity = feeManagementRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
            feeManagementEntity.setStatus(AppConstants.FeeManagementStatus.TERMINATED);
            feeManagementRepository.save(feeManagementEntity);
        }
        private FeeManagementResponseDTO mapToFeeManagementResponseDTO(FeeManagementEntity feeManagementEntity) {
            FeeManagementResponseDTO dto = new FeeManagementResponseDTO();
           dto.setId(feeManagementEntity.getId());
            dto.setFeeCategory(feeManagementEntity.getFeeCategory());
            dto.setAmount(feeManagementEntity.getAmount());
            dto.setFeeName(feeManagementEntity.getFeeName());
            dto.setCurrency(feeManagementEntity.getCurrency());
            dto.setYearOfStudy(feeManagementEntity.getYearOfStudy());
            dto.setStatus(feeManagementEntity.getStatus());
            dto.setCreatedUser(feeManagementEntity.getCreatedUser());
            dto.setUpdatedUser(feeManagementEntity.getUpdatedUser());
            dto.setCreatedAt(feeManagementEntity.getCreatedAt());
            dto.setUpdatedAt(feeManagementEntity.getUpdatedAt());
            return dto;
    }

    public FeeManagementRepository getFeeManagementRepository() {
        return feeManagementRepository;
    }

    public void setFeeManagementRepository(FeeManagementRepository feeManagementRepository) {
        this.feeManagementRepository = feeManagementRepository;
    }

    public StudentDetailService getStudentDetailService() {
        return studentDetailService;
    }

    public void setStudentDetailService(StudentDetailService studentDetailService) {
        this.studentDetailService = studentDetailService;
    }

    public long allocate() {
            FeeManagementEntity allotedFeeId= feeManagementRepository.findByStatus(AppConstants.FeeManagementStatus.PENDING)
                    .orElseThrow(()->new RuntimeException("Fee ID status is paid"));
            feeManagementRepository.save(allotedFeeId);
            return allotedFeeId.getId();
    }

    public List<FeeManagementEntity> allocateFeeId(@NotNull @NotEmpty List<Long> id) {
            return feeManagementRepository.findAllById(id);
    }

    public FeeManagementEntity allocateId(Long feeManagementId) {
            return feeManagementRepository.findById(feeManagementId)
                    .orElseThrow(()->new RuntimeException("invalid id"));
    }
}

