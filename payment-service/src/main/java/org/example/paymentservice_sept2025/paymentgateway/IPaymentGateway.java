package org.example.paymentservice_sept2025.paymentgateway;

public interface IPaymentGateway {

    String generatePaymentLink(Long amount,
                               String orderId,
                               String phoneNumber,
                               String name,
                               String email);
}
