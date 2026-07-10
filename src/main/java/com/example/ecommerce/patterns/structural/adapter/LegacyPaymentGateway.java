package com.example.ecommerce.patterns.structural.adapter;

//Imagine this class comes from an OLD third-party payment library. We can't modify it (maybe it's a compiled .jar with no source),
//and its method name/signature doesn't match what OUR app expects.
public class LegacyPaymentGateway { 
    public String makeLegacyPayment(String amountInDollars) {
        return "[LEGACY SYSTEM] Charged $" + amountInDollars;
    }
}