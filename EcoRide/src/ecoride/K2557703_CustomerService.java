package ecoride;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class K2557703_CustomerService {

    // This list stores all the customer objects
    private List<K2557703_Customer> customerList;

    // Constructor
    public K2557703_CustomerService() {
        customerList = new ArrayList<>();
    }

    // Method to register a new customer 
    public void registerCustomer(K2557703_Customer customer) {
        customerList.add(customer); // adds the customer to the list
    }

    // Method to search for a customer by their Customer ID
    public K2557703_Customer searchCustomerByID(String id) {
        for (K2557703_Customer customer : customerList) {
            if (customer.getCustomerID().equalsIgnoreCase(id)) 
                return customer; // return the customer if ID matches
        }
        return null; // return null if no customer is found
    }

    // Method to search customers by their name 
    // Returns a list because more than one customer can have similar names
    public List<K2557703_Customer> searchCustomerByName(String name) {
        List<K2557703_Customer> found = new ArrayList<>();

        for (K2557703_Customer customer : customerList) {
            if (customer.getName().toLowerCase().contains(name.toLowerCase())) {
                found.add(customer); // add the customer to the found list
            }
        }

        return found; // return the list of matching customers
    }

    // Returns a copy of the customer list to avoid accidental modification
    public List<K2557703_Customer> getAllCustomers() {
        return new ArrayList<>(customerList); // returning a new ArrayList with all customers
    }
    
    // Method to display all customers 
    public void viewAllCustomers() {

        System.out.println("\n***** Customer List *****");

        // table header
        System.out.printf("%-10s %-20s %-15s %-25s\n",
                "ID", "Name", "Contact", "Email");

        System.out.println("**********************************************************************");

        // Loop through the customer list and print each customer's details
        for (K2557703_Customer customer : customerList) {
            System.out.printf("%-10s %-20s %-15s %-25s\n",
                    customer.getCustomerID(),         
                    customer.getName(),               
                    customer.getContactNumber(),       
                    customer.getEmail());               
        }

        System.out.println("**********************************************************************");
    }

    // Method to handle the new customer registration process
    public void newCustomerRegistration(Scanner sc) {

        System.out.println("\n***** New Customer Registration *****");

        // Taking customer details as input
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter NIC/Passport: ");
        String nic = sc.nextLine();

        // Generate a unique Customer ID
        String id = "CUST" + String.format("%03d", customerList.size() + 1);

        // Create a new customer object
        K2557703_Customer c = new K2557703_Customer(name, contact, email, address, nic, id);

        // Add the newly created customer to the list
        customerList.add(c);

        // Display the success message along with the generated Customer ID
        System.out.println("\n**************************************************");
        System.out.println("Registration Successful!");
        System.out.println("Your Customer ID is: " + id);
        System.out.println("Please login using your ID from the main menu.");
        System.out.println("**************************************************");
    }
}
