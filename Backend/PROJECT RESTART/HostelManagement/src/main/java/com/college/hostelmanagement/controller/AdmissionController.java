package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.*;
import com.college.hostelmanagement.service.AdmissionService;
import com.college.hostelmanagement.updateDTO.AdmissionUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/admissions")
public class AdmissionController {
    @Autowired
    private AdmissionService admissionService;

    @PostMapping
    public AdmissionResponseDTO createAdmissions(@RequestBody @Valid AdmissionRequestDTO dto){
        return admissionService.createAdmissions(dto);
    }

    @GetMapping
    public List<AdmissionResponseDTO> getAllAdmissions(){
        return admissionService.getAllAdmissions();
    }

    @GetMapping("/{id}")
    public AdmissionResponseDTO getAdmissionById(@PathVariable Long id)
    {
        return admissionService.getAdmissionById(id);
    }
    @GetMapping("/users/{id}")
    public List<AdmissionResponseDTO> getAdmissionByUserId(@PathVariable Long id){
        return admissionService.getAdmissionByUserId(id);
    }
    @PutMapping("/{id}")
    public AdmissionResponseDTO updateAdmission(@PathVariable Long id, @RequestBody @Valid AdmissionUpdateDTO dto){
        return admissionService.updateAdmission(id,dto);
    }
    @DeleteMapping("/{id}")
    public void deleteAdmission(@PathVariable Long id){
        admissionService.deleteAdmission(id);

    }

}
