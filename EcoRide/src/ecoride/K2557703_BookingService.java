package ecoride;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class K2557703_BookingService {

    private List<K2557703_Booking> bookingList;  // List of all bookings
    private Queue<K2557703_Booking> pendingQueue;  // Queue to hold pending bookings 
    private Stack<K2557703_Booking> cancelledStack;  // Stack to hold cancelled bookings

    private static int bookingCounter = 1;  // Auto-increment booking ID counter

    // Constructor initializes lists and sets up the booking service
    public K2557703_BookingService() {
        bookingList = new ArrayList<>();
        pendingQueue = new LinkedList<>();  // FIFO - first booking in, first out
        cancelledStack = new Stack<>();     // LIFO - last cancelled booking stays on top
    }

    // Creating a new booking for a customer
    public K2557703_Booking createBooking(K2557703_Customer customer, K2557703_Vehicle vehicle,
                                          int numberOfDays, double totalKilometers, LocalDate scheduledDate) {

        // Generate a unique booking ID
        String id = String.format("B%04d", bookingCounter++);

        // Create a new booking object
        K2557703_Booking booking = new K2557703_Booking(
                id, customer, vehicle, numberOfDays, totalKilometers, LocalDate.now(), scheduledDate);
        
        // Check if the booking was successfully created
        if (booking == null) {
            System.out.println("Booking failed.");
            return null;
        } else {
            System.out.println("Booking created: " + booking.getBookingID());
        }

        // Ensure the booking is scheduled at least 3 days in advance
        if (!booking.isScheduledAtLeast3DaysBefore(LocalDate.now())) {
            System.out.println("Booking failed: scheduled date must be at least 3 days from today.");
            return null;
        }

        // Check if the car is available for booking
        if (!vehicle.getAvailabilityStatus().equalsIgnoreCase("Available")) {
            System.out.println("Vehicle not available for booking.");
            return null;
        }

        // Mark the vehicle as reserved after successful booking
        vehicle.setAvailabilityStatus("Reserved");

        // Add the booking to the main list
        bookingList.add(booking);

        // Also add the booking to the pending queue
        pendingQueue.add(booking);

        return booking;
    }

    // Search for a booking using its ID
    public K2557703_Booking searchBookingByID(String id) {
        for (K2557703_Booking booking : bookingList) {
            if (booking.getBookingID().equalsIgnoreCase(id))
                return booking;  // Return the booking if found
        }
        return null;  // Return null if no booking is found
    }

    // Search bookings by the customer's name
    public List<K2557703_Booking> searchBookingByCustomerName(String name) {
        List<K2557703_Booking> found = new ArrayList<>();
        for (K2557703_Booking booking : bookingList) {
            // Case-insensitive search on customer name
            if (booking.getCustomer().getName().toLowerCase().contains(name.toLowerCase()))
                found.add(booking);  // Add to list if found
        }
        return found;  // Return list of matching bookings
    }

    // Show all bookings scheduled for a specific date
    public List<K2557703_Booking> viewBookingsByDate(LocalDate date) {
        List<K2557703_Booking> found = new ArrayList<>();
        for (K2557703_Booking booking : bookingList) {
            if (booking.getScheduledDate().equals(date))
                found.add(booking);  // Add to list if the date matches
        }
        return found;  // Return list of bookings for that date
    }

    // Cancel a booking (cannot cancel after 2 days from booking date)
    public boolean cancelBooking(String bookingID) {
        K2557703_Booking booking = searchBookingByID(bookingID);
        if (booking == null) return false;

        // Check if the booking can still be cancelled (within 2 days from booking date)
        if (!booking.canUpdate(LocalDate.now())) {
            System.out.println("Cannot cancel booking: modification period expired.");
            return false;
        }

        // Update booking status to "Cancelled"
        booking.setStatus("Cancelled");

        // Mark vehicle as available again
        booking.getVehicle().setAvailabilityStatus("Available");

        // Add the cancelled booking to the stack (LIFO)
        cancelledStack.push(booking);

        System.out.println("Booking cancelled: " + bookingID);
        return true;
    }

    // Complete a booking (vehicle is returned)
    public boolean completeBooking(String bookingID) {
        K2557703_Booking booking = searchBookingByID(bookingID);
        if (booking == null) return false;

        // Update booking status to "Completed"
        booking.setStatus("Completed");

        // Mark vehicle as available again
        booking.getVehicle().setAvailabilityStatus("Available");

        System.out.println("Booking completed: " + bookingID);
        return true;
    }

    // Get all bookings
    public List<K2557703_Booking> getAllBookings() {
        return new ArrayList<>(bookingList);
    }

    // Get the pending booking queue
    public Queue<K2557703_Booking> getPendingQueue() {
        return new LinkedList<>(pendingQueue);
    }

    // Get the cancelled booking stack
    public Stack<K2557703_Booking> getCancelledStack() {
        return (Stack<K2557703_Booking>) cancelledStack.clone();
    }
    
    // Print all bookings in a table format
    public void viewAllBookings() {

        System.out.println("\n******** ALL BOOKINGS ********");

        // Table header
        System.out.printf("%-10s %-12s %-20s %-12s %-10s %-12s\n",
                "BookID", "CustID", "Vehicle Model", "Days", "KM", "Status");

        System.out.println("************************************************************************");

        // Loop through all bookings and display details
        for (K2557703_Booking booking : bookingList) {
            System.out.printf("%-10s %-12s %-20s %-12d %-10.2f %-12s\n",
                    booking.getBookingID(),
                    booking.getCustomer().getCustomerID(),
                    booking.getVehicle().getModel(),
                    booking.getNumberOfDays(),
                    booking.getTotalKilometers(),
                    booking.getStatus());
        }

        System.out.println("************************************************************************");
    }

    // Show all pending bookings in FIFO order
    public void viewPendingQueue() {

        System.out.println("\n***** Pending Booking Queue *****");

        if (pendingQueue.isEmpty()) {
            System.out.println("No pending bookings in the queue.");
            return;
        }

        // Display pending bookings in FIFO order (queue)
        for (K2557703_Booking booking : pendingQueue) {
            System.out.println(booking.getBookingID() + " - " 
                    + booking.getCustomer().getName() + " - " 
                    + booking.getVehicle().getModel());
        }
    }
    
    // Show recently cancelled bookings in LIFO order
    public void viewCancelledStack() {

        System.out.println("\n***** Cancelled Booking Stack *****");

        if (cancelledStack.isEmpty()) {
            System.out.println("No cancelled bookings in the stack.");
            return;
        }

        // Display cancelled bookings in LIFO order (stack)
        for (int i = cancelledStack.size() - 1; i >= 0; i--) {
            K2557703_Booking booking = cancelledStack.get(i);
            System.out.println(booking.getBookingID() + " - "
                    + booking.getCustomer().getName() + " - "
                    + booking.getVehicle().getModel());
        }
    }
}
