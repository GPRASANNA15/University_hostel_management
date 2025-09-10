package com.college.hostelmanagement.service;

import com.college.hostelmanagement.dto.HostelResponseDTO;
import com.college.hostelmanagement.repositories.HostelRepository;
import com.college.hostelmanagement.repositories.RoomRepository;
import com.college.hostelmanagement.repositories.entity.HostelEntity;
import com.college.hostelmanagement.dto.HostelRequestDTO;
import com.college.hostelmanagement.dto.UserRequestDTO;
import com.college.hostelmanagement.repositories.entity.RoomEntity;
import com.college.hostelmanagement.repositories.entity.UserEntity;
import com.college.hostelmanagement.updateDTO.HostelUpdateDTO;
import com.college.hostelmanagement.utils.AppConstants;
import com.college.hostelmanagement.utils.FileUploadUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



@Service
public class HostelService {
    @Autowired
    private HostelRepository hostelRepository;



    public HostelResponseDTO createHostels(HostelRequestDTO dto) throws IOException {
        HostelEntity hostelEntity = new HostelEntity();
        List<String> savedPaths = FileUploadUtil.saveFiles("images/hostels", dto.getPictures());
        hostelEntity.setName(dto.getName());
        hostelEntity.setCapacity(dto.getCapacity());
        hostelEntity.setPictures(savedPaths);
        hostelEntity.setHostelTimings(dto.getHostelTimings());
        hostelEntity.setStatus(AppConstants.HostelStatus.PENDING);
        HostelEntity savedEntity = hostelRepository.save(hostelEntity);
        return mapToHostelResponseDTO(savedEntity);
    }

    public List<HostelResponseDTO> getAllHostels(){
        return hostelRepository.findAll().stream()
                .map(this::mapToHostelResponseDTO)
                .collect(Collectors.toList());

    }

    public HostelResponseDTO getHostelById(long id)
    {
        HostelEntity hostelEntity= hostelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hostel detail not found with id:"+id));
        return mapToHostelResponseDTO(hostelEntity);
    }

    public HostelResponseDTO updateHostel(long id , HostelUpdateDTO dto) throws IOException {
        HostelEntity existingHostel = hostelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("hostel not found with id:"+id));
        Optional.ofNullable(dto.getCapacity()).ifPresent(existingHostel::setCapacity);
        if(dto.getPictures()!=null&& dto.getPictures().length>0) {
            List<String> oldFilePaths = existingHostel.getPictures();
            List<String> newPaths = FileUploadUtil.replaceFiles("images/hostels", dto.getPictures(), oldFilePaths);
            Optional.ofNullable(newPaths).ifPresent(existingHostel::setPictures);
        }
        Optional.ofNullable(dto.getName()).ifPresent(existingHostel::setName);
         Optional.ofNullable(dto.getHostelTimings()).filter(p->!p.isEmpty()).ifPresent(existingHostel::setHostelTimings);
         Optional.ofNullable(dto.getStatus()).ifPresent(existingHostel::setStatus);
                HostelEntity updatedHostel= hostelRepository.save(existingHostel);
                return mapToHostelResponseDTO(updatedHostel);

    }

    public void deleteHostel(long id){
        HostelEntity hostelEntity = hostelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("hostel not found with id: " + id));

        hostelEntity.setStatus(AppConstants.HostelStatus.TERMINATED);
        hostelRepository.save(hostelEntity);
    }
    public HostelResponseDTO mapToHostelResponseDTO(HostelEntity hostelEntity){
        HostelResponseDTO dto = new HostelResponseDTO();
        dto.setId(hostelEntity.getId());
        dto.setName(hostelEntity.getName());
        dto.setCreatedAt(hostelEntity.getCreatedAt());
        dto.setUpdatedAt(hostelEntity.getUpdatedAt());
        dto.setStatus(hostelEntity.getStatus());
        dto.setCapacity(hostelEntity.getCapacity());
        dto.setPictures(hostelEntity.getPictures());
        dto.setHostelTimings(hostelEntity.getHostelTimings());

        return dto;

    }

    public HostelRepository getHostelRepository(){
        return hostelRepository;
    }
    public void setHostelRepository(HostelRepository hostelRepository){
        this.hostelRepository=hostelRepository;
    }


    public HostelEntity allocatedHostels(Long id) {
        return  hostelRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No available hostel"));

    }

    public HostelEntity allocateHostel(String hostelName) {
        return hostelRepository.findByName(hostelName)
                .orElseThrow(()->new RuntimeException("Hostel not found"));
    }




}
