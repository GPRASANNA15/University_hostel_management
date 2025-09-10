package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.ComplaintRequestDTO;
import com.college.hostelmanagement.dto.ComplaintResponseDTO;
import com.college.hostelmanagement.dto.GatepassRequestDTO;
import com.college.hostelmanagement.dto.GatepassResponseDTO;
import com.college.hostelmanagement.service.ComplaintService;
import com.college.hostelmanagement.service.GatepassService;
import com.college.hostelmanagement.updateDTO.ComplaintUpdateDTO;
import com.college.hostelmanagement.updateDTO.GatepassUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/complaints")
public class ComplaintController {
    @Autowired
    private ComplaintService complaintService;

    @PostMapping
    public ComplaintResponseDTO createComplaints(@RequestBody @Valid ComplaintRequestDTO dto){
        return complaintService.createComplaints(dto);
    }

    @GetMapping
    public List<ComplaintResponseDTO> getAllComplaints(){
        return complaintService.getAllComplaints();
    }

    @GetMapping("/{id}")
    public ComplaintResponseDTO getComplaintById(@PathVariable Long id)
    {
        return complaintService.getComplaintById(id);
    }

    @PutMapping("/{id}")
    public ComplaintResponseDTO updateComplaint(@PathVariable Long id, @RequestBody @Valid ComplaintUpdateDTO dto){
        return complaintService.updateComplaint(id,dto);
    }
    @DeleteMapping("/{id}")
    public void deleteComplaint(@PathVariable Long id){
        complaintService.deleteComplaint(id);

    }

}
