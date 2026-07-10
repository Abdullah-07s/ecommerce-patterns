package com.example.ecommerce.solid.isp;

//Physical items genuinely need BOTH capabilities, so this class implements both small interfaces — composing exactly what it needs,nothing more.
public class PhysicalItem implements Orderable, Trackable {
    private double price;
    private String trackingNumber;

    public PhysicalItem(double price, String trackingNumber) {
        this.price = price;
        this.trackingNumber = trackingNumber;
    }

    @Override
    public double getPrice() { return price; }

    @Override
    public String getTrackingNumber() { return trackingNumber; }
}