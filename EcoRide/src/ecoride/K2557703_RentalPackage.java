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


// A Vehicle will have a RentalPackage.... this is composition.

public class K2557703_RentalPackage {

    // the category name 
    private String categoryName;

    // how much it costs per day for this category
    private double dailyRentalFee;

    // how many free kilometres the user gets per day
    private int freeKmPerDay;

    // how much extra cost per km after free limit
    private double extraKmCharge;

    // tax percentage for this category
    private double taxRate;

    // empty constructor 
    public K2557703_RentalPackage() { }

    // constructor with parameters
    public K2557703_RentalPackage(String categoryName, double dailyRentalFee, int freeKmPerDay,
                                  double extraKmCharge, double taxRate) {

        this.categoryName = categoryName;
        this.dailyRentalFee = dailyRentalFee;
        this.freeKmPerDay = freeKmPerDay;
        this.extraKmCharge = extraKmCharge;
        this.taxRate = taxRate;
    }

    // getters and setters (encapsulation)
    public String getCategoryName() { 
        return categoryName; 
    }

    public void setCategoryName(String categoryName) { 
        this.categoryName = categoryName; 
    }

    public double getDailyRentalFee() { 
        return dailyRentalFee; 
    }

    public void setDailyRentalFee(double dailyRentalFee) { 
        this.dailyRentalFee = dailyRentalFee; 
    }

    public int getFreeKmPerDay() { 
        return freeKmPerDay; 
    }

    public void setFreeKmPerDay(int freeKmPerDay) { 
        this.freeKmPerDay = freeKmPerDay; 
    }

    public double getExtraKmCharge() { 
        return extraKmCharge; 
    }

    public void setExtraKmCharge(double extraKmCharge) { 
        this.extraKmCharge = extraKmCharge; 
    }

    public double getTaxRate() { 
        return taxRate; 
    }

    public void setTaxRate(double taxRate) { 
        this.taxRate = taxRate; 
    }

  // this method will return a simple text version of the rental package
    @Override
    public String toString() {
        return categoryName + " (LKR " + (int)dailyRentalFee + "/day, free " 
                + freeKmPerDay + "km/day)";
    }
}

