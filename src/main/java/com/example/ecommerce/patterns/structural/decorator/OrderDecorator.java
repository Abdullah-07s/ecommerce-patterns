package com.example.ecommerce.patterns.structural.decorator;

//Abstract decorator: WRAPS an Order and implements the SAME Order interface. This dual nature (IS an Order, HAS an Order) is what
// lets decorators be stacked on top of each other freely.
public abstract class OrderDecorator implements Order {
    protected Order wrappedOrder;

    public OrderDecorator(Order order) { this.wrappedOrder = order; }
}