package com.example.ecommerce.patterns.behavioral.chainofresponsibility;

public class CeoApprovalHandler extends DiscountHandler {
    @Override
    public String approve(double discountAmount) {
        //The CEO is the LAST link — no nextHandler needed, since anyone above this level simply doesn't exist in our chain.
        if (discountAmount <= 5000) { return "CEO approved discount of $" + discountAmount; }
        return "Discount of $" + discountAmount + " REJECTED — exceeds all approval limits";
    }
}