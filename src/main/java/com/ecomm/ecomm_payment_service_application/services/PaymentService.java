package com.ecomm.ecomm_payment_service_application.services;

import com.ecomm.ecomm_payment_service_application.client.OrderClient;
import com.ecomm.ecomm_payment_service_application.dtos.PaymentStatusUpdateRequest;
import com.ecomm.ecomm_payment_service_application.gateways.PaymentGatewaySelectorStrategy;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentService implements IPaymentService{

    @Autowired
    private PaymentGatewaySelectorStrategy paymentGatewaySelectorStrategy;

    @Autowired
    private OrderClient orderClient;

    @Value("${razorpay.key.secret}")
    private String razorpaySecretKey;

    @Value("${internal.api-key}")
    private String internalApiKey;

    public String getPaymentGatewayUrl(Long amount, String orderId, String name, String email, String phoneNumber){
        return paymentGatewaySelectorStrategy.getPaymentGateway().getPaymentGatewayUrl(amount, orderId, name, email, phoneNumber);
    }

    public boolean verifyAndRecordCallback(String paymentId, String paymentLinkId, String orderNumber, String status, String signature) {
        JSONObject attributes = new JSONObject();
        attributes.put("razorpay_payment_id", paymentId);
        attributes.put("payment_link_id", paymentLinkId);
        attributes.put("payment_link_reference_id", orderNumber);
        attributes.put("payment_link_status", status);
        attributes.put("razorpay_signature", signature);

        boolean valid;
        try {
            valid = Utils.verifyPaymentLink(attributes, razorpaySecretKey);
        } catch (RazorpayException e) {
            log.warn("Razorpay callback signature verification failed for order {}", orderNumber, e);
            valid = false;
        }

        if (valid) {
            try {
                String resolvedStatus = "paid".equals(status) ? "PAID" : "FAILED";
                orderClient.updatePaymentStatus(orderNumber, internalApiKey,
                        new PaymentStatusUpdateRequest(paymentId, resolvedStatus));
            } catch (Exception e) {
                log.warn("Failed to notify Ordering Service of payment status for order {}", orderNumber, e);
            }
        }

        return valid;
    }
}
