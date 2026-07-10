package com.example.ecommerce.patterns.structural.flyweight;

//This represents shared, reusable data (imagine this held an actual icon image, color scheme, etc. — expensive to create repeatedly).
//This is the "FLYWEIGHT" object — INTRINSIC (shared) state only.
public class CategoryIcon {
    private final String category;
    private final String iconPath; //pretend this is a real icon file path

    public CategoryIcon(String category) {
        this.category = category;
        //Imagine this involved loading a file from disk — expensive!
        this.iconPath = "/icons/" + category.toLowerCase() + ".png";
        System.out.println("Creating NEW icon object for category: " + category);
    }

    public String getIconPath() {
        return iconPath;
    }
}