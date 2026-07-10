package com.example.ecommerce.solid.isp;

//Small, focused interface — ONLY about shipment tracking. Notice this is SEPARATE from Orderable — a "fat" interface would
//have crammed both getPrice() AND getTrackingNumber() together,forcing EVERY item (even digital ones with no shipment) to
// implement tracking methods they don't need.
public interface Trackable { String getTrackingNumber(); }