package ecoride;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EcoRide {

    public static void main(String[] args) {
        
        // Creating Scanner object to get user input
        Scanner sc = new Scanner(System.in);
        
        // Creating objects for services
        K2557703_CustomerService customerService = new K2557703_CustomerService();
        K2557703_VehicleService vehicleService = new K2557703_VehicleService();
        K2557703_BookingService bookingService = new K2557703_BookingService();
        K2557703_InvoiceService invoiceService = new K2557703_InvoiceService();

        // Loading sample data into the system
        K2557703_Database.loadSampleVehicles(vehicleService);
        K2557703_Database.loadSampleCustomers(customerService);

        boolean running = true;
        // Main menu 
        while (running) {

            System.out.println("\n************************************");
            System.out.println("      Welcome to EcoRide System       ");
            System.out.println("************************************");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. New Customer? Register Here");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                // Admin login option
                case "1":
                    adminLogin(sc, vehicleService, customerService, bookingService, invoiceService);
                    break;

                // Customer login option
                case "2":
                    customerLogin(sc, customerService, vehicleService, bookingService, invoiceService);
                    break;

                // Customer registration option
                case "3":
                    customerService.newCustomerRegistration(sc);
                    break;

                // Exit the system
                case "4":
                    running = false;
                    break;

                // Handle invalid input
                default:
                    System.out.println("Invalid option.");
            }

        }

        System.out.println("Thank you for using EcoRide!");
        sc.close();
    }

    // Admin login 
    public static void adminLogin(Scanner sc,
                              K2557703_VehicleService vehicleService,
                              K2557703_CustomerService customerService,
                              K2557703_BookingService bookingService,
                              K2557703_InvoiceService invoiceService) {

            // Admin password check
            System.out.print("Enter Admin Password: ");
            String adminPass = sc.nextLine();

            // If password is correct, go to admin menu
            if (adminPass.equals("sha12")) {
                adminMenu(sc, vehicleService, customerService, bookingService, invoiceService);
            } else {
                // If password is incorrect, show error
                System.out.println("*******************");
                System.out.println("Incorrect password.");
                System.out.println("*******************");
            }
        }
    
    // Customer login
    public static void customerLogin(Scanner sc,K2557703_CustomerService customerService, K2557703_VehicleService vehicleService, 
            K2557703_BookingService bookingService, K2557703_InvoiceService invoiceService) {

        // Get customer ID from user
        System.out.print("Enter your Customer ID: ");
        String cid = sc.nextLine(); 

        // Check if the customer exists using the ID
        K2557703_Customer loggedCustomer = customerService.searchCustomerByID(cid);

        if (loggedCustomer != null) {
            // If customer found proceed to customer menu
            System.out.println("Welcome, " + loggedCustomer.getName());
            customerMenu(sc, loggedCustomer, vehicleService, bookingService, invoiceService);
        } else {
            // If customer is not found, show error
            System.out.println("**********************");
            System.out.println("   Customer not found ");
            System.out.println("**********************");
        }
    }
    
    // Admin menu 
    public static void adminMenu(Scanner sc,
                                 K2557703_VehicleService vehicleService,
                                 K2557703_CustomerService customerService,
                                 K2557703_BookingService bookingService,
                                 K2557703_InvoiceService invoiceService) {

        boolean adminRunning = true;

        // Admin menu loop
        while (adminRunning) {
            System.out.println("\n***** Admin Menu *****");
            System.out.println("1. View all vehicles");
            System.out.println("2. Add vehicle");
            System.out.println("3. Remove vehicle");
            System.out.println("4. Change vehicle availability");
            System.out.println("5. View all customers");
            System.out.println("6. Complete a booking");
            System.out.println("7  View all bookings");
            System.out.println("8. View all invoices");
            System.out.println("9. View pending booking queue");   
            System.out.println("10.View cancelled booking stack");  
            System.out.println("11.Logout");
            System.out.print("Choose: ");

            String ch = sc.nextLine();

            // Handle different options in admin menu
            switch (ch) {

                case "1":
                    vehicleService.viewAllVehicles();
                    break;
                case "2":
                    vehicleService.addVehicle(sc);
                    break;
                case "3":
                    vehicleService.removeVehicle(sc);
                    break;
                case "4":
                    vehicleService.changeAvailability(sc);
                    break;
                case "5":
                    customerService.viewAllCustomers();
                    break;                
                case "6":
                    K2557703_Display.completeBooking(sc, bookingService);
                    break;
                case "7":
                    bookingService.viewAllBookings();
                    break;
                case "8":
                    K2557703_Display.viewAllInvoices(sc, invoiceService);
                    break;
                case "9":
                    bookingService.viewPendingQueue();
                    break;
                case "10":
                    bookingService.viewCancelledStack();
                    break;
                case "11":
                    adminRunning = false;
                    break;

                default:
                    // Handle invalid input in the admin menu
                    System.out.println("Invalid option.");
            }
        }
    }

    // Customer menu 
    public static void customerMenu(Scanner sc,K2557703_Customer customer, K2557703_VehicleService vehicleService,
            K2557703_BookingService bookingService, K2557703_InvoiceService invoiceService) {

        boolean userRunning = true;

        // Customer menu loop
        while (userRunning) {
            System.out.println("\n***** Customer Menu *****");
            System.out.println("1. View available vehicles");
            System.out.println("2. Create booking");
            System.out.println("3. Cancel my booking");
            System.out.println("5. Generate invoice");
            System.out.println("6. View my bookings by rental date");
            System.out.println("7. View all my bookings");
            System.out.println("8. View my invoices");
            System.out.println("9. Logout");
            System.out.print("Choose: ");

            String ch = sc.nextLine();

            // Handle customer menu 
            switch (ch) {

                case "1":
                    K2557703_Display.viewAvailableVehicles(vehicleService);
                    break;

                case "2":
                    K2557703_Display.createBooking(sc, customer, vehicleService, bookingService);
                    break;

                case "3":
                    K2557703_Display.cancelBooking(sc, bookingService);
                    break;

                case "5":
                    K2557703_Display.generateInvoice(sc, bookingService, invoiceService);
                    break;

                case "6":
                    K2557703_Display.viewMyBookingsByDate(sc, customer, bookingService);
                    break;

                case "7":
                    K2557703_Display.viewMyBookings(customer, bookingService);
                    break;

                case "8":
                    K2557703_Display.viewMyInvoices(customer, invoiceService);
                    break;

                case "9":
                    userRunning = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
