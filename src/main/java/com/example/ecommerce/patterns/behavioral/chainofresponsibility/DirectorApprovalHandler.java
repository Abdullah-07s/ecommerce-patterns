package com.example.ecommerce.patterns.behavioral.chainofresponsibility;

public class DirectorApprovalHandler extends DiscountHandler {
    @Override
    public String approve(double discountAmount) {
        if (discountAmount <= 500) { return "Director approved discount of $" + discountAmount; }
        if (nextHandler != null) { return nextHandler.approve(discountAmount); }
        return "No handler could approve $" + discountAmount;
    }
}