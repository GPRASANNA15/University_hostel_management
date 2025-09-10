package com.college.hostelmanagement.service;

import com.college.hostelmanagement.dto.ComplaintRequestDTO;
import com.college.hostelmanagement.dto.ComplaintResponseDTO;
import com.college.hostelmanagement.dto.GatepassRequestDTO;
import com.college.hostelmanagement.dto.GatepassResponseDTO;
import com.college.hostelmanagement.repositories.ComplaintRepository;
import com.college.hostelmanagement.repositories.GatepassRepository;
import com.college.hostelmanagement.repositories.entity.*;
import com.college.hostelmanagement.updateDTO.ComplaintUpdateDTO;
import com.college.hostelmanagement.updateDTO.GatepassUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ComplaintService {
    @Autowired
    private ComplaintRepository complaintRepository;
    @Autowired
    private RoomService roomService;
    @Autowired
    private StudentDetailService studentDetailService;
    @Autowired
    private HostelService hostelService;
    public ComplaintResponseDTO createComplaints(ComplaintRequestDTO dto) {
        ComplaintEntity complaintEntity = new ComplaintEntity();
        complaintEntity.setComplaintType(dto.getComplaintType());
        StudentDetailEntity id=studentDetailService.allocateId(dto.getStudentId());
        complaintEntity.setStudent(id);
        RoomEntity room=roomService.allocateRoomNumber(dto.getRoomNumber());
        complaintEntity.setRoom(room);
        HostelEntity hostel=hostelService.allocatedHostels(dto.getHostelId());
        complaintEntity.setHostel(hostel);
        complaintEntity.setDate(dto.getDate());
        complaintEntity.setStatus(AppConstants.ComplaintStatus.PENDING);
        complaintEntity.setStudentName(dto.getStudentName());
        ComplaintEntity savedEntity = complaintRepository.save(complaintEntity);
        return mapToComplaintResponseDTO(savedEntity);
    }

    public List<ComplaintResponseDTO> getAllComplaints(){
        return complaintRepository.findAll().stream()
                .map(this::mapToComplaintResponseDTO)
                .collect(Collectors.toList());

    }

    public ComplaintResponseDTO getComplaintById(long id)
    {
        ComplaintEntity complaintEntity= complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint detail not found with id:"+id));
        return mapToComplaintResponseDTO(complaintEntity);
    }

    public ComplaintResponseDTO updateComplaint(long id , ComplaintUpdateDTO dto)
    {
        ComplaintEntity existingComplaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("complaint not found with id:"+id));
        if(dto.getRoomNumber()!=null)
        {
        RoomEntity rooms=roomService.allocateRoomNumber(dto.getRoomNumber());
        Optional.ofNullable(rooms).ifPresent(existingComplaint::setRoom);
        }
        Optional.ofNullable(dto.getStatus()).ifPresent(existingComplaint::setStatus);
        if(dto.getStudentId()!=null)
        {
            StudentDetailEntity student = studentDetailService.allocateId(dto.getStudentId());
            Optional.ofNullable(student).ifPresent(existingComplaint::setStudent);
        }
        Optional.ofNullable(dto.getComplaintType()).ifPresent(existingComplaint::setComplaintType);
        Optional.ofNullable(dto.getDate()).ifPresent(existingComplaint::setDate);
        ComplaintEntity updatedComplaint= complaintRepository.save(existingComplaint);
        return mapToComplaintResponseDTO(updatedComplaint);
    }

    public void deleteComplaint(long id){
        ComplaintEntity complaintEntity = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found with id: " + id));

        complaintEntity.setStatus(AppConstants.ComplaintStatus.TERMINATED);
        complaintRepository.save(complaintEntity);
    }
    public ComplaintResponseDTO mapToComplaintResponseDTO(ComplaintEntity complaintEntity){
        ComplaintResponseDTO dto = new ComplaintResponseDTO();
        dto.setId(complaintEntity.getId());
        dto.setStatus(complaintEntity.getStatus());
        dto.setStudentId(complaintEntity.getStudent().getId());
        dto.setComplaintType(complaintEntity.getComplaintType());
        dto.setDate(complaintEntity.getDate());
        dto.setRoomNumber(complaintEntity.getRoom().getId());
        dto.setCreatedAt(complaintEntity.getCreatedAt());
        dto.setUpdatedAt(complaintEntity.getUpdatedAt());
        dto.setStudentName(complaintEntity.getStudentName());
        dto.setHostelId(complaintEntity.getId());
        return dto;
    }

    public ComplaintRepository getComplaintRepository(){
        return complaintRepository;
    }
    public void setComplaintRepository(ComplaintRepository complaintRepository){
        this.complaintRepository=complaintRepository;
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

    public HostelService getHostelService() {
        return hostelService;
    }

    public void setHostelService(HostelService hostelService) {
        this.hostelService = hostelService;
    }
}
