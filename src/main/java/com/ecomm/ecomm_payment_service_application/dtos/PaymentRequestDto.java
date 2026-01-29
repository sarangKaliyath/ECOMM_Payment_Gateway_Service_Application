package com.ecomm.ecomm_payment_service_application.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDto {
    Long amount;
    String name;
    String email;
    String phoneNumber;
    String orderId;
}
