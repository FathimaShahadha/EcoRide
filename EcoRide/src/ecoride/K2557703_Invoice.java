/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ecoride;

/**
 *
 * @author Theekshi Ragula
 */

// This class handles all the calculations for the invoice
// It takes a booking and works out the costs, taxes, discounts and etc....
// This shows abstraction because all calculation details are hidden inside this class

public class K2557703_Invoice {

    // the booking that this invoice is based on
    K2557703_Booking booking;

    // the vehicle used in the booking
    private K2557703_Vehicle vehicle;

    // fields used for all money calculations
    private double basePrice;
    private double extraKmCharge;
    private double discountAmount;
    private double taxAmount;
    private double finalAmount;

    // fields mainly for printing the invoice nicely
    private String carID;
    private String carModel;
    private String carCategory;
    private double dailyRate;
    private int rentalDays;
    private double totalKmUsed;
    private double extraKm;
    private boolean discountApplied;
    private double taxRate;
    private double depositDeducted;

    // constructor 
    public K2557703_Invoice(K2557703_Booking booking) {
        this.booking = booking;
        this.vehicle = booking.getVehicle();

        // copying display information so invoice printing will become easy
        this.carID = vehicle.getCarID();
        this.carModel = vehicle.getModel();
        this.carCategory = vehicle.getCategory();
        this.dailyRate = vehicle.getRentalPackage().getDailyRentalFee();
        this.rentalDays = booking.getNumberOfDays();
        this.totalKmUsed = booking.getTotalKilometers();
        this.depositDeducted = booking.getDeposit();
        this.taxRate = vehicle.getRentalPackage().getTaxRate();

        // once the invoice object is created, it will automatically calculate all values
        calculateInvoice();
    }

    // this method performs all the price calculations 
    public void calculateInvoice() {

        // base price = daily rate * number of days
        basePrice = dailyRate * rentalDays;

        // total free km = (free km per day) * days rented
        int freeKmTotal = vehicle.getRentalPackage().getFreeKmPerDay() * rentalDays;

        // extra km = km used - free km (cannot go below 0)
        extraKm = Math.max(0, totalKmUsed - freeKmTotal);

        // charge for extra km
        extraKmCharge = extraKm * vehicle.getRentalPackage().getExtraKmCharge();

        // discount rule... 10% if 7 or more days
        discountApplied = rentalDays >= 7;
        discountAmount = discountApplied ? (0.10 * basePrice) : 0.0;

        // taxable amount = (base price - discount) + extra km charge
        double taxable = (basePrice - discountAmount) + extraKmCharge;

        // tax value = taxable amount * tax rate
        taxAmount = (taxRate / 100.0) * taxable;

        // final = taxable + tax - deposit
        finalAmount = taxable + taxAmount - depositDeducted;

        // final amount cannot be negative
        if (finalAmount < 0) finalAmount = 0.0;
    }

    // this method prints the full invoice in a simple readable format
    // this is also polymorphism because the method can be overridden later
    public void printInvoice() {
        System.out.println("***** EcoRide Invoice *****");
        System.out.println("Booking ID: " + booking.getBookingID());
        System.out.println("Customer: " + booking.getCustomer().getName() +
                " (" + booking.getCustomer().getCustomerID() + ")");
        System.out.println("Car: " + carID + " - " + carModel + " (" + carCategory + ")");
        System.out.println("Daily Rate: LKR " + (int)dailyRate);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Free Km Total: " +
                (vehicle.getRentalPackage().getFreeKmPerDay() * rentalDays) + " km");
        System.out.println("Total Km Used: " + totalKmUsed + " km");
        System.out.println("Extra Km: " + extraKm + " km");
        System.out.println("Extra Km Charge: LKR " + (int)extraKmCharge);
        System.out.println("Base Price: LKR " + (int)basePrice);
        System.out.println("Discount Applied: " + (discountApplied ? "Yes (10%)" : "No"));
        System.out.println("Discount Amount: LKR " + (int)discountAmount);
        System.out.println("Tax Rate: " + taxRate + "%");
        System.out.println("Tax Amount: LKR " + (int)taxAmount);
        System.out.println("Deposit Deducted: LKR " + (int)depositDeducted);
        System.out.println("Final Payable Amount: LKR " + (int)finalAmount);
        System.out.println("*************************");
    }

    // getter for testing
    public double getFinalAmount() { 
        return finalAmount; 
    }
}

