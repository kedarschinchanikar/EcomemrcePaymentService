package com.example.ecompaymentservice.Controller;

import com.example.ecompaymentservice.Service.PaymentService;
import com.example.ecompaymentservice.Service.Stategy.PaymentGatewaySelectionStategy;
import com.example.ecompaymentservice.dto.InitiatepaymentRequestdto;
import com.example.ecompaymentservice.dto.paymentResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

   private PaymentService razorpayPaymentService;
   private PaymentService stripePaymentService;
   private PaymentGatewaySelectionStategy paymentGatewaySelectionStategy;

   public PaymentController(@Qualifier("razorpay") PaymentService razorpayPaymentService,
                            @Qualifier("stirpe") PaymentService stripePaymentService,
                            PaymentGatewaySelectionStategy paymentGatewaySelectionStategy) {
        this.razorpayPaymentService = razorpayPaymentService;
        this.stripePaymentService = stripePaymentService;
        this.paymentGatewaySelectionStategy = paymentGatewaySelectionStategy;
   }

    @PostMapping("/payment")
    public String initiatePayment(@RequestBody InitiatepaymentRequestdto requestdto) {
        int PaymentGatewayOption = choosePaymentGateway();

        switch (PaymentGatewayOption) {
            case 1 : return razorpayPaymentService.doPayment(requestdto.getEmail(), requestdto.getPhoneNumber(), requestdto.getAmount(),
                    requestdto.getOrderId());
            case 2 :  return stripePaymentService.doPayment(requestdto.getEmail(), requestdto.getPhoneNumber(), requestdto.getAmount(),
                    requestdto.getOrderId());
        }
            return null;
    }
    private int choosePaymentGateway(){
        return paymentGatewaySelectionStategy.PaymentGatewaySelection();
    }
}
