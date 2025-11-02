package com.example.ecompaymentservice.Service;

import com.example.ecompaymentservice.dto.paymentResponse;

public interface PaymentService {
    String doPayment(String email, String phone, Long amount, String orderId) ;
}
