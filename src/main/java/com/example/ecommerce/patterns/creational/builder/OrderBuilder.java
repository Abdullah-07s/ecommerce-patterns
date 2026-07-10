package com.example.ecommerce.patterns.creational.builder;

import com.example.ecommerce.model.Product;
import java.util.ArrayList;
import java.util.List;

public class OrderBuilder {
    private String customerName;
    private List<Product> products = new ArrayList<>();
    private boolean giftWrapped = false;
    private String couponCode = null;

    public OrderBuilder forCustomer(String customerName) {
        this.customerName = customerName;
        return this;
    }

    public OrderBuilder addProduct(Product product) {
        this.products.add(product);
        return this;
    }

    public OrderBuilder withGiftWrap() {
        this.giftWrapped = true;
        return this;
    }

    public OrderBuilder withCoupon(String couponCode) {
        this.couponCode = couponCode;
        return this;
    }

    public BuiltOrder build() { return new BuiltOrder(customerName, products, giftWrapped, couponCode); }
}