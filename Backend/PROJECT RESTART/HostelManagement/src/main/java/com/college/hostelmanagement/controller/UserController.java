package com.college.hostelmanagement.controller;
import com.college.hostelmanagement.dto.AuthenticateRequestDTO;
import com.college.hostelmanagement.dto.AuthenticateResponseDTO;
import com.college.hostelmanagement.dto.UserRequestDTO;
import com.college.hostelmanagement.dto.UserResponseDTO;
import com.college.hostelmanagement.service.UserService;
import com.college.hostelmanagement.updateDTO.UserUpdateRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private  UserService userService; // No @Autowired needed


    @PostMapping
    public UserResponseDTO createUsers(@RequestBody @Valid UserRequestDTO dto)
    {
        return userService.createUsers(dto);
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers()
    {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id)
    {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserResponseDTO updateUser(@PathVariable Long id, @RequestBody @Valid UserUpdateRequestDTO dto)
    {

        return userService.updateUser(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id)
    {
        userService.deleteUser(id);
    }

    @PostMapping("/authenticate")
    public AuthenticateResponseDTO authenticateUser(@RequestBody @Valid AuthenticateRequestDTO dto){
        return  userService.authenticateUser(dto);
    }

}
