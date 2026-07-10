package com.example.ecommerce.solid.lsp;

//IMPORTANT LSP LESSON: DigitalProduct does NOT implement RefundableItem, because digital downloads (in this business rule)
//are non-refundable once accessed. If we had FORCED it to implement RefundableItem anyway (like the classic "Square extends Rectangle" trap), calling refund() on it would either throw an exception or
//silently return 0 — either way, any code written against "RefundableItem refund()" expecting a real refund would be SILENTLY
//broken when a DigitalProduct was substituted in. Simply NOT implementing the interface when the behavior doesn't truly apply
//is what keeps the substitution promise honest.
public class DigitalProduct {
    private double price;

    public DigitalProduct(double price) { this.price = price; }

    public String getNoRefundPolicy() { return "Digital products are non-refundable once downloaded"; }
}