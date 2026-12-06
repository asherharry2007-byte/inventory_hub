package com.ecommerce.paymod.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.paymod.dto.VerifyPaymentRequest;
import com.ecommerce.paymod.entity.Payment;
import com.ecommerce.paymod.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Get payment details
    @GetMapping("/order/{orderId}")
    public ResponseEntity<Payment> getPayment(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                paymentService.getPaymentByOrderId(orderId)
        );
    }

    // Verify Razorpay payment
    @PostMapping("/verify")
    public ResponseEntity<Payment> verifyPayment(
            @Valid @RequestBody VerifyPaymentRequest request) {

        return ResponseEntity.ok(
                paymentService.verifyPayment(
                        request.getRazorpayOrderId(),
                        request.getRazorpayPaymentId(),
                        request.getRazorpaySignature()
                )
        );
    }
}