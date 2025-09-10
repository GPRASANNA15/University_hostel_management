package com.college.hostelmanagement.service;
import com.college.hostelmanagement.dto.StudentDetailResponseDTO;
import com.college.hostelmanagement.repositories.StudentDetailRepository;
import com.college.hostelmanagement.repositories.entity.AdmissionEntity;
import com.college.hostelmanagement.repositories.entity.HostelEntity;
import com.college.hostelmanagement.repositories.entity.StudentDetailEntity;
import com.college.hostelmanagement.updateDTO.StudentDetailUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class StudentDetailService {
    @Autowired
    private StudentDetailRepository studentDetailRepository;
    @Autowired
    private HostelService hostelService;
    public long createStudentFromAdmission(AdmissionEntity admissionEntity){
        StudentDetailEntity studentDetailEntity = new StudentDetailEntity();
        studentDetailEntity.setName(admissionEntity.getName());
        studentDetailEntity.setFatherName(admissionEntity.getFatherName());
        studentDetailEntity.setMotherName(admissionEntity.getMotherName());
        studentDetailEntity.setNativePlace(admissionEntity.getNativePlace());
        studentDetailEntity.setPhoneNumber(admissionEntity.getParentNumber());
        studentDetailEntity.setContactNumber(admissionEntity.getContactNumber());
        studentDetailEntity.setEmailId(admissionEntity.getEmailId());
        studentDetailEntity.setOccupation(admissionEntity.getOccupation());
        studentDetailEntity.setRoom(admissionEntity.getRoom());
        studentDetailEntity.setHostel(admissionEntity.getHostel());
        studentDetailEntity.setCurrentAddress(admissionEntity.getCurrentAddress());
        studentDetailEntity.setCommunity(admissionEntity.getCommunity());
        studentDetailEntity.setStatus(AppConstants.StudentDetailStatus.APPROVED);
        studentDetailEntity.setGuardianName(admissionEntity.getGuardianName());
        StudentDetailEntity savedStudent = studentDetailRepository.save(studentDetailEntity);
        return savedStudent.getId();
    }

    public List<StudentDetailResponseDTO> getAllStudentDetails(){
        return studentDetailRepository.findAll().stream()
                .map(this::mapToStudentDetailResponseDTO)
                .collect(Collectors.toList());

    }

    public StudentDetailResponseDTO getStudentDetailById(long id)
    {
        StudentDetailEntity studentDetailEntity= studentDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint detail not found with id:"+id));
        return mapToStudentDetailResponseDTO(studentDetailEntity);
    }

    public StudentDetailResponseDTO updateStudentDetail(long id , StudentDetailUpdateDTO dto)
    {
        StudentDetailEntity existingEntity = studentDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("complaint not found with id:"+id));
        Optional.ofNullable(dto.getStatus()).ifPresent(existingEntity::setStatus);
        HostelEntity hostel=hostelService.allocatedHostels(dto.getHostelId());
        Optional.ofNullable(hostel).ifPresent(existingEntity::setHostel);
        Optional.ofNullable(dto.getCommunity()).ifPresent(existingEntity::setCommunity);
        Optional.ofNullable(dto.getContactNumber()).ifPresent(existingEntity::setContactNumber);
        Optional.ofNullable(dto.getCurrentAddress()).ifPresent(existingEntity::setCurrentAddress);
        Optional.ofNullable(dto.getNativePlace()).ifPresent(existingEntity::setNativePlace);
        Optional.ofNullable(dto.getEmailId()).ifPresent(existingEntity::setEmailId);
        Optional.ofNullable(dto.getOccupation()).ifPresent(existingEntity::setOccupation);
        Optional.ofNullable(dto.getPhoneNumber()).ifPresent(existingEntity::setPhoneNumber);
        Optional.ofNullable(dto.getGuardianName()).filter(p->!p.isEmpty()).ifPresent(existingEntity::setGuardianName);

        StudentDetailEntity updatedStudentDetail= studentDetailRepository.save(existingEntity);

        return mapToStudentDetailResponseDTO(updatedStudentDetail);
    }

    public void deleteStudentDetail(long id){
        StudentDetailEntity studentDetailEntity = studentDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found with id: " + id));
        studentDetailEntity.setStatus(AppConstants.StudentDetailStatus.TERMINATED);
        studentDetailRepository.save(studentDetailEntity);
    }
    public StudentDetailResponseDTO mapToStudentDetailResponseDTO(StudentDetailEntity studentDetailEntity){
        StudentDetailResponseDTO dto = new StudentDetailResponseDTO();
        dto.setId(studentDetailEntity.getId());
        dto.setStatus(studentDetailEntity.getStatus());
        dto.setName(studentDetailEntity.getName());
        dto.setFatherName(studentDetailEntity.getFatherName());
        dto.setMotherName(studentDetailEntity.getMotherName());
        dto.setNativePlace(studentDetailEntity.getNativePlace());
        dto.setOccupation(studentDetailEntity.getOccupation());
        dto.setRoomNumber(studentDetailEntity.getRoom().getId());
        dto.setCreatedAt(studentDetailEntity.getCreatedAt());
        dto.setUpdatedAt(studentDetailEntity.getUpdatedAt());
        dto.setCommunity(studentDetailEntity.getCommunity());
        dto.setPhoneNumber(studentDetailEntity.getPhoneNumber());
        dto.setContactNumber(studentDetailEntity.getContactNumber());
        dto.setCurrentAddress(studentDetailEntity.getCurrentAddress());
        dto.setHostelId(studentDetailEntity.getHostel().getId());
        dto.setEmailId(studentDetailEntity.getEmailId());
        dto.setGuardianName(studentDetailEntity.getGuardianName());
        return dto;
    }

    public StudentDetailRepository getStudentDetailRepository(){
        return studentDetailRepository;
    }
    public void setStudentDetailRepository(StudentDetailRepository studentDetailRepository){
        this.studentDetailRepository=studentDetailRepository;
    }

    public HostelService getHostelService() {
        return hostelService;
    }

    public void setHostelService(HostelService hostelService) {
        this.hostelService = hostelService;
    }

    public StudentDetailEntity allocateId(Long studentId) {
        return studentDetailRepository.findById(studentId)
                .orElseThrow(()->new RuntimeException("no student id is available"));
    }




}
