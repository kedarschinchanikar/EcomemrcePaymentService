package com.example.ecompaymentservice.Service.Stategy;

import org.springframework.stereotype.Service;

@Service
public class PaymentGatewaySelectionStrategyImpl implements PaymentGatewaySelectionStategy {
    @Override
    public int PaymentGatewaySelection() {
        return 0;
    }
}
