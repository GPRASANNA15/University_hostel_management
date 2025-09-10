package com.college.hostelmanagement.service;
import com.college.hostelmanagement.repositories.HostelRepository;
import com.college.hostelmanagement.repositories.RoomRepository;
import com.college.hostelmanagement.dto.RoomRequestDTO;
import com.college.hostelmanagement.dto.RoomResponseDTO;
import com.college.hostelmanagement.repositories.entity.HostelEntity;
import com.college.hostelmanagement.repositories.entity.RoomEntity;
import com.college.hostelmanagement.updateDTO.RoomUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepository;
    @Autowired
    private HostelRepository hostelRepository;
    @Autowired
    private HostelService hostelService;
    public RoomEntity findAvailableRoom(){
        RoomEntity availableRoom = roomRepository.findFirstByStatus(AppConstants.RoomStatus.AVAILABLE).
                orElseThrow(() -> new RuntimeException("No available rooms found"));

         // Reduce occupancy by 1
        availableRoom.setTotalOccupancy(availableRoom.getTotalOccupancy());//TODO check this should not be zero
        availableRoom.setCurrentOccupancy(availableRoom.getCurrentOccupancy()+1);
        // If room is full, update its status
        if (availableRoom.getCurrentOccupancy()>=availableRoom.getTotalOccupancy()) {
            availableRoom.setStatus(AppConstants.RoomStatus.FULL);
         }

        // Save the updated room
        roomRepository.save(availableRoom);
        return availableRoom;
    }

    public RoomResponseDTO createRooms(RoomRequestDTO dto){
        RoomEntity roomEntity = new RoomEntity();
        HostelEntity hostel=hostelService.allocatedHostels(dto.getHostelId());
        roomEntity.setHostel(hostel);
        roomEntity.setType(dto.getType());
        roomEntity.setPicture(dto.getPictures());
        roomEntity.setStatus(AppConstants.RoomStatus.PENDING);
        roomEntity.setTotalOccupancy(dto.getTotalOccupancy());
        roomEntity.setCurrentOccupancy(dto.getCurrentOccupancy());
        RoomEntity savedEntity= roomRepository.save(roomEntity);
        return mapToRoomResponseDTO(savedEntity);
    }

    public List<RoomResponseDTO> getAllRooms(){
        return roomRepository.findAll().stream()
                .map(this::mapToRoomResponseDTO)
                .collect(Collectors.toList());
    }



    public RoomResponseDTO getRoomById(long number){
        RoomEntity roomEntity =roomRepository.findById(number)
                .orElseThrow(() -> new RuntimeException("Room not found with id:"+number));
        return mapToRoomResponseDTO(roomEntity);

    }

    public RoomResponseDTO updateRoom(long number , RoomUpdateDTO dto){
        RoomEntity existingRoom=roomRepository.findById(number)
                .orElseThrow(() -> new RuntimeException("Room not found with id:"+number));
        Optional.ofNullable(dto.getType()).ifPresent(existingRoom::setType);
       Optional.ofNullable(dto.getStatus()).ifPresent(existingRoom::setStatus);
       Optional.ofNullable(dto.getPicture()).filter(p->!p.isEmpty()).ifPresent(existingRoom::setPicture);
       HostelEntity hostel= hostelService.allocatedHostels(dto.getHostelId());
       Optional.ofNullable(hostel).ifPresent(existingRoom::setHostel);
       Optional.ofNullable(dto.getTotalOccupancy()).ifPresent((existingRoom::setTotalOccupancy));
       RoomEntity updatedRoom=roomRepository.save(existingRoom);
        return mapToRoomResponseDTO(updatedRoom);
    }

    public void deleteRoom(long number){
        RoomEntity roomEntity= roomRepository.findById(number)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + number));

        roomEntity.setStatus(AppConstants.RoomStatus.TERMINATED);
        roomRepository.save(roomEntity);
    }
    private RoomResponseDTO mapToRoomResponseDTO(RoomEntity roomEntity) {
        RoomResponseDTO dto = new RoomResponseDTO();
        dto.setNumber(roomEntity.getId());
        dto.setHostelId(roomEntity.getHostel().getId());
        dto.setType(roomEntity.getType());
        dto.setPicture(roomEntity.getPicture());
        dto.setCreatedAt(roomEntity.getCreatedAt());
        dto.setUpdatedAt(roomEntity.getUpdatedAt());
        dto.setStatus(roomEntity.getStatus());
        dto.setCurrentOccupancy(roomEntity.getCurrentOccupancy());
        dto.setTotalOccupancy(roomEntity.getTotalOccupancy());

        return dto;
    }

    public RoomRepository getRoomRepository()
    {

        return roomRepository;
    }

    public void setRoomRepository(RoomRepository roomRepository)
    {

        this.roomRepository= roomRepository;
    }

    public HostelRepository getHostelRepository() {
        return hostelRepository;
    }

    public void setHostelRepository(HostelRepository hostelRepository) {
        this.hostelRepository = hostelRepository;
    }

    public HostelService getHostelService() {
        return hostelService;
    }

    public void setHostelService(HostelService hostelService) {
        this.hostelService = hostelService;
    }

    public RoomEntity allocateRoomNumber(Long roomNumber) {
        return roomRepository.findById(roomNumber)
                .orElseThrow(()->new RuntimeException("Invalid Room"));
    }

}
