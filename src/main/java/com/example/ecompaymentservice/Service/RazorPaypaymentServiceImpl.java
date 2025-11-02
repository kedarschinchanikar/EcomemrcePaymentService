package com.example.ecompaymentservice.Service;

import com.example.ecompaymentservice.dto.paymentResponse;
import com.razorpay.RazorpayClient;
import org.springframework.stereotype.Service;
import com.razorpay.PaymentLink;
import org.json.JSONObject;
import com.razorpay.RazorpayException;

@Service("razorpay")
public class RazorPaypaymentServiceImpl implements  PaymentService{

    private RazorpayClient razorpayClient;

    public RazorPaypaymentServiceImpl(RazorpayClient razorpayClient){

        this.razorpayClient = razorpayClient;
    }

    @Override
    public String doPayment(String email, String phone, Long amount, String orderId) throws RuntimeException {
        try {
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount", amount);
            paymentLinkRequest.put("currency", "INR");
            paymentLinkRequest.put("receipt", orderId);

            JSONObject customer = new JSONObject();
            customer.put("email", email);
            customer.put("phone", phone);
            paymentLinkRequest.put("customer", customer);

            JSONObject notify = new JSONObject();
            notify.put("sms", true);
            notify.put("email", true);

            paymentLinkRequest.put("notify", notify);

            paymentLinkRequest.put("callback_url", "https://domain.com/razorpayWebHook");
            paymentLinkRequest.put("callback_method", "post");

            PaymentLink response = razorpayClient.paymentLink.create(paymentLinkRequest);
            return response.toString();
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
