package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.RoomRequestDTO;
import com.college.hostelmanagement.service.RoomService;
import com.college.hostelmanagement.dto.RoomResponseDTO;
import com.college.hostelmanagement.updateDTO.RoomUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    @Autowired
    private RoomService roomService;

    @PostMapping
    public RoomResponseDTO createRooms(@RequestBody @Valid RoomRequestDTO dto)
    {
        return roomService.createRooms(dto);
    }

    @GetMapping
    public List<RoomResponseDTO> getAllRooms()
    {
        return roomService.getAllRooms();
    }
    @GetMapping("/hostels/")
    public List<RoomResponseDTO> getAllLuxury(){return roomService.getAllLuxury();}

    @GetMapping("/{id}")
    public RoomResponseDTO getRoomById(@PathVariable Long id)
    {
        return roomService.getRoomById(id);
    }

    @PutMapping("/{id}")
    public RoomResponseDTO updateRoom(@PathVariable Long id, @RequestBody @Valid RoomUpdateDTO dto)
    {
        return roomService.updateRoom(id,dto);
    }

    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Long id)
    {

        roomService.deleteRoom(id);
    }
 }
