package com.example.vehiclerental.models;

import java.io.Serializable;

public class Rental implements Serializable {
    private int id;
    private int vehicleId;
    private String vehicleName;
    private String customerName;
    private double totalCost;
    private int days;

    // The Constructor (The blueprint that matches your error!)
    public Rental(int id, int vehicleId, String vehicleName, String customerName, double totalCost, int days) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.customerName = customerName;
        this.totalCost = totalCost;
        this.days = days;
    }

    // Getters
    public int getId() { return id; }
    public String getVehicleName() { return vehicleName; }
    public double getTotalCost() { return totalCost; }
    public int getDays() { return days; }
}