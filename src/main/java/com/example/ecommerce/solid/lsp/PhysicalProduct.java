package com.example.ecommerce.solid.lsp;

//Physical products CAN genuinely be refunded (shipped back, etc.), so implementing RefundableItem here is a HONEST promise — calling refund() always behaves sensibly and never surprises the caller.
public class PhysicalProduct implements RefundableItem {
    private double price;

    public PhysicalProduct(double price) { this.price = price; }

    @Override
    public double refund() { return price;  } //full refund
}