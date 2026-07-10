package com.example.ecommerce.patterns.structural.proxy;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

//============================================================
//PROXY PATTERN
//============================================================
//This class implements the SAME interface as RealProductLookup,so any caller can use it as a drop-in replacement. Internally, it checks a cache FIRST — only if the data isn't cached does it
//delegate to the REAL object underneath. This adds caching WITHOUT changing RealProductLookup's code at all.
@Component
@Primary //tells Spring: "when something asks for a ProductLookup, give them THIS one"
public class CachingProductLookupProxy implements ProductLookup {

    private final RealProductLookup realProductLookup;
    private final Map<Long, String> cache = new HashMap<>();

    public CachingProductLookupProxy(RealProductLookup realProductLookup) { this.realProductLookup = realProductLookup; }

    @Override
    public String findProductById(Long id) {
        //Check cache FIRST — avoids hitting the database again for something we've already looked up before.
        if (cache.containsKey(id)) {
            System.out.println("[CACHE HIT] Returning cached result for product " + id);
            return cache.get(id);
        }
        //Cache miss: delegate to the REAL object, then remember the result for next time.
        String result = realProductLookup.findProductById(id);
        cache.put(id, result);
        return result;
    }
}