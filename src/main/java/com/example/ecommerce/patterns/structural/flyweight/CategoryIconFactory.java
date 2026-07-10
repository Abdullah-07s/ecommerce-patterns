package com.example.ecommerce.patterns.structural.flyweight;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

//============================================================
//FLYWEIGHT PATTERN — the FACTORY that manages sharing
//============================================================
//This cache ensures we only ever create ONE CategoryIcon per unique category string. If 1,000 "Electronics" products ask for their icon, they all get back the SAME shared CategoryIcon instance
//instead of 1,000 separate (wasteful) copies.
@Component
public class CategoryIconFactory {

    private final Map<String, CategoryIcon> cache = new HashMap<>(); //The cache: category name -> shared CategoryIcon instance

    //computeIfAbsent: if "category" is ALREADY in the map, return the existing value. Only if it's MISSING does it actually create ("new CategoryIcon(category)") and store a new one.
    public CategoryIcon getIcon(String category) { return cache.computeIfAbsent(category, CategoryIcon::new); }       
}