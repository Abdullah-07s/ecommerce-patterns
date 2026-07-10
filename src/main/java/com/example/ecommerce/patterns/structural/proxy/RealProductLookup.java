package com.example.ecommerce.patterns.structural.proxy;

import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.model.Product;
import org.springframework.stereotype.Component;

//The REAL object — does an actual (potentially slow) database lookup every single time it's called, with no caching of its own.
@Component
public class RealProductLookup implements ProductLookup {

    private final ProductRepository productRepository;

    public RealProductLookup(ProductRepository productRepository) { this.productRepository = productRepository; }

    @Override
    public String findProductById(Long id) {
        System.out.println("[DB HIT] Querying database for product " + id);
        return productRepository.findById(id).map(Product::getName).orElse("Product not found");
    }
}