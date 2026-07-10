package com.example.ecommerce.patterns.behavioral.visitor;

//A CONCRETE visitor: knows how to calculate tax differently depending on the product's category. If we later need a
//"DiscountVisitor" or "ShippingCostVisitor", we just add a NEW class like this one — VisitableProduct never changes.
public class TaxVisitor implements ProductVisitor {
    @Override
    public double visit(VisitableProduct product) {
        //Different tax rates per category — this logic lives HERE,in the visitor, not scattered inside the Product class itself.
        return switch (product.getCategory()) {
            case "Electronics" -> product.getPrice() * 0.15; //15% tax
            case "Food" -> product.getPrice() * 0.05; //5% tax
            default -> product.getPrice() * 0.10; //10% default
        };
    }
}