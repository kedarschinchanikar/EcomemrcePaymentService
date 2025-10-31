package com.example.ecompaymentservice.Service;

import com.example.ecompaymentservice.dto.paymentResponse;
import org.springframework.stereotype.Service;

@Service("stirpe")
public class StripepaymentServiceImpl implements PaymentService {
    @Override
    public String doPayment(String email, String phone, Long amount, String orderId) {
        return null;
    }
}
