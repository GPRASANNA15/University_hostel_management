package com.college.hostelmanagement.service;
import com.college.hostelmanagement.dto.FeeManagementRuleRequestDTO;
import com.college.hostelmanagement.dto.FeeManagementRuleResponseDTO;
import com.college.hostelmanagement.repositories.FeeManagementRepository;
import com.college.hostelmanagement.repositories.FeeManagementRuleRepository;
import com.college.hostelmanagement.repositories.entity.FeeManagementEntity;
import com.college.hostelmanagement.repositories.entity.FeeManagementRuleEntity;
import com.college.hostelmanagement.updateDTO.FeeManagementRuleUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class FeeManagementRuleService {
        @Autowired
        private FeeManagementRuleRepository feeManagementRuleRepository;
        @Autowired
        private FeeManagementService feeManagementService;
        @Autowired
        private FeeManagementRepository feeManagementRepository;
        public FeeManagementRuleResponseDTO createFeesRule(FeeManagementRuleRequestDTO model) {
             FeeManagementRuleEntity feeManagementRuleEntity = new FeeManagementRuleEntity();
                    feeManagementRuleEntity.setAmount(model.getAmount());
                    feeManagementRuleEntity.setValidFrom(model.getValidFrom());
                    feeManagementRuleEntity.setValidTo(model.getValidTo());
                    feeManagementRuleEntity.setRule(model.getRule());
                    FeeManagementEntity feeId=feeManagementService.allocateId(model.getFeeManagementId());
                    feeManagementRuleEntity.setFeeManagement(feeId);
                    feeManagementRuleEntity.setDescription(model.getDescription());
                    feeManagementRuleEntity.setStatus(AppConstants.FeeManagementRuleStatus.PENDING);

            FeeManagementRuleEntity savedEntity = feeManagementRuleRepository.save(feeManagementRuleEntity);
            return mapToFeeManagementRuleResponseDTO(savedEntity);
        }

        public List<FeeManagementRuleResponseDTO> getAllFeesRule() {
            return feeManagementRuleRepository.findAll().stream()
                    .map(this::mapToFeeManagementRuleResponseDTO)
                    .collect(Collectors.toList());
        }

        public FeeManagementRuleResponseDTO getFeeRuleById(long id) {
            FeeManagementRuleEntity feeManagementRuleEntity = feeManagementRuleRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
            return mapToFeeManagementRuleResponseDTO(feeManagementRuleEntity);
        }
        public FeeManagementRuleResponseDTO updateFeeRuleById(long id, FeeManagementRuleUpdateDTO feeManagementRule) {
            FeeManagementRuleEntity feeManagementRule1 = feeManagementRuleRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("feeManagementRule not found with id: " + id));
            Optional.ofNullable(feeManagementRule.getRule()).filter(p -> !p.isEmpty()).ifPresent(feeManagementRule1::setRule);
            Optional.ofNullable(feeManagementRule.getDescription()).filter(p -> !p.isEmpty()).ifPresent(feeManagementRule1::setDescription);
            Optional.ofNullable(feeManagementRule.getStatus()).ifPresent(feeManagementRule1::setStatus);
            Optional.ofNullable(feeManagementRule.getAmount()).ifPresent(feeManagementRule1::setAmount);
            Optional.ofNullable(feeManagementRule.getValidTo()).ifPresent(feeManagementRule1::setValidTo);
            Optional.ofNullable(feeManagementRule.getValidFrom()).ifPresent(feeManagementRule1::setValidFrom);
            FeeManagementEntity fees=feeManagementService.allocateId(feeManagementRule.getFeeManagementId());
            Optional.ofNullable(fees).ifPresent(feeManagementRule1::setFeeManagement);
            FeeManagementRuleEntity updatedFeeManagementRule = feeManagementRuleRepository.save(feeManagementRule1);
            return mapToFeeManagementRuleResponseDTO(updatedFeeManagementRule);
        }

        public void deleteFeeRule(long id) {
            FeeManagementRuleEntity feeManagementRuleEntity = feeManagementRuleRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
            feeManagementRuleEntity.setStatus(AppConstants.FeeManagementRuleStatus.INACTIVE);
            feeManagementRuleRepository.save(feeManagementRuleEntity);
        }

        private FeeManagementRuleResponseDTO mapToFeeManagementRuleResponseDTO(FeeManagementRuleEntity feeManagementRuleEntity) {
            FeeManagementRuleResponseDTO feeManagementRule = new FeeManagementRuleResponseDTO();
            feeManagementRule.setId(feeManagementRuleEntity.getId());
            feeManagementRule.setDescription(feeManagementRuleEntity.getDescription());
            feeManagementRule.setAmount(feeManagementRuleEntity.getAmount());
            feeManagementRule.setValidFrom(feeManagementRuleEntity.getValidFrom());
            feeManagementRule.setValidTo(feeManagementRuleEntity.getValidTo());
            feeManagementRule.setFeeManagementId(feeManagementRuleEntity.getFeeManagement().getId());
            feeManagementRule.setRule(feeManagementRuleEntity.getRule());
            feeManagementRule.setStatus(feeManagementRuleEntity.getStatus());
            feeManagementRule.setCreatedUser(feeManagementRuleEntity.getCreatedUser());
            feeManagementRule.setUpdatedUser(feeManagementRuleEntity.getUpdatedUser());
            feeManagementRule.setCreatedAt(feeManagementRuleEntity.getCreatedAt());
            feeManagementRule.setUpdatedAt(feeManagementRuleEntity.getUpdatedAt());
            return feeManagementRule;
    }

    public FeeManagementRuleRepository getFeeManagementRuleRepository() {
        return feeManagementRuleRepository;
    }

    public void setFeeManagementRuleRepository(FeeManagementRuleRepository feeManagementRuleRepository) {
        this.feeManagementRuleRepository = feeManagementRuleRepository;
    }

    public FeeManagementService getFeeManagementService() {
        return feeManagementService;
    }

    public void setFeeManagementService(FeeManagementService feeManagementService) {
        this.feeManagementService = feeManagementService;
    }

    public FeeManagementRepository getFeeManagementRepository() {
        return feeManagementRepository;
    }

    public void setFeeManagementRepository(FeeManagementRepository feeManagementRepository) {
        this.feeManagementRepository = feeManagementRepository;
    }

    public List<FeeManagementRuleEntity> allocateRule(List<Long> feeManagementRuleId) {
            return feeManagementRuleRepository.findAllById(feeManagementRuleId);
    }

   /* public FeeManagementRuleEntity allocateFeeRule(List<Long> feeManagementId) {
            return feeManagementRuleRepository.findByRuleId(feeManagementId)
                    .orElseThrow(()->new RuntimeException("invalid rule id"));
    }*/
}

