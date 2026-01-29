package com.ecomm.ecomm_payment_service_application.services;

import com.ecomm.ecomm_payment_service_application.gateways.PaymentGatewaySelectorStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements IPaymentService{

    @Autowired
    private PaymentGatewaySelectorStrategy paymentGatewaySelectorStrategy;

    public String getPaymentGatewayUrl(Long amount, String orderId, String name, String email, String phoneNumber){
        return paymentGatewaySelectorStrategy.getPaymentGateway().getPaymentGatewayUrl(amount, orderId, name, email, phoneNumber);
    }
}
