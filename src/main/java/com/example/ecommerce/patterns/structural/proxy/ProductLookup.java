package com.example.ecommerce.patterns.structural.proxy;

//Common interface — both the REAL service and the PROXY implement this, so callers can't tell which one they're talking to.
public interface ProductLookup { String findProductById(Long id); }