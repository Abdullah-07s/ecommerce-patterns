package com.example.ecommerce.patterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

//The "COMPOSITE" node — a container that can hold ANY mix of SingleProducts AND other ProductBundles (bundles nested inside bundles), because everything inside implements OrderComponent.
public class ProductBundle implements OrderComponent {
    private String bundleName;

    private List<OrderComponent> items = new ArrayList<>(); //This list can hold leaves (SingleProduct) or other composites (ProductBundle) interchangeably

    public ProductBundle(String bundleName) { this.bundleName = bundleName; }

    public void addItem(OrderComponent item) { items.add(item); }

    @Override
    public double getPrice() {
        //Recursively sums the price of every item — if an item is itself a ProductBundle, ITS getPrice() will recurse further down automatically. We don't need to know how deep it goes.
        double total = 0;
        for (OrderComponent item : items) { total += item.getPrice(); }
        return total;
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder(bundleName + " [");
        for (OrderComponent item : items) { sb.append(item.getDescription()).append(", "); }
        sb.append("]");
        return sb.toString();
    }
}