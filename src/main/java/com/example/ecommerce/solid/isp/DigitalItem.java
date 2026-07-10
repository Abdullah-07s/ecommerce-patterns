package com.example.ecommerce.solid.isp;

//Digital items are Orderable (they have a price) but NOT Trackable (there's nothing to physically ship/track) — and thanks to splitting
//the interfaces, DigitalItem is never forced to implement a fake getTrackingNumber() method that returns null or throws an exception.
public class DigitalItem implements Orderable {
    private double price;

    public DigitalItem(double price) { this.price = price; }

    @Override
    public double getPrice() { return price; }
}