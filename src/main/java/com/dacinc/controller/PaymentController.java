package com.dacinc.controller;

import com.dacinc.dto.PaymentRequestDTO;
import com.dacinc.dto.PaymentResponseDTO;
import com.dacinc.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment")
@Tag(name = "Payment Gateway", description = "APIs for payment processing")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @PostMapping("/initiate")
    @Operation(summary = "Initiate payment", description = "Initiate a payment transaction. Status will be PENDING initially and automatically updated to SUCCESS after 5 seconds")
    public ResponseEntity<PaymentResponseDTO> initiatePayment(@Valid @RequestBody PaymentRequestDTO paymentRequestDTO) {
        PaymentResponseDTO payment = paymentService.initiatePayment(paymentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(payment);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get payment by ID", description = "Retrieve a specific payment transaction by its ID")
    public ResponseEntity<PaymentResponseDTO> getPaymentById(@PathVariable Long id) {
        PaymentResponseDTO payment = paymentService.getPaymentById(id);
        return ResponseEntity.ok(payment);
    }
    
    @GetMapping("/dealer/{dealerId}")
    @Operation(summary = "Get payments by dealer ID", description = "Retrieve all payment transactions for a specific dealer")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByDealerId(@PathVariable Long dealerId) {
        List<PaymentResponseDTO> payments = paymentService.getPaymentsByDealerId(dealerId);
        return ResponseEntity.ok(payments);
    }
    
    @GetMapping
    @Operation(summary = "Get all payments", description = "Retrieve all payment transactions")
    public ResponseEntity<List<PaymentResponseDTO>> getAllPayments() {
        List<PaymentResponseDTO> payments = paymentService.getAllPayments();
        return ResponseEntity.ok(payments);
    }
}

