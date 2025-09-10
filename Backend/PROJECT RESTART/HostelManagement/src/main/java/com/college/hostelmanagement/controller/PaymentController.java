package com.college.hostelmanagement.controller;

import com.college.hostelmanagement.dto.HostelRequestDTO;
import com.college.hostelmanagement.dto.HostelResponseDTO;
import com.college.hostelmanagement.dto.PaymentRequestDTO;
import com.college.hostelmanagement.dto.PaymentResponseDTO;
import com.college.hostelmanagement.service.HostelService;
import com.college.hostelmanagement.service.PaymentService;
import com.college.hostelmanagement.updateDTO.HostelUpdateDTO;
import com.college.hostelmanagement.updateDTO.PaymentUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/payments")

public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public PaymentResponseDTO createPayments(@RequestBody @Valid PaymentRequestDTO dto){
        return paymentService.createPayments(dto);
    }

    @GetMapping
    public List<PaymentResponseDTO> getAllPayments(){
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public PaymentResponseDTO getPaymentById(@PathVariable Long id)
    {
        return paymentService.getPaymentById(id);
    }

    @PutMapping("/{id}")
    public PaymentResponseDTO updatePaymentById(@PathVariable Long id, @RequestBody @Valid PaymentUpdateDTO dto){
        return paymentService.updatePaymentById(id,dto);
    }
    @DeleteMapping("/{id}")
    public void deletePayment(@PathVariable Long id){
        paymentService.deletePayment(id);

    }
}
