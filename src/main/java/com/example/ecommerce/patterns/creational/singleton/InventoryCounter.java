package com.example.ecommerce.patterns.creational.singleton;

//============================================================
//SINGLETON PATTERN
//Goal: guarantee that ONLY ONE instance of this class ever
//exists in the entire running application, and provide one global point of access to it.
//============================================================
public class InventoryCounter {

    //This static field holds the ONE instance. "static" means it belongs to the CLASS itself, not to any individual object — so there's
    //exactly one copy of this field no matter how many times code references InventoryCounter.
    private static InventoryCounter instance;

    //Regular (non-static) field — belongs to the single instance.
    private int totalItemsSold = 0;

    //The constructor is PRIVATE. This is the core trick of Singleton: it physically prevents any other class from writing
    //"new InventoryCounter()" — that line simply won't compile outside of this file.
    private InventoryCounter() {}

    //This is the ONLY way to get access to the instance."synchronized" prevents a race condition: if two threads call
    //getInstance() at the EXACT same time before "instance" is set,without synchronized they could both see "instance == null"
    //and each create their own separate object — which would break the whole point of Singleton. synchronized makes threads take
    //turns here, so only one can create the instance.
    public static synchronized InventoryCounter getInstance() {
        //Lazy initialization: we only create the object the FIRST time it's requested, not when the class is loaded. Saves memory if it's never used.
        if (instance == null) { instance = new InventoryCounter(); }

        //On every subsequent call, we skip the "if" and just return the SAME object we already created.
        return instance;
    }

    public void recordSale(int quantity) { totalItemsSold += quantity; }

    public int getTotalItemsSold() { return totalItemsSold; }
}