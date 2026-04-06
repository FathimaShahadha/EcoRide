package ecoride;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class K2557703_Display {

    // Displays all available vehicles
    public static void viewAvailableVehicles(K2557703_VehicleService vehicleService) {
        System.out.println("\n******** AVAILABLE VEHICLES ********");
        System.out.printf("%-10s %-20s %-18s %-15s\n", "CarID", "Model", "Category", "Status");
        System.out.println("***************************************************************");

        boolean found = false;

        // Loop through and display only available vehicles
        for (K2557703_Vehicle v : vehicleService.getAllVehicles()) {
            if (v.getAvailabilityStatus().equalsIgnoreCase("Available")) {
                found = true;
                System.out.printf("%-10s %-20s %-18s %-15s\n", v.getCarID(), v.getModel(), v.getCategory(), v.getAvailabilityStatus());
            }
        }

        // Display a message if no vehicles are available
        if (!found) {
            System.out.println("No available vehicles at the moment.");
        }

        System.out.println("***************************************************************");
    }

    // Creates a new booking for the customer
    public static void createBooking(Scanner sc, K2557703_Customer customer, K2557703_VehicleService vehicleService, K2557703_BookingService bookingService) {
        System.out.println("\n***** Create New Booking *****");

        // Ask for vehicle ID to book
        System.out.print("Enter Vehicle ID: ");
        String vid = sc.nextLine();

        // Search for the vehicle by ID
        K2557703_Vehicle vehicle = vehicleService.searchVehicleByID(vid);
        if (vehicle == null) {
            System.out.println("Error: Vehicle not found.");
            return;
        }

        // Ask for number of days and total kilometers
        System.out.print("Number of days: ");
        int days = Integer.parseInt(sc.nextLine());
        System.out.print("Expected total kilometers: ");
        double km = Double.parseDouble(sc.nextLine());

        // Ask for the scheduled rental start date
        System.out.print("Enter scheduled date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        // Create the booking
        K2557703_Booking created = bookingService.createBooking(customer, vehicle, days, km, date);

        // Show success message
        if (created != null) {
            System.out.println("Booking created successfully!");
            System.out.println("Booking ID: " + created.getBookingID());
            System.out.println("Vehicle: " + created.getVehicle().getModel());
        }
    }

    // Cancels a booking by its ID
    public static void cancelBooking(Scanner sc, K2557703_BookingService bookingService) {
        System.out.println("\n***** Cancel Booking *****");

        // Ask for booking ID to cancel
        System.out.print("Enter Booking ID to cancel: ");
        String id = sc.nextLine();

        // Attempt to cancel the booking
        boolean result = bookingService.cancelBooking(id);

        // Display the appropriate message based on success or failure
        if (!result) {
            System.out.println("Error: Booking ID not found OR cannot cancel (time limit passed).");
        } else {
            System.out.println("Booking cancelled successfully!");
        }
    }

    // Completes a booking (marks it as complete)
    public static void completeBooking(Scanner sc, K2557703_BookingService bookingService) {
        System.out.println("\n***** Complete Booking *****");

        // Ask for booking ID to mark as complete
        System.out.print("Enter Booking ID to complete: ");
        String id = sc.nextLine();

        // Attempt to complete the booking
        boolean result = bookingService.completeBooking(id);

        // Display appropriate message based on success or failure
        if (!result) {
            System.out.println("Error: Booking ID not found.");
        } else {
            System.out.println("Booking completed successfully!");
        }
    }

    // Generates an invoice for a completed booking
    public static void generateInvoice(Scanner sc, K2557703_BookingService bookingService, K2557703_InvoiceService invoiceService) {
        System.out.println("\n***** Generate Invoice *****");

        // Ask for the booking ID to generate invoice
        System.out.print("Enter Booking ID: ");
        String id = sc.nextLine();

        // Find the booking
        K2557703_Booking booking = bookingService.searchBookingByID(id);
        if (booking == null) {
            System.out.println("Error: Booking not found.");
            return;
        }

        // Ensure the booking is completed before generating invoice
        if (!booking.getStatus().equalsIgnoreCase("Completed")) {
            System.out.println("Invoice can be generated ONLY after the booking is completed.");
            return;
        }

        // Generate the invoice
        K2557703_Invoice invoice = invoiceService.generateInvoice(booking);
        System.out.println("Invoice generated successfully!");
        invoice.printInvoice(); // Print the invoice
    }

    // Displays the invoices for a customer
    public static void viewMyInvoices(K2557703_Customer customer, K2557703_InvoiceService invoiceService) {
        System.out.println("\n************* My Invoices *************");

        boolean found = false;

        // Loop through invoices and display the ones belonging to the current customer
        for (K2557703_Invoice inv : invoiceService.getAllInvoices()) {
            if (inv.booking.getCustomer().getCustomerID().equals(customer.getCustomerID())) {
                found = true;
                inv.printInvoice();
                System.out.println("-----------------------------------");
            }
        }

        // If no invoices are found, display a message
        if (!found) {
            System.out.println("You have no invoices yet.");
        }
    }

    // Allows the customer to view their bookings by ID or Name
    public static void viewMyBookings(K2557703_Customer customer, K2557703_BookingService bookingService) {
        System.out.println("\n************* My Bookings *************");

        boolean found = false;

        // Prompt user to choose a search method (Booking ID or Customer Name)
        System.out.println("1. Search by Booking ID");
        System.out.println("2. Search by Customer Name");
        System.out.print("Enter your choice: ");
        Scanner sc = new Scanner(System.in);
        String choice = sc.nextLine();

        if (choice.equals("1")) {
            // Search by Booking ID
            System.out.print("Enter Booking ID: ");
            String bookingID = sc.nextLine();
            K2557703_Booking booking = searchBookingByID(bookingID, bookingService.getAllBookings());

            if (booking != null) {
                System.out.println(booking);
                found = true;
            } else {
                System.out.println("Booking not found.");
            }
        } else if (choice.equals("2")) {
            // Search by Customer Name
            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine();
            List<K2557703_Booking> bookings = searchBookingByName(customerName, bookingService.getAllBookings());

            if (!bookings.isEmpty()) {
                for (K2557703_Booking b : bookings) {
                    System.out.println(b);
                }
                found = true;
            } else {
                System.out.println("No bookings found for this customer.");
            }
        } else {
            System.out.println("Invalid choice.");
        }

        // If no bookings were found, notify the user
        if (!found) {
            System.out.println("You have no bookings yet.");
        }
    }

    // Search bookings by Booking ID (directly in the Display class)
    public static K2557703_Booking searchBookingByID(String id, List<K2557703_Booking> bookingList) {
        for (K2557703_Booking booking : bookingList) {
            if (booking.getBookingID().equalsIgnoreCase(id)) {
                return booking; // Return booking if found
            }
        }
        return null; // Return null if not found
    }

    // Search bookings by Customer Name (directly in the Display class)
    public static List<K2557703_Booking> searchBookingByName(String name, List<K2557703_Booking> bookingList) {
        List<K2557703_Booking> foundBookings = new ArrayList<>();
        for (K2557703_Booking booking : bookingList) {
            if (booking.getCustomer().getName().equalsIgnoreCase(name)) {
                foundBookings.add(booking); // Add booking to list if customer name matches
            }
        }
        return foundBookings; // Return the list of bookings for the customer
    }

    // View all invoices
    public static void viewAllInvoices(Scanner sc, K2557703_InvoiceService invoiceService) {
        List<K2557703_Invoice> invoices = invoiceService.getAllInvoices();

        if (invoices.isEmpty()) {
            System.out.println("No invoices have been generated yet.");
            return;
        }

        System.out.println("\n************* INVOICE LIST *************");
        System.out.printf("%-10s %-12s %-10s %-12s %-12s %-12s\n", "Inv#", "BookingID", "CustID", "CarID", "Final(LKR)", "Status");
        System.out.println("**********************************************************");

        for (K2557703_Invoice inv : invoices) {
            K2557703_Booking b = inv.booking;
            System.out.printf("%-10s %-12s %-10s %-12s %-12.0f %-12s\n",
                    inv.booking.getBookingID(), b.getBookingID(),
                    b.getCustomer().getCustomerID(), b.getVehicle().getCarID(),
                    inv.getFinalAmount(), b.getStatus());
        }

        System.out.println("**********************************************************");
    }

    // View bookings by rental date
    public static void viewMyBookingsByDate(Scanner sc, K2557703_Customer customer, K2557703_BookingService bookingService) {
        System.out.print("Enter rental date (YYYY-MM-DD): ");
        String dateInput = sc.nextLine();

        LocalDate date;
        try {
            date = LocalDate.parse(dateInput); // Parse the input string to LocalDate
        } catch (Exception e) {
            System.out.println("Invalid date format.");
            return;
        }

        List<K2557703_Booking> bookings = bookingService.viewBookingsByDate(date);

        System.out.println("\n***** My Bookings on " + date + " *****");

        boolean found = false;

        for (K2557703_Booking b : bookings) {
            if (b.getCustomer().getCustomerID().equals(customer.getCustomerID())) {
                System.out.println("Booking ID: " + b.getBookingID());
                System.out.println("Vehicle: " + b.getVehicle().getModel());
                System.out.println("Days: " + b.getNumberOfDays());
                System.out.println("KM: " + b.getTotalKilometers());
                System.out.println("Status: " + b.getStatus());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No bookings found on this date.");
        }

        System.out.println("---------------------------------");
    }
}
