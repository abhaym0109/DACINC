package com.dacinc.service;

import com.dacinc.dto.PaymentRequestDTO;
import com.dacinc.dto.PaymentResponseDTO;
import com.dacinc.entity.Dealer;
import com.dacinc.entity.Payment;
import com.dacinc.entity.PaymentStatus;
import com.dacinc.repository.DealerRepository;
import com.dacinc.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private DealerRepository dealerRepository;
    
    public PaymentResponseDTO initiatePayment(PaymentRequestDTO paymentRequestDTO) {
        Dealer dealer = dealerRepository.findById(paymentRequestDTO.getDealerId())
                .orElseThrow(() -> new RuntimeException("Dealer not found with id: " + paymentRequestDTO.getDealerId()));
        
        Payment payment = new Payment();
        payment.setDealer(dealer);
        payment.setAmount(paymentRequestDTO.getAmount());
        payment.setMethod(paymentRequestDTO.getMethod());
        payment.setStatus(PaymentStatus.PENDING);
        payment.setTransactionId(UUID.randomUUID().toString());
        
        payment = paymentRepository.save(payment);
        
        // Simulate payment callback after 5 seconds
        simulatePaymentCallback(payment.getId());
        
        return convertToDTO(payment);
    }
    
    @Async
    public CompletableFuture<Void> simulatePaymentCallback(Long paymentId) {
        try {
            Thread.sleep(5000); // Wait for 5 seconds
            
            Payment payment = paymentRepository.findById(paymentId)
                    .orElseThrow(() -> new RuntimeException("Payment not found with id: " + paymentId));
            
            payment.setStatus(PaymentStatus.SUCCESS);
            paymentRepository.save(payment);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Payment payment = paymentRepository.findById(paymentId).orElse(null);
            if (payment != null) {
                payment.setStatus(PaymentStatus.FAILED);
                paymentRepository.save(payment);
            }
        }
        return CompletableFuture.completedFuture(null);
    }
    
    public PaymentResponseDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        return convertToDTO(payment);
    }
    
    public List<PaymentResponseDTO> getPaymentsByDealerId(Long dealerId) {
        return paymentRepository.findByDealerId(dealerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<PaymentResponseDTO> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private PaymentResponseDTO convertToDTO(Payment payment) {
        return new PaymentResponseDTO(
                payment.getId(),
                payment.getDealer().getId(),
                payment.getAmount(),
                payment.getMethod(),
                payment.getStatus(),
                payment.getTransactionId(),
                payment.getCreatedAt(),
                payment.getUpdatedAt()
        );
    }
}

