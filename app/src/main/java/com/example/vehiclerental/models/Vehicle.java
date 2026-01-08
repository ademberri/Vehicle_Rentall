package com.example.vehiclerental.models;

import java.io.Serializable;

public class Vehicle implements Serializable {
    private int id;
    private String name;
    private double price;
    private String imagePath; // <--- New Variable

    // Constructor
    public Vehicle(int id, String name, double price, String imagePath) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getImagePath() { return imagePath; } // <--- This fixes the error!
}