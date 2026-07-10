package com.example.ecommerce.patterns.behavioral.templatemethod;

//============================================================
//TEMPLATE METHOD PATTERN
//============================================================
//This abstract class defines the OVERALL algorithm's skeleton in "processOrder()" — the exact sequence of steps NEVER changes between
//subclasses. What DOES change is the individual step implementations, which each subclass provides. This guarantees every order type
//follows the same required steps, in the same order, while still allowing per-type customization.
public abstract class OrderProcessingTemplate {

    //The "template" method — marked "final" so subclasses CANNOT override the overall sequence, only the individual steps below.
    public final String processOrder() {
        StringBuilder log = new StringBuilder();
        log.append(validate()).append(" -> ");
        log.append(chargePayment()).append(" -> ");
        log.append(shipOrder()).append(" -> ");
        log.append(notifyCustomer());
        return log.toString();
    }

    //Steps common to EVERY order type are implemented HERE, once, instead of being duplicated in every subclass.
    protected String validate() { return "Validated order"; }

    protected String notifyCustomer() { return "Customer notified"; }

    //These steps VARY per order type, so each subclass MUST provide its own implementation. Declaring them "abstract" forces that.
    protected abstract String chargePayment();
    protected abstract String shipOrder();
}