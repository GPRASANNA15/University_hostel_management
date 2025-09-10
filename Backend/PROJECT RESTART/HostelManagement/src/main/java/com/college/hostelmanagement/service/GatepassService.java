package com.college.hostelmanagement.service;

import com.college.hostelmanagement.dto.GatepassRequestDTO;
import com.college.hostelmanagement.dto.GatepassResponseDTO;
import com.college.hostelmanagement.dto.HostelRequestDTO;
import com.college.hostelmanagement.dto.HostelResponseDTO;
import com.college.hostelmanagement.repositories.GatepassRepository;
import com.college.hostelmanagement.repositories.HostelRepository;
import com.college.hostelmanagement.repositories.entity.GatepassEntity;
import com.college.hostelmanagement.repositories.entity.HostelEntity;
import com.college.hostelmanagement.repositories.entity.RoomEntity;
import com.college.hostelmanagement.repositories.entity.StudentDetailEntity;
import com.college.hostelmanagement.updateDTO.GatepassUpdateDTO;
import com.college.hostelmanagement.updateDTO.HostelUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class GatepassService {
    @Autowired
    private GatepassRepository gatepassRepository;
    @Autowired
    private StudentDetailService studentDetailService;
    @Autowired
    private RoomService roomService;

    public GatepassResponseDTO createGatepasses(GatepassRequestDTO dto) {
        GatepassEntity gatepassEntity = new GatepassEntity();
        if (dto.getGatepassType() == AppConstants.GatepassType.LOCAL){
            gatepassEntity.setDate(dto.getDate());
            gatepassEntity.setExitTime(dto.getExitTime());
            StudentDetailEntity id=studentDetailService.allocateId(dto.getStudentId());
            gatepassEntity.setStudent(id);
            gatepassEntity.setPlace(dto.getPlace());
            gatepassEntity.setPurpose(dto.getPurpose());
            gatepassEntity.setStatus(AppConstants.GatepassStatus.PENDING);
            gatepassEntity.setGatepassType(dto.getGatepassType());
            RoomEntity room=roomService.allocateRoomNumber(dto.getRoomNumber());
            gatepassEntity.setRoom(room);
            gatepassEntity.setPhoneNumber(dto.getPhoneNumber());
        }
        else if(dto.getGatepassType()==AppConstants.GatepassType.LONGDAY){
            StudentDetailEntity id=studentDetailService.allocateId(dto.getStudentId());
            gatepassEntity.setStudent(id);
            gatepassEntity.setPlace(dto.getPlace());
            gatepassEntity.setPurpose(dto.getPurpose());
            gatepassEntity.setParentNumber(dto.getParentNumber());
            gatepassEntity.setArrivalDate(dto.getArrivalDate());
            gatepassEntity.setDepartureDate(dto.getDepartureDate());
            gatepassEntity.setDate(dto.getDate());
            gatepassEntity.setGuardianApproval(AppConstants.ParentApproval.PENDING);
            gatepassEntity.setGatepassType(dto.getGatepassType());
            RoomEntity room=roomService.allocateRoomNumber(dto.getRoomNumber());
            gatepassEntity.setRoom(room);
            gatepassEntity.setPhoneNumber(dto.getPhoneNumber());
            gatepassEntity.setStatus(AppConstants.GatepassStatus.PENDING);
        }
        GatepassEntity savedEntity = gatepassRepository.save(gatepassEntity);
        return mapToGatepassResponseDTO(savedEntity);
    }

    public List<GatepassResponseDTO> getAllGatepasses(){
        return gatepassRepository.findAll().stream()
                .map(this::mapToGatepassResponseDTO)
                .collect(Collectors.toList());

    }

    public GatepassResponseDTO getGatepassById(long id)
    {
        GatepassEntity gatepassEntity= gatepassRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gatepass detail not found with id:"+id));
        return mapToGatepassResponseDTO(gatepassEntity);
    }

    public GatepassResponseDTO updateGatepass(long id ,GatepassUpdateDTO dto)
    {
        GatepassEntity existingGatepass = gatepassRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("gatepass not found with id:"+id));
        if(dto.getGatepassType()== AppConstants.GatepassType.LOCAL) {
            Optional.ofNullable(dto.getExitTime()).filter(p -> !p.isEmpty()).ifPresent(existingGatepass::setExitTime);
            Optional.ofNullable(dto.getEntryTime()).filter(p -> !p.isEmpty()).ifPresent(existingGatepass::setEntryTime);
        }
        else if(AppConstants.GatepassType.LONGDAY==dto.getGatepassType()) {
            Optional.ofNullable(dto.getGuardianApproval()).ifPresent(existingGatepass::setGuardianApproval);
        }
        Optional.ofNullable(dto.getStatus()).ifPresent(existingGatepass::setStatus);
        GatepassEntity updatedGatepass= gatepassRepository.save(existingGatepass);

        return mapToGatepassResponseDTO(updatedGatepass);

    }

    public void deleteGatepass(long id){
        GatepassEntity gatepassEntity = gatepassRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gatepass not found with id: " + id));

         gatepassEntity.setStatus(AppConstants.GatepassStatus.TERMINATED);
        gatepassRepository.save(gatepassEntity);
    }
    public GatepassResponseDTO mapToGatepassResponseDTO(GatepassEntity gatepassEntity){
        GatepassResponseDTO dto = new GatepassResponseDTO();
        if(dto.getGatepassType()== AppConstants.GatepassType.LOCAL)
        {
        dto.setId(gatepassEntity.getId());
        dto.setPhoneNumber(gatepassEntity.getPhoneNumber());
        dto.setPurpose(gatepassEntity.getPurpose());
        dto.setPlace(gatepassEntity.getPlace());
        dto.setEntryTime(gatepassEntity.getEntryTime());
        dto.setExitTime(gatepassEntity.getExitTime());
        dto.setStudentId(gatepassEntity.getStudent().getId());
        dto.setStatus(gatepassEntity.getStatus());
        dto.setRoomNumber(gatepassEntity.getRoom().getId());
        dto.setCreatedAt(gatepassEntity.getCreatedAt());
        dto.setUpdatedAt(gatepassEntity.getUpdatedAt());
        dto.setGatepassType(gatepassEntity.getGatepassType());}
        else if(dto.getGatepassType()== AppConstants.GatepassType.LONGDAY){
            dto.setDate(gatepassEntity.getDate());
            dto.setPhoneNumber(gatepassEntity.getPhoneNumber());
            dto.setPlace(gatepassEntity.getPlace());
        dto.setArrivalDate(gatepassEntity.getArrivalDate());
        dto.setDepartureDate(gatepassEntity.getDepartureDate());
        dto.setParentNumber(gatepassEntity.getParentNumber());
            dto.setStudentId(gatepassEntity.getStudent().getId());
            dto.setStatus(gatepassEntity.getStatus());
            dto.setRoomNumber(gatepassEntity.getRoom().getId());
            dto.setCreatedAt(gatepassEntity.getCreatedAt());
            dto.setUpdatedAt(gatepassEntity.getUpdatedAt());
        dto.setGuardianApproval(gatepassEntity.getGuardianApproval());}
        return dto;
    }

    public GatepassRepository getGatepassRepository(){
        return gatepassRepository;
    }
    public void setGatepassRepository(GatepassRepository gatepassRepository){
        this.gatepassRepository=gatepassRepository;
    }

    public StudentDetailService getStudentDetailService() {
        return studentDetailService;
    }

    public void setStudentDetailService(StudentDetailService studentDetailService) {
        this.studentDetailService = studentDetailService;
    }

    public RoomService getRoomService() {
        return roomService;
    }

    public void setRoomService(RoomService roomService) {
        this.roomService = roomService;
    }
}
