package com.college.hostelmanagement.service;

import com.college.hostelmanagement.dto.AdmissionRequestDTO;
import com.college.hostelmanagement.dto.AdmissionResponseDTO;
import com.college.hostelmanagement.repositories.AdmissionRepository;
import com.college.hostelmanagement.repositories.entity.AdmissionEntity;
import com.college.hostelmanagement.repositories.entity.HostelEntity;
import com.college.hostelmanagement.repositories.entity.RoomEntity;
import com.college.hostelmanagement.repositories.entity.UserEntity;
import com.college.hostelmanagement.updateDTO.AdmissionUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdmissionService {

    @Autowired
    private RoomService roomService; // Assume this is a service to call Room API

    public AdmissionService(AdmissionRepository admissionRepository, StudentDetailService studentDetailService)
    {
        this.admissionRepository = admissionRepository;
        this.studentDetailService = studentDetailService;
    }
    @Autowired
    private AdmissionRepository admissionRepository;
    @Autowired
    private StudentDetailService studentDetailService;
    @Autowired
    private HostelService hostelService;
    @Autowired
    private UserService userService;
    public AdmissionResponseDTO createAdmissions(AdmissionRequestDTO dto) {
        AdmissionEntity admissionEntity = new AdmissionEntity();
        admissionEntity.setName(dto.getName());
        admissionEntity.setFatherName(dto.getFatherName());
        admissionEntity.setMotherName(dto.getMotherName());
        admissionEntity.setNativePlace(dto.getNativePlace());
        admissionEntity.setCommunity(dto.getCommunity());
        admissionEntity.setEmailId(dto.getEmailId());
        HostelEntity hostel=hostelService.allocatedHostels(dto.getHostelId());
        admissionEntity.setHostel(hostel);
        admissionEntity.setParentNumber(dto.getParentNumber());
        admissionEntity.setContactNumber(dto.getContactNumber());
        admissionEntity.setCurrentAddress(dto.getCurrentAddress());
        admissionEntity.setStatus(AppConstants.AdmissionStatus.PENDING);
        admissionEntity.setGuardianName(dto.getGuardianName());
        admissionEntity.setDOB(dto.getDateOfBirth());
        admissionEntity.setOccupation(dto.getOccupation());
        UserEntity user=userService.findByUserId(dto.getUserId());
        admissionEntity.setCreatedBy(user);
        AdmissionEntity savedEntity = admissionRepository.save(admissionEntity);
        return mapToAdmissionResponseDTO(savedEntity);
    }

    public List<AdmissionResponseDTO> getAllAdmissions(){
        return admissionRepository.findAll().stream()
                .map(this::mapToAdmissionResponseDTO)
                .collect(Collectors.toList());

    }

    public AdmissionResponseDTO getAdmissionById(long id)
    {
        AdmissionEntity admissionEntity= admissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint detail not found with id:"+id));
        return mapToAdmissionResponseDTO(admissionEntity);
    }
    public List<AdmissionResponseDTO> getAdmissionByUserId(long id){
       return  admissionRepository.findByCreatedById(id)
                .stream()
                .map(this::mapToAdmissionResponseDTO)
                .collect(Collectors.toList());

    }

    public AdmissionResponseDTO updateAdmission(long id, AdmissionUpdateDTO dto)
    {
        AdmissionEntity existingEntity = admissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admission not found with id: " + id));

        Optional.ofNullable(dto.getStatus()).ifPresent(existingEntity::setStatus);
        if(dto.getHostelId()!=null){
       HostelEntity hostel=hostelService.allocatedHostels(dto.getHostelId());
        Optional.ofNullable(hostel).ifPresent(existingEntity::setHostel);}
        Optional.ofNullable(dto.getCommunity()).ifPresent(existingEntity::setCommunity);
        Optional.ofNullable(dto.getContactNumber()).ifPresent(existingEntity::setContactNumber);
        Optional.ofNullable(dto.getCurrentAddress()).ifPresent(existingEntity::setCurrentAddress);
        Optional.ofNullable(dto.getNativePlace()).ifPresent(existingEntity::setNativePlace);
        Optional.ofNullable(dto.getEmailId()).ifPresent(existingEntity::setEmailId);
        Optional.ofNullable(dto.getOccupation()).ifPresent(existingEntity::setOccupation);
        Optional.ofNullable(dto.getParentNumber()).ifPresent(existingEntity::setParentNumber);
        Optional.ofNullable(dto.getDateOfBirth()).ifPresent(existingEntity::setDOB);
        Optional.ofNullable(dto.getFatherName()).ifPresent(existingEntity::setFatherName);
        Optional.ofNullable(dto.getMotherName()).ifPresent(existingEntity::setMotherName);
        Optional.ofNullable(dto.getName()).ifPresent(existingEntity::setName);
        Optional.ofNullable(dto.getGuardianName()).ifPresent(existingEntity::setGuardianName);
        // Only allocate room and create student if status is APPROVED and student not yet created
        if (dto.getStatus() != null && AppConstants.AdmissionStatus.APPROVED.equals(dto.getStatus())&& existingEntity.getStudId() == null) {
            RoomEntity allocatedRoom = roomService.findAvailableRoom();
            existingEntity.setRoom(allocatedRoom);
            long studentId = studentDetailService.createStudentFromAdmission(existingEntity);
            existingEntity.setStudId(studentId);
        }
        AdmissionEntity updatedAdmission = admissionRepository.save(existingEntity);
        return mapToAdmissionResponseDTO(updatedAdmission);
    }

    public void deleteAdmission(long id){
        AdmissionEntity admissionEntity = admissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admission not found with id: " + id));

        admissionEntity.setStatus(AppConstants.AdmissionStatus.TERMINATED);
        admissionRepository.save(admissionEntity);
    }
    public AdmissionResponseDTO mapToAdmissionResponseDTO(AdmissionEntity admissionEntity){
        AdmissionResponseDTO dto = new AdmissionResponseDTO();
        dto.setId(admissionEntity.getId());
        dto.setStatus(admissionEntity.getStatus());
        dto.setName(admissionEntity.getName());
        dto.setFatherName(admissionEntity.getFatherName());
        dto.setMotherName(admissionEntity.getMotherName());
        dto.setNativePlace(admissionEntity.getNativePlace());
        dto.setOccupation(admissionEntity.getOccupation());
        if (admissionEntity.getRoom() != null) {
            dto.setRoomNumber(admissionEntity.getRoom().getId());
        } else {
            dto.setRoomNumber(null); // or set a default value / skip setting
        }
         dto.setCreatedBy(admissionEntity.getCreatedBy().getId());
        dto.setCreatedAt(admissionEntity.getCreatedAt());
        dto.setUpdatedAt(admissionEntity.getUpdatedAt());
        dto.setCommunity(admissionEntity.getCommunity());
        dto.setCurrentAddress(admissionEntity.getCurrentAddress());
        if (admissionEntity.getHostel() != null) {
            dto.setHostelId(admissionEntity.getHostel().getId());
        } else {
            dto.setHostelId(null); // or set a default/fallback ID
        }

        dto.setEmailId(admissionEntity.getEmailId());
        dto.setDateOfBirth(admissionEntity.getDOB());
        dto.setParentNumber(admissionEntity.getParentNumber());
        dto.setContactNumber(admissionEntity.getContactNumber());
        dto.setStudId(admissionEntity.getStudId());
        dto.setGuardianName(admissionEntity.getGuardianName());
        return dto;

    }

    public AdmissionRepository getAdmissionRepository()
    {
        return admissionRepository;

    }
    public void setAdmissionRepository(AdmissionRepository admissionRepository)
    {
        this.admissionRepository=admissionRepository;
    }

    public RoomService getRoomService() {
        return roomService;
    }

    public void setRoomService(RoomService roomService) {
        this.roomService = roomService;
    }

    public StudentDetailService getStudentDetailService() {
        return studentDetailService;
    }

    public void setStudentDetailService(StudentDetailService studentDetailService) {
        this.studentDetailService = studentDetailService;
    }

    public UserService getUserService() {
        return userService;
    }

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public HostelService getHostelService() {
        return hostelService;
    }

    public void setHostelService(HostelService hostelService) {
        this.hostelService = hostelService;
    }

    public AdmissionEntity allocateAdmission(Long admissionId) {
        return admissionRepository.findById(admissionId)
                .orElseThrow(()->new RuntimeException("invalid admission id"));
    }
}
