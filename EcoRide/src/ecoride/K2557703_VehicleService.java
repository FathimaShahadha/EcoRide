package ecoride;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// This class manages all the vehicles in the system, handling vehicle operations and their rental packages.
public class K2557703_VehicleService {

    // List that stores all vehicle objects
    private List<K2557703_Vehicle> vehicleList;

    // Rental packages for different vehicle categories
    private K2557703_RentalPackage compact;
    private K2557703_RentalPackage hybrid;
    private K2557703_RentalPackage electric;
    private K2557703_RentalPackage luxury;

    // Constructor initializes the vehicle list and rental packages
    public K2557703_VehicleService() {

        vehicleList = new ArrayList<>();

        // Default rental packages for each vehicle category
        compact = new K2557703_RentalPackage("Compact Petrol Car", 5000, 100, 50, 10);
        hybrid = new K2557703_RentalPackage("Hybrid Car", 7500, 150, 60, 12);
        electric = new K2557703_RentalPackage("Electric Car", 10000, 200, 40, 8);
        luxury = new K2557703_RentalPackage("Luxury SUV", 15000, 250, 75, 15);
    }

    // This method returns the rental package based on the category of the vehicle
    public K2557703_RentalPackage getPackageByCategory(String category) {

        if (category.equalsIgnoreCase("Compact Petrol")) {
            return compact;
        } else if (category.equalsIgnoreCase("Hybrid")) {
            return hybrid;
        } else if (category.equalsIgnoreCase("Electric")) {
            return electric;
        } else if (category.equalsIgnoreCase("Luxury SUV")) {
            return luxury;
        }

        return null;
    }

    // Adds a new vehicle to the list, but only if no duplicate Car ID exists
    public boolean addVehicle(K2557703_Vehicle vehicle) {

        for (K2557703_Vehicle existing : vehicleList) {
            if (existing.getCarID().equalsIgnoreCase(vehicle.getCarID())) {
                System.out.println("Error: A vehicle with this Car ID already exists!");
                return false;
            }
        }

        // Add the new vehicle to the list
        vehicleList.add(vehicle);
        return true;
    }

    // Removes a vehicle from the list by Car ID
    public void removeVehicle(String carID) {
        vehicleList.removeIf(vehicle -> vehicle.getCarID().equalsIgnoreCase(carID));
    }

    // Finds and returns a vehicle by its Car ID
    public K2557703_Vehicle searchVehicleByID(String carID) {
        for (K2557703_Vehicle vehicle : vehicleList) {
            if (vehicle.getCarID().equalsIgnoreCase(carID)) {
                return vehicle; // Vehicle found
            }
        }
        return null; // Vehicle not found
    }

