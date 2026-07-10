package com.example.ecommerce.patterns.behavioral.templatemethod;

public class ExpressOrderProcessing extends OrderProcessingTemplate {
    @Override
    protected String chargePayment() { return "Charged payment + express fee"; }

    @Override
    protected String shipOrder() { return "Shipped via express courier (next day)"; }
}