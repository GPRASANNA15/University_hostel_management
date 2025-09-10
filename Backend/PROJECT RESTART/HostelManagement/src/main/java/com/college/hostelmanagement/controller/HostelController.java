package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.HostelRequestDTO;
import com.college.hostelmanagement.dto.HostelResponseDTO;
import com.college.hostelmanagement.service.HostelService;
import com.college.hostelmanagement.updateDTO.HostelUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/hostels")
public class HostelController {

    @Autowired
    private HostelService hostelService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public HostelResponseDTO createHostels(@ModelAttribute @Valid HostelRequestDTO dto) throws IOException {
        return hostelService.createHostels(dto);
    }

    @GetMapping
    public List<HostelResponseDTO> getAllHostels(){
        return hostelService.getAllHostels();
    }

    @GetMapping("/{id}")
    public HostelResponseDTO getHostelById(@PathVariable Long id)
    {
        return hostelService.getHostelById(id);
    }

    @PutMapping(value = "/{id}",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public HostelResponseDTO updateHostel(@PathVariable Long id, @ModelAttribute @Valid HostelUpdateDTO dto) throws IOException {
        return hostelService.updateHostel(id,dto);
    }
    @DeleteMapping("/{id}")
    public void deleteHostel(@PathVariable Long id){
        hostelService.deleteHostel(id);

    }
}
