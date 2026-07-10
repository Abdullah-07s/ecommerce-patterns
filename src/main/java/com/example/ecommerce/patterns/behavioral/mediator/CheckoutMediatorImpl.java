package com.example.ecommerce.patterns.behavioral.mediator;

//The CONCRETE mediator — the only class that knows about ALL checkout components directly. Cart/Payment/Shipping never
//reference each other; they only ever talk through this class.
public class CheckoutMediatorImpl implements CheckoutMediator {

    private PaymentComponent payment;
    private ShippingComponent shipping;
    private StringBuilder log = new StringBuilder();

    //Components are wired in AFTER construction, since they each need a reference to this mediator in their own constructors — avoids a circular "chicken and egg" construction problem.
    public void setPayment(PaymentComponent payment) { this.payment = payment; }
    public void setShipping(ShippingComponent shipping) { this.shipping = shipping; }

    @Override
    public void notify(Object sender, String event) {
        if (event.equals("CHECKOUT_PRESSED")) {
            log.append("Mediator: Cart triggered checkout -> processing payment. ");
            log.append(payment.processPayment()).append(". ");
        } 
        else if (event.equals("PAYMENT_COMPLETE")) {
            log.append("Mediator: Payment done -> triggering shipping. ");
            log.append(shipping.scheduleShipping()).append(". ");
        }
    }

    public String getLog() { return log.toString(); }
}