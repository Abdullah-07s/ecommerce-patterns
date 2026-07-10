package com.example.ecommerce.patterns.behavioral.templatemethod;

public class StandardOrderProcessing extends OrderProcessingTemplate {
    @Override
    protected String chargePayment() { return "Charged standard payment"; }

    @Override
    protected String shipOrder() { return "Shipped via standard courier (3-5 days)"; }
}