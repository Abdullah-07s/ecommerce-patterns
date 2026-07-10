package com.example.ecommerce.patterns.structural.decorator;

public class GiftWrapDecorator extends OrderDecorator {
    public GiftWrapDecorator(Order order) { super(order); }

    @Override
    public double getCost() { return wrappedOrder.getCost() + 3.0; } //Delegates to whatever's wrapped, then adds its OWN cost on top — it doesn't need to know if wrappedOrder is a BasicOrder or ANOTHER decorator already

    @Override
    public String getDescription() { return wrappedOrder.getDescription() + " + Gift Wrap"; }
}