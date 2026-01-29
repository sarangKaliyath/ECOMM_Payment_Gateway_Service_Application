package com.ecomm.ecomm_payment_service_application.controllers;

import com.ecomm.ecomm_payment_service_application.dtos.PaymentRequestDto;
import com.ecomm.ecomm_payment_service_application.services.IPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private IPaymentService paymentService;

    @PostMapping("/initiate")
    public String initiatePayment(@RequestBody PaymentRequestDto request){
        return paymentService.getPaymentGatewayUrl(request.getAmount(), request.getOrderId(), request.getName(), request.getEmail(), request.getPhoneNumber());
    }
}
