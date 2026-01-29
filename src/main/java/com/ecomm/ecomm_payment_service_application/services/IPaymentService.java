package com.ecomm.ecomm_payment_service_application.services;

public interface IPaymentService {
    String getPaymentGatewayUrl(Long amount, String orderId, String name, String email, String phoneNumber);
}
