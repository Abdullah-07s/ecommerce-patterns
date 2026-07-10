package com.example.ecommerce.patterns.creational.abstractfactory;

//Concrete FACTORY for the "Local" family. Its whole job is bundling LocalShippingMethod + LocalPackaging together, so calling code never has to remember "if it's local shipping, I also need local packaging" — this factory remembers that pairing FOR them.
public class LocalShippingFactory implements ShippingProviderFactory {
    @Override
    public ShippingMethod createShippingMethod() { return new LocalShippingMethod(); }

    @Override
    public Packaging createPackaging() { return new LocalPackaging(); }
}