package com.ecomm.ecomm_payment_service_application.controllers;

import com.ecomm.ecomm_payment_service_application.dtos.PaymentRequestDto;
import com.ecomm.ecomm_payment_service_application.services.IPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private IPaymentService paymentService;

    @Value("${app.frontend.confirmation-url}")
    private String frontendConfirmationUrl;

    @PostMapping("/initiate")
    public String initiatePayment(@RequestBody PaymentRequestDto request){
        return paymentService.getPaymentGatewayUrl(request.getAmount(), request.getOrderId(), request.getName(), request.getEmail(), request.getPhoneNumber());
    }

    @GetMapping("/callback")
    public ResponseEntity<Void> handleCallback(
            @RequestParam("razorpay_payment_id") String paymentId,
            @RequestParam("razorpay_payment_link_id") String paymentLinkId,
            @RequestParam("razorpay_payment_link_reference_id") String orderNumber,
            @RequestParam("razorpay_payment_link_status") String status,
            @RequestParam("razorpay_signature") String signature) {

        boolean valid = paymentService.verifyAndRecordCallback(paymentId, paymentLinkId, orderNumber, status, signature);

        String redirectStatus = valid && "paid".equals(status) ? "paid" : "failed";
        URI location = URI.create(frontendConfirmationUrl + "?orderNumber=" + orderNumber + "&status=" + redirectStatus);
        return ResponseEntity.status(HttpStatus.FOUND).location(location).build();
    }
}
