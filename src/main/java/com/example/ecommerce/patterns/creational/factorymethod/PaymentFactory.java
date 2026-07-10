package com.example.ecommerce.patterns.creational.factorymethod;

import org.springframework.stereotype.Component;

//============================================================
//FACTORY METHOD PATTERN — Step 2: the FACTORY itself
//============================================================
//@Component registers this class as a Spring-managed bean, so Spring will automatically create ONE instance of it and INJECT
//it wherever it's needed (e.g. into CreationalController), instead of us writing "new PaymentFactory()" manually.
@Component
public class PaymentFactory {

    //This single method is the "factory method" that gives the pattern its name. Callers ask for a payment type by NAME (a String) and
    //get back a ready-to-use PaymentMethod object — they never see or write "new CreditCardPayment()" themselves.
    public PaymentMethod create(String type) {
        //Java's "switch expression" (the -> syntax) returns a value directly, so we don't need a separate "return" per branch.
        return switch (type.toUpperCase()) {
            case "CREDIT_CARD" -> new CreditCardPayment();
            case "CRYPTO" -> new CryptoPayment();
            //If someone passes an unrecognized type, we fail LOUDLY and IMMEDIATELY with a clear error, rather than silently
            //returning null 
            default -> throw new IllegalArgumentException("Unsupported payment: " + type);
        };
    }
}