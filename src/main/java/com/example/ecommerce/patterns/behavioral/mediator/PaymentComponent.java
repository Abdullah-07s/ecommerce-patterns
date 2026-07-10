package com.example.ecommerce.patterns.behavioral.mediator;

public class PaymentComponent {
    private CheckoutMediator mediator;

    public PaymentComponent(CheckoutMediator mediator) { this.mediator = mediator; }

    public String processPayment() {
        mediator.notify(this, "PAYMENT_COMPLETE");
        return "Payment: Processing complete";
    }
}