package com.ecomm.ecomm_payment_service_application.gateways;

public interface IPaymentGateway {
    String getPaymentGatewayUrl(Long amount, String orderId, String name, String email, String phoneNumber);
}
