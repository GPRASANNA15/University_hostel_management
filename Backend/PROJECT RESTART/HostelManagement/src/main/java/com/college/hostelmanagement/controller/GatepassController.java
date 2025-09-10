package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.GatepassRequestDTO;
import com.college.hostelmanagement.dto.GatepassResponseDTO;
import com.college.hostelmanagement.dto.HostelRequestDTO;
import com.college.hostelmanagement.dto.HostelResponseDTO;
import com.college.hostelmanagement.service.GatepassService;
import com.college.hostelmanagement.service.HostelService;
import com.college.hostelmanagement.updateDTO.GatepassUpdateDTO;
import com.college.hostelmanagement.updateDTO.HostelUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gatepasses")
public class GatepassController {
    @Autowired
    private GatepassService gatepassService;

    @PostMapping
    public GatepassResponseDTO createGatepasses(@RequestBody @Valid GatepassRequestDTO dto){
        return gatepassService.createGatepasses(dto);
    }

    @GetMapping
    public List<GatepassResponseDTO> getAllGatepasses(){

        return gatepassService.getAllGatepasses();
    }

    @GetMapping("/{id}")
    public GatepassResponseDTO getGatepassById(@PathVariable Long id)
    {
        return gatepassService.getGatepassById(id);
    }

    @PutMapping("/{id}")
    public GatepassResponseDTO updateGatepass(@PathVariable Long id, @RequestBody @Valid GatepassUpdateDTO dto){
        return gatepassService.updateGatepass(id,dto);
    }
    @DeleteMapping("/{id}")
    public void deleteGatepass(@PathVariable Long id){
        gatepassService.deleteGatepass(id);

    }

}
