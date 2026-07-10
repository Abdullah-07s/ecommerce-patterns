package com.example.ecommerce.patterns.structural.facade;

import org.springframework.stereotype.Component;

//============================================================
//FACADE PATTERN
//============================================================
//This class hides the fact that checkout actually requires coordinating THREE separate subsystems in a specific order.
//The controller (or any other caller) only ever calls ONE method: checkout(...) — it never touches InventoryService, PaymentService,
//or ShippingService directly, and doesn't need to know they exist.
@Component
public class CheckoutFacade {

    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final ShippingService shippingService;

    //The facade OWNS references to all subsystems it coordinates.
    public CheckoutFacade() {
        this.inventoryService = new InventoryService();
        this.paymentService = new PaymentService();
        this.shippingService = new ShippingService();
    }

    //ONE simple call for the outside world; internally it runs the correct multi-step sequence and stops early if any step fails.
    public String checkout(String productName, double amount) {
        if (!inventoryService.reserveStock(productName)) { return "Checkout failed: item out of stock"; }
        if (!paymentService.charge(amount)) { return "Checkout failed: payment declined"; }
        shippingService.scheduleShipping(productName);
        return "Checkout successful for " + productName;
    }
}