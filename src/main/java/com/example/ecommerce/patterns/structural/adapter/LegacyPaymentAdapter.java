package com.example.ecommerce.patterns.structural.adapter;

//============================================================
//ADAPTER PATTERN
//============================================================
//This class's ONLY job is translation: it implements the MODERN interface our app expects, but internally it just calls the OLD
//legacy class and converts data formats as needed (double -> String).The rest of our app never needs to know LegacyPaymentGateway exists —
//it just sees a normal ModernPaymentGateway.
public class LegacyPaymentAdapter implements ModernPaymentGateway {

    private final LegacyPaymentGateway legacyGateway; //We hold a reference to the legacy object we're wrapping ("adapting")

    public LegacyPaymentAdapter(LegacyPaymentGateway legacyGateway) { this.legacyGateway = legacyGateway; }

    @Override
    public String pay(double amount) {
        //Convert modern "double" into whatever format the OLD API needs (a String here), call the old method, and return its result through our MODERN interface's method signature.
        String amountAsString = String.valueOf(amount);
        return legacyGateway.makeLegacyPayment(amountAsString);
    }
}