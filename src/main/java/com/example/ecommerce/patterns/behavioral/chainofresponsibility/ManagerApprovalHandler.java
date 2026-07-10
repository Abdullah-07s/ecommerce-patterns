package com.example.ecommerce.patterns.behavioral.chainofresponsibility;

//Handles SMALL discounts on its own. Anything bigger gets passed up.
public class ManagerApprovalHandler extends DiscountHandler {
    @Override
    public String approve(double discountAmount) {
        if (discountAmount <= 100) { return "Manager approved discount of $" + discountAmount; }
        //Too big for this level — forward to the NEXT handler in the chain,if one was configured. This is the "chain" part of the pattern:
        // each handler either resolves the request or passes it forward.
        if (nextHandler != null) { return nextHandler.approve(discountAmount); }
        return "No handler could approve $" + discountAmount;
    }
}