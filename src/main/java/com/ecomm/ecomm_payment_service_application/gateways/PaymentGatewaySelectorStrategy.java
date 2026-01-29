package com.ecomm.ecomm_payment_service_application.gateways;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentGatewaySelectorStrategy {

    @Autowired
    private RazorpayPaymentGateway razorpayPaymentGateway;

    public IPaymentGateway getPaymentGateway() {
        return razorpayPaymentGateway;
    }
}
