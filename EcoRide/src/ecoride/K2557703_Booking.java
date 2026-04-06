package ecoride;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class K2557703_Booking {

    private String bookingID;  
    private K2557703_Customer customer;  
    private K2557703_Vehicle vehicle; 
    private int numberOfDays;  // Number of rental days
    private double totalKilometers;  // Total kilometers the customer expects to drive
    private LocalDate bookingDate;  // Date the booking was created
    private LocalDate scheduledDate;  // Date the rental starts
    private double deposit;  // Deposit amount for the booking
    private String status;  // Status of the booking 
    public static final double DEFAULT_DEPOSIT = 5000.0;  // Default deposit value

    // Empty constructor
    public K2557703_Booking() { }

    // Constructor to initialize booking details
    public K2557703_Booking(String bookingID, K2557703_Customer customer, K2557703_Vehicle vehicle,
                            int numberOfDays, double totalKilometers, LocalDate bookingDate, LocalDate scheduledDate) {
        this.bookingID = bookingID;
        this.customer = customer;
        this.vehicle = vehicle;
        this.numberOfDays = numberOfDays;
        this.totalKilometers = totalKilometers;
        this.bookingDate = bookingDate;
        this.scheduledDate = scheduledDate;
        this.deposit = DEFAULT_DEPOSIT;  
        this.status = "Active";  // Booking starts as "Active"
    }

    // Getters and setters
    public String getBookingID() { return bookingID; }
    public void setBookingID(String bookingID) { this.bookingID = bookingID; }

    public K2557703_Customer getCustomer() { return customer; }
    public void setCustomer(K2557703_Customer customer) { this.customer = customer; }

    public K2557703_Vehicle getVehicle() { return vehicle; }
    public void setVehicle(K2557703_Vehicle vehicle) { this.vehicle = vehicle; }

    public int getNumberOfDays() { return numberOfDays; }
    public void setNumberOfDays(int numberOfDays) { this.numberOfDays = numberOfDays; }

    public double getTotalKilometers() { return totalKilometers; }
    public void setTotalKilometers(double totalKilometers) { this.totalKilometers = totalKilometers; }

    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }

    public LocalDate getScheduledDate() { return scheduledDate; }
    public void setScheduledDate(LocalDate scheduledDate) { this.scheduledDate = scheduledDate; }

    public double getDeposit() { return deposit; }
    public void setDeposit(double deposit) { this.deposit = deposit; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // Checks if the booking is scheduled at least 3 days in advance
    public boolean isScheduledAtLeast3DaysBefore(LocalDate now) {
        return !scheduledDate.isBefore(now.plusDays(3));
    }

    // Checks if the booking can be updated....... within 2 days from booking date
    public boolean canUpdate(LocalDate now) {
        return !now.isAfter(bookingDate.plusDays(2));
    }

    // Provides a readable summary of the booking
    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return bookingID + " | " + customer.getCustomerID() + " | " + vehicle.getCarID() +
                " | Start:" + scheduledDate.format(f) + " | Days:" + numberOfDays + " | Status:" + status;
    }
}
