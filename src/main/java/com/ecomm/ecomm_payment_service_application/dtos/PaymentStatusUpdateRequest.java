package com.ecomm.ecomm_payment_service_application.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentStatusUpdateRequest {
    private String paymentId;
    private String status;
}
