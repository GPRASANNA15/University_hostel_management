package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.*;
import com.college.hostelmanagement.service.FeeManagementRuleService;
import com.college.hostelmanagement.updateDTO.FeeManagementRuleUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/feeManagementRule")
public class FeeManagementRuleController {

    @Autowired
    private FeeManagementRuleService feeManagementRuleService;

    @PostMapping
    public FeeManagementRuleResponseDTO createFeesRule(@RequestBody @Valid FeeManagementRuleRequestDTO dto){
        return feeManagementRuleService.createFeesRule(dto);
    }

    @GetMapping
    public List<FeeManagementRuleResponseDTO> getAllFeesRule(){
        return feeManagementRuleService.getAllFeesRule();
    }

    @GetMapping("/{id}")
    public FeeManagementRuleResponseDTO getFeeRuleById(@PathVariable Long id)
    {
        return feeManagementRuleService.getFeeRuleById(id);
    }

    @PutMapping("/{id}")
    public FeeManagementRuleResponseDTO updateFeeRuleById(@PathVariable Long id, @RequestBody @Valid FeeManagementRuleUpdateDTO dto){
        return feeManagementRuleService.updateFeeRuleById(id,dto);
    }
    @DeleteMapping("/{id}")
    public void deleteFeeRule(@PathVariable Long id){
        feeManagementRuleService.deleteFeeRule(id);

    }

}
