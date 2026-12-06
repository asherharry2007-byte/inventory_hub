package com.ecommerce.paymod.integration;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
@Service
public class RazorpayClientService {

    private final RazorpayClient razorpayClient;

    @Value("${kyn5gjR3H2V8fP85mZkV7erY}")
    private String razorpaySecret;

    public RazorpayClientService(RazorpayClient razorpayClient) {
        this.razorpayClient = razorpayClient;
    }

    // Create Razorpay Order
    public Order createOrder(int amount, String receipt)
            throws RazorpayException {

        JSONObject orderRequest = new JSONObject();

        orderRequest.put("amount", amount);
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", receipt);

        return razorpayClient.orders.create(orderRequest);
    }

 // Verify Razorpay Payment Signature
    public boolean verifyPayment(
            String razorpayOrderId,
            String razorpayPaymentId,
            String razorpaySignature) throws RazorpayException {

        JSONObject options = new JSONObject();

        options.put("razorpay_order_id", razorpayOrderId);
        options.put("razorpay_payment_id", razorpayPaymentId);
        options.put("razorpay_signature", razorpaySignature);

        return Utils.verifyPaymentSignature(
                options,
                razorpaySecret
        );
    }
}