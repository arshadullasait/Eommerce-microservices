package org.example.paymentservice_sept2025.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("stripeWebhook")
@RestController
public class StripeWebhookController {

    @PostMapping
    public void respondToEvent(@RequestBody String event) {
        System.out.println(event);
    }
}
