package com.ecommerce.paymod.service;

import com.ecommerce.paymod.entity.Payment;

public interface PaymentService {

    Payment createPayment(Long orderId);

    Payment verifyPayment(
            String razorpayOrderId,
            String razorpayPaymentId,
            String razorpaySignature
    );

    Payment getPaymentByOrderId(Long orderId);

}