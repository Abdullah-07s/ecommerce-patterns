package com.example.ecommerce.patterns.behavioral.mediator;

//A "colleague" component — it knows about the MEDIATOR,but NOT about PaymentComponent or ShippingComponent directly.
public class CartComponent {
    private CheckoutMediator mediator;

    public CartComponent(CheckoutMediator mediator) { this.mediator = mediator; }

    public String checkoutPressed() {
        //Instead of calling PaymentComponent directly, it just tells the mediator "this event happened" and lets the mediator decide what to do about it.
        mediator.notify(this, "CHECKOUT_PRESSED");
        return "Cart: Checkout button pressed";
    }
}