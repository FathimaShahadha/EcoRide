package ecoride;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Theekshi Ragula
 */
// File: K2557703_Vehicle.java
// This class stores all the details about a car in the system.
// A Vehicle also "has" a RentalPackage --> this is composition because a vehicle depends on its package.

public class K2557703_Vehicle {

    private String carID;

    // the model name of the vehicle (like Toyota Aqua, Nissan Leaf etc.)
    private String model;

    // the category (Compact Petrol, Hybrid, Electric, Luxury SUV)
    private String category;

    // tells if the car is available, reserved, or under maintenance
    private String availabilityStatus;

    // each vehicle has a rental package 
    private K2557703_RentalPackage rentalPackage;

    // empty constructor 
    public K2557703_Vehicle() { }

    //  // constructor with parameters
    public K2557703_Vehicle(String carID, String model, String category, K2557703_RentalPackage rentalPackage) {
        this.carID = carID;
        this.model = model;
        this.category = category;
        this.rentalPackage = rentalPackage;

        // by default.... newly added vehicle is considered available
        this.availabilityStatus = "Available";
    }

    // getters and setters (encapsulation)
    public String getCarID() { return carID; }
    public void setCarID(String carID) { this.carID = carID; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getAvailabilityStatus() { return availabilityStatus; }
    public void setAvailabilityStatus(String availabilityStatus) { this.availabilityStatus = availabilityStatus; }

    public K2557703_RentalPackage getRentalPackage() { return rentalPackage; }
    public void setRentalPackage(K2557703_RentalPackage rentalPackage) { this.rentalPackage = rentalPackage; }

    
     // toString helps to quickly show the car details in a simple text format
    @Override
    public String toString() {
        return carID + " | " + model + " | " + category + " | " + availabilityStatus;
    }
}

