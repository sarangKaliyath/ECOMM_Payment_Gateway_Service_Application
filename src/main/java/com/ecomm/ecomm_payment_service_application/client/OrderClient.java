package com.ecomm.ecomm_payment_service_application.client;

import com.ecomm.ecomm_payment_service_application.dtos.PaymentStatusUpdateRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "ordering-service")
public interface OrderClient {

    @PostMapping("/orders/internal/{orderNumber}/payment-status")
    void updatePaymentStatus(
            @PathVariable String orderNumber,
            @RequestHeader("X-Internal-Api-Key") String apiKey,
            @RequestBody PaymentStatusUpdateRequest request);
}
