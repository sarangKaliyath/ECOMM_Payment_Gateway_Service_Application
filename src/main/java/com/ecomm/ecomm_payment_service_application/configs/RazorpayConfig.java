package com.ecomm.ecomm_payment_service_application.configs;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RazorpayConfig {

    @Value("${razorpay.key.id}")
    private String razorpayId;

    @Value("${razorpay.key.secret}")
    private String razorpaySecretKey;

    @Bean
    public RazorpayClient getRazorpayClient() {
        try {
            return new RazorpayClient(razorpayId, razorpaySecretKey);
        } catch (RazorpayException e) {
            throw new RuntimeException(e);
        }
    }
}