    // Returns a list of all vehicles
    public List<K2557703_Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicleList);
    }

    // Changes the availability status of a vehicle (e.g., Available, Reserved, Under Maintenance)
    public void changeAvailability(String carID, String status) {
        K2557703_Vehicle vehicle = searchVehicleByID(carID);
        if (vehicle != null) {
            vehicle.setAvailabilityStatus(status);
        }
    }

    // Finds and returns all available vehicles by category (e.g., Compact, Hybrid)
    public List<K2557703_Vehicle> findAvailableByCategory(String category) {
        List<K2557703_Vehicle> found = new ArrayList<>();

        for (K2557703_Vehicle vehicle : vehicleList) {
            if (vehicle.getCategory().equalsIgnoreCase(category) &&
                vehicle.getAvailabilityStatus().equalsIgnoreCase("Available")) {
                found.add(vehicle);
            }
        }

        return found;
    }

    // Handles adding a new vehicle using user input (via Scanner)
    public void addVehicle(Scanner sc) {

        System.out.println("\n***** Add New Vehicle *****");

        System.out.print("Enter Car ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Model: ");
        String model = sc.nextLine();

        System.out.println("Select Category:");
        System.out.println("1. Compact Petrol");
        System.out.println("2. Hybrid");
        System.out.println("3. Electric");
        System.out.println("4. Luxury SUV");
        System.out.print("Choose: ");
        String option = sc.nextLine();

        String category = "";

        // Assign the appropriate category based on user input
        if (option.equals("1")) category = "Compact Petrol";
        else if (option.equals("2")) category = "Hybrid";
        else if (option.equals("3")) category = "Electric";
        else if (option.equals("4")) category = "Luxury SUV";
        else {
            System.out.println("Invalid option! Vehicle not added.");
            return;
        }

        // Get the corresponding rental package for the chosen category
        K2557703_RentalPackage rentalPackage  = getPackageByCategory(category);

        // Create a new vehicle object with the user input
        K2557703_Vehicle newVehicle = new K2557703_Vehicle(id, model, category, rentalPackage );

        // Attempt to add the new vehicle
        boolean added = addVehicle(newVehicle);

        if (!added) {
            System.out.println("A vehicle with the same ID already exists!");
            return;
        }

        System.out.println("******************************");
        System.out.println("Vehicle added successfully!");
        System.out.println("******************************");
    }

    // Displays a list of all vehicles in a clean, readable format
    public void viewAllVehicles() {

        System.out.println("\n************* All Vehicles *************");

        // Table heading
        System.out.printf("%-10s %-20s %-15s %-15s\n",
                "Car ID", "Model", "Category", "Status");

        System.out.println("***********************************************");

        // Print all vehicles
        for (K2557703_Vehicle v : vehicleList) {
            System.out.printf("%-10s %-20s %-15s %-15s\n",
                    v.getCarID(),
                    v.getModel(),
                    v.getCategory(),
                    v.getAvailabilityStatus());  // Showing status (Reserved/Available)
        }

        System.out.println("***********************************************");
    }

    // Handles the removal of a vehicle using user input (via Scanner)
    public void removeVehicle(Scanner sc) {

        System.out.println("\n***** Remove Vehicle *****");

        System.out.print("Enter Car ID to remove: ");
        String removeID = sc.nextLine();

        // Check if the vehicle exists
        K2557703_Vehicle vehicle = searchVehicleByID(removeID);

        if (vehicle == null) {
            System.out.println("*******************************");
            System.out.println("Error: Vehicle ID not found!");
            System.out.println("*******************************");
            return;
        }

        // Remove the vehicle
        removeVehicle(removeID);

        System.out.println("*******************************");
        System.out.println("Vehicle removed successfully!");
        System.out.println("*******************************");
    }

    // Handles changing vehicle availability from the Admin menu using user input (via Scanner)
    public void changeAvailability(Scanner sc) {

        System.out.println("\n***** Change Vehicle Availability *****");

        // Ask for Car ID
        System.out.print("Enter Car ID: ");
        String carID = sc.nextLine();

        // Check if vehicle exists
        K2557703_Vehicle vehicle = searchVehicleByID(carID);

        if (vehicle == null) {
            System.out.println("******************************");
            System.out.println("Error: Vehicle ID not found!");
            System.out.println("******************************");
            return;
        }

        // Show availability status options
        System.out.println("Select New Availability Status:");
        System.out.println("1. Available");
        System.out.println("2. Reserved");
        System.out.println("3. Under Maintenance");
        System.out.print("Choose: ");
        String st = sc.nextLine();

        String newStatus = "";

        if (st.equals("1")) newStatus = "Available";
        else if (st.equals("2")) newStatus = "Reserved";
        else if (st.equals("3")) newStatus = "Under Maintenance";
        else {
            System.out.println("******************************");
            System.out.println("Invalid option! Status not changed.");
            System.out.println("******************************");
            return;
        }

        // Change the vehicle's availability status
        changeAvailability(carID, newStatus);

        System.out.println("******************************");
        System.out.println("Vehicle status updated successfully!");
        System.out.println("******************************");
    }
}
