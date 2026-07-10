package com.example.ecommerce.patterns.creational.abstractfactory;

//Concrete FACTORY for the "International" family — same idea as LocalShippingFactory but bundles the international-specific pair instead.
public class InternationalShippingFactory implements ShippingProviderFactory {
    @Override
    public ShippingMethod createShippingMethod() { return new InternationalShippingMethod(); }

    @Override
    public Packaging createPackaging() { return new InternationalPackaging(); }
}