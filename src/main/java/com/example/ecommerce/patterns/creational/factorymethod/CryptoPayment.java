package com.example.ecommerce.patterns.creational.factorymethod;

//Another CONCRETE implementation — same interface, different behavior.
public class CryptoPayment implements PaymentMethod {
    @Override
    public String process(double amount) { return "Processed $" + amount + " via Crypto"; }
}