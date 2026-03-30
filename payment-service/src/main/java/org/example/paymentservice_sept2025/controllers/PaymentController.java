package org.example.paymentservice_sept2025.controllers;

import org.example.paymentservice_sept2025.dtos.InitiatePaymentRequestDto;
import org.example.paymentservice_sept2025.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/payment")
@RestController
public class PaymentController {

    @Autowired
    private PaymentService paymentService;


    @PostMapping
    public String initiatePayment(@RequestBody
                                      InitiatePaymentRequestDto
                                              paymentRequestDto) {
         return paymentService.getPaymentLink(paymentRequestDto.getAmount(),
                 paymentRequestDto.getOrderId(),
                 paymentRequestDto.getPhoneNumber(),
                 paymentRequestDto.getName(),
                 paymentRequestDto.getEmail());
    }
}
