package com.example.ecompaymentservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InitiatepaymentRequestdto {
    private String email;
    private String phoneNumber;
    private Long amount;
    private String orderId;
}
