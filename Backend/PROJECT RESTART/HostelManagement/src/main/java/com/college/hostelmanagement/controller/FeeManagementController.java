package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.ComplaintRequestDTO;
import com.college.hostelmanagement.dto.ComplaintResponseDTO;
import com.college.hostelmanagement.dto.FeeManagementRequestDTO;
import com.college.hostelmanagement.dto.FeeManagementResponseDTO;
import com.college.hostelmanagement.service.ComplaintService;
import com.college.hostelmanagement.service.FeeManagementService;
import com.college.hostelmanagement.updateDTO.ComplaintUpdateDTO;
import com.college.hostelmanagement.updateDTO.FeeManagementUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/fees")
public class FeeManagementController {

        @Autowired
        private FeeManagementService feeManagementService;

        @PostMapping
        public FeeManagementResponseDTO createFees(@RequestBody @Valid FeeManagementRequestDTO dto){
            return feeManagementService.createFees(dto);
        }

        @GetMapping
        public List<FeeManagementResponseDTO> getAllFees(){
            return feeManagementService.getAllFees();
        }

        @GetMapping("/{id}")
        public FeeManagementResponseDTO getFeeById(@PathVariable Long id)
        {
            return feeManagementService.getFeeById(id);
        }

        @PutMapping("/{id}")
        public FeeManagementResponseDTO updateFeeById(@PathVariable Long id, @RequestBody @Valid FeeManagementUpdateDTO dto){
            return feeManagementService.updateFeeById(id,dto);
        }
        @DeleteMapping("/{id}")
        public void deleteFee(@PathVariable Long id){
            feeManagementService.deleteFee(id);

        }

    }


