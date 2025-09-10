package com.college.hostelmanagement.service;

import com.college.hostelmanagement.dto.PaymentRequestDTO;
import com.college.hostelmanagement.dto.PaymentResponseDTO;
import com.college.hostelmanagement.repositories.PaymentRepository;
import com.college.hostelmanagement.repositories.entity.*;
import com.college.hostelmanagement.updateDTO.PaymentUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private FeeManagementService feeManagementService;
    @Autowired
    private FeeManagementRuleService feeManagementRuleService;
    @Autowired
    private AdmissionService admissionService;

    @Autowired
    private StudentDetailService studentDetailService;

         public PaymentResponseDTO createPayments(PaymentRequestDTO model) {
            PaymentEntity paymentEntity =  new  PaymentEntity();
            List<FeeManagementEntity> feeId=feeManagementService.allocateFeeId(model.getFeeManagementId());
                  paymentEntity.setFeeManagementIds(feeId);
             AdmissionEntity admission=admissionService.allocateAdmission(model.getAdmissionId());
                  paymentEntity.setAdmission(admission);
                  List<FeeManagementRuleEntity> feeRule=feeManagementRuleService.allocateRule(model.getFeeManagementRuleId());
                  paymentEntity.setRule(feeRule);
             StudentDetailEntity stud=studentDetailService.allocateId(model.getStudentId());
             paymentEntity.setStudent(stud);
                  paymentEntity.setAmountPaid(model.getAmountPaid());
                  paymentEntity.setPaymentMode(model.getPaymentMode());
                  paymentEntity.setPaymentDate(model.getPaymentDate());
                  paymentEntity.setCurrency(model.getCurrency());
                  paymentEntity.setTransactionId(model.getTransactionId());
                  paymentEntity.setStatus(AppConstants.PaymentStatus.PENDING);
                  PaymentEntity savedEntity = paymentRepository.save(paymentEntity);
                    return mapToPaymentResponseDTO(savedEntity);
        }
        public List<PaymentResponseDTO> getAllPayments()
        {
            return paymentRepository.findAll().stream()
                    .map(this::mapToPaymentResponseDTO)
                    .collect(Collectors.toList());
        }
        public PaymentResponseDTO getPaymentById(long id) {
            PaymentEntity  paymentEntity = paymentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
            return mapToPaymentResponseDTO(paymentEntity);
        }
        public PaymentResponseDTO updatePaymentById(long id, PaymentUpdateDTO payment) {
            PaymentEntity existingPayment = paymentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));

            Optional.ofNullable(payment.getPaymentMode()).filter(p -> !p.isEmpty()).ifPresent(existingPayment::setPaymentMode);
            Optional.ofNullable(payment.getAmountPaid()).ifPresent(existingPayment::setAmountPaid);
            Optional.ofNullable(payment.getStatus()).ifPresent(existingPayment::setStatus);
            if(payment.getFeeManagementId()!=null){
            List<FeeManagementRuleEntity> feeRule=feeManagementRuleService.allocateRule(payment.getFeeManagementRuleId());
            Optional.ofNullable(feeRule).ifPresent(existingPayment::setRule);}
            if(payment.getFeeManagementRuleId()!=null){
            List<FeeManagementEntity> feeId=feeManagementService.allocateFeeId(payment.getFeeManagementId());
            Optional.ofNullable(feeId).ifPresent(existingPayment::setFeeManagementIds);}
            Optional.ofNullable(payment.getPaymentDate()).ifPresent(existingPayment::setPaymentDate);
            Optional.ofNullable(payment.getPaymentMode()).ifPresent(existingPayment::setPaymentMode);
            AdmissionEntity admission=admissionService.allocateAdmission(payment.getAdmissionId());
            Optional.ofNullable(admission).ifPresent(existingPayment::setAdmission);
            StudentDetailEntity student =studentDetailService.allocateId(payment.getStudentId());
            Optional.ofNullable(student).ifPresent(existingPayment::setStudent);
            Optional.ofNullable(payment.getCurrency()).ifPresent(existingPayment::setCurrency);
            Optional.ofNullable(payment.getTransactionId()).ifPresent(existingPayment::setTransactionId);
            PaymentEntity updatedPayment = paymentRepository.save(existingPayment);
            return mapToPaymentResponseDTO(updatedPayment);
        }
        public void deletePayment(long id) {
            PaymentEntity paymentEntity = paymentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
            paymentEntity.setStatus(AppConstants.PaymentStatus.FAILED);
            paymentRepository.save(paymentEntity);
        }
        private PaymentResponseDTO mapToPaymentResponseDTO(PaymentEntity paymentEntity) {
            PaymentResponseDTO payment = new PaymentResponseDTO();
            payment.setId(paymentEntity.getId());
            payment.setFeeManagementId(paymentEntity.getFeeManagementIds().stream().map(FeeManagementEntity::getId).toList());
            payment.setAdmissionId(paymentEntity.getAdmission().getId());
            payment.setFeeManagementRuleId(paymentEntity.getRule().stream().map(FeeManagementRuleEntity::getId).toList());
            payment.setStudentId(paymentEntity.getStudent().getId());
            payment.setAmountPaid(paymentEntity.getAmountPaid());
            payment.setPaymentMode(paymentEntity.getPaymentMode());
            payment.setPaymentDate(paymentEntity.getPaymentDate());
            payment.setCurrency(paymentEntity.getCurrency());
            payment.setTransactionId(paymentEntity.getTransactionId());
            payment.setStatus(paymentEntity.getStatus());
            payment.setCreatedUser(paymentEntity.getCreatedUser());
            payment.setUpdatedUser(paymentEntity.getUpdatedUser());
            payment.setCreatedAt(paymentEntity.getCreatedAt());
            payment.setUpdatedAt(paymentEntity.getUpdatedAt());
            return payment;
    }

    public StudentDetailService getStudentDetailService() {
        return studentDetailService;
    }

    public void setStudentDetailService(StudentDetailService studentDetailService) {
        this.studentDetailService = studentDetailService;
    }

    public PaymentRepository getPaymentRepository() {
        return paymentRepository;
    }

    public void setPaymentRepository(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public FeeManagementService getFeeManagementService() {
        return feeManagementService;
    }

    public void setFeeManagementService(FeeManagementService feeManagementService) {
        this.feeManagementService = feeManagementService;
    }

    public FeeManagementRuleService getFeeManagementRuleService() {
        return feeManagementRuleService;
    }

    public void setFeeManagementRuleService(FeeManagementRuleService feeManagementRuleService) {
        this.feeManagementRuleService = feeManagementRuleService;
    }

    public AdmissionService getAdmissionService() {
        return admissionService;
    }

    public void setAdmissionService(AdmissionService admissionService) {
        this.admissionService = admissionService;
    }

}
