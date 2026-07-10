package com.example.ecommerce.patterns.behavioral.command;

public class PlaceOrderCommand implements OrderCommand {
    private String orderId;

    public PlaceOrderCommand(String orderId) { this.orderId = orderId; }

    @Override
    public String execute() { return "Order " + orderId + " placed"; }

    @Override
    public String undo() { return "Order " + orderId + " placement UNDONE (cancelled)"; }
}