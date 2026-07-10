package com.example.ecommerce.patterns.creational.builder;

import com.example.ecommerce.model.Product;
import java.util.List;

public class BuiltOrder {
    private final String customerName;
    private final List<Product> products;
    private final boolean giftWrapped;
    private final String couponCode;

    BuiltOrder(String customerName, List<Product> products, boolean giftWrapped, String couponCode) {
        this.customerName = customerName;
        this.products = products;
        this.giftWrapped = giftWrapped;
        this.couponCode = couponCode;
    }

    public String getCustomerName() { return customerName; }
    public List<Product> getProducts() { return products; }
    public boolean isGiftWrapped() { return giftWrapped; }
    public String getCouponCode() { return couponCode; }
}