package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.AdmissionRequestDTO;
import com.college.hostelmanagement.dto.AdmissionResponseDTO;
import com.college.hostelmanagement.dto.StudentDetailResponseDTO;
import com.college.hostelmanagement.service.StudentDetailService;
import com.college.hostelmanagement.updateDTO.AdmissionUpdateDTO;
import com.college.hostelmanagement.updateDTO.StudentDetailUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/studentDetails")
public class StudentDetailController {
    @Autowired
    private StudentDetailService studentDetailsService;
    @GetMapping
    public List<StudentDetailResponseDTO> getAllStudentDetails(){
        return studentDetailsService.getAllStudentDetails();
    }

    @GetMapping("/{id}")
    public StudentDetailResponseDTO getStudentDetailById(@PathVariable Long id)
    {
        return studentDetailsService.getStudentDetailById(id);
    }

    @PutMapping("/{id}")
    public StudentDetailResponseDTO updateStudentDetail(@PathVariable Long id, @RequestBody @Valid StudentDetailUpdateDTO dto){
        return studentDetailsService.updateStudentDetail(id,dto);
    }
    @DeleteMapping("/{id}")
    public void deleteStudentDetail(@PathVariable Long id){
        studentDetailsService.deleteStudentDetail(id);

    }


}
