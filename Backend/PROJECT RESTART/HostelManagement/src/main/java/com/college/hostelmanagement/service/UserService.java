package com.college.hostelmanagement.service;

import com.college.hostelmanagement.dto.AuthenticateRequestDTO;
import com.college.hostelmanagement.dto.AuthenticateResponseDTO;
import com.college.hostelmanagement.repositories.UserRepository;
import com.college.hostelmanagement.dto.UserRequestDTO;
import com.college.hostelmanagement.dto.UserResponseDTO;
import com.college.hostelmanagement.repositories.entity.UserEntity;
import com.college.hostelmanagement.updateDTO.UserUpdateRequestDTO;
import com.college.hostelmanagement.utils.AppConstants;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserResponseDTO createUsers(UserRequestDTO dto) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserName(dto.getUserName());
        userEntity.setPassword(dto.getPassword());
        userEntity.setEmailId(dto.getEmailId());
        userEntity.setRole(dto.getRole());
        userEntity.setStatus(AppConstants.UserStatus.PENDING);
        UserEntity savedEntity = userRepository.save(userEntity);
        return mapToUserResponseDTO(savedEntity);
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToUserResponseDTO)
                .collect(Collectors.toList());
    }

    public UserResponseDTO getUserById(long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return mapToUserResponseDTO(userEntity);
    }

    public UserResponseDTO updateUser(long id, UserUpdateRequestDTO dto) {
        UserEntity existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        Optional.ofNullable(dto.getPassword()).filter(p -> !p.isEmpty()).ifPresent(existingUser::setPassword);
        Optional.ofNullable(dto.getRole()).ifPresent(existingUser::setRole);
        Optional.ofNullable(dto.getApprovedBy()).ifPresent(existingUser::setApprovedBy);
        Optional.ofNullable(dto.getStatus()).ifPresent(existingUser::setStatus);
        Optional.ofNullable(dto.getUserName()).ifPresent(existingUser::setUserName);
        Optional.ofNullable(dto.getEmailId()).ifPresent(existingUser::setEmailId);

        return mapToUserResponseDTO(userRepository.save(existingUser));
    }
public UserEntity findByUserId(long id){
        return userRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid User Id"));
}

    public void deleteUser(long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        userEntity.setStatus(AppConstants.UserStatus.TERMINATED);
        userRepository.save(userEntity);
    }
    public AuthenticateResponseDTO authenticateUser(AuthenticateRequestDTO dto) {
        UserEntity det=userRepository.findByUserNameAndPassword(dto.getUserName(), dto.getPassword()).orElseThrow(()->new RuntimeException("invalid data"));
        return  mapToAuthenticateResponseDTO(det);
    }

    private AuthenticateResponseDTO mapToAuthenticateResponseDTO(UserEntity det) {
        AuthenticateResponseDTO dto=new AuthenticateResponseDTO();
        if(det.getStatus()==AppConstants.UserStatus.APPROVED){
            dto.setUserName(det.getUserName());
            dto.setStatus(det.getStatus());
            dto.setRole(det.getRole());
            dto.setId(det.getId());
        }else{
            throw new RuntimeException("Sign in failed");
        }
        return dto;
    }

    private UserResponseDTO mapToUserResponseDTO(UserEntity userEntity) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(userEntity.getId());
        dto.setUserName(userEntity.getUserName());
        dto.setRole(userEntity.getRole());
        dto.setApprovedBy(userEntity.getApprovedBy());
        dto.setEmailId(userEntity.getEmailId());
        dto.setStatus(userEntity.getStatus());
        dto.setCreatedAt(userEntity.getCreatedAt());
        dto.setUpdatedAt(userEntity.getUpdatedAt());
        dto.setPassword(userEntity.getPassword());
        return dto;

    }

    public UserRepository getUserRepository() {

        return userRepository;
    }

    public void setUserRepository(UserRepository userRepository) {

        this.userRepository = userRepository;
    }


}
