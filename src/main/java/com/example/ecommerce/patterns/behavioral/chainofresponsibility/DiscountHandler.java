package com.example.ecommerce.patterns.behavioral.chainofresponsibility;

//============================================================
//CHAIN OF RESPONSIBILITY PATTERN — the abstract handler
//============================================================
//Each handler only knows its OWN limit and passes the request along if it can't approve it.
public abstract class DiscountHandler {

    //Reference to the NEXT handler in the chain. If this handler can't approve the request, it forwards to this one instead.
    protected DiscountHandler nextHandler;

    public void setNextHandler(DiscountHandler nextHandler) { this.nextHandler = nextHandler; }

    public abstract String approve(double discountAmount); //Every handler implements its own approval logic
}