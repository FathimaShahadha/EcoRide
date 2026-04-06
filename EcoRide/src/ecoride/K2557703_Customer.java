package ecoride;

import ecoride.K2557703_User; // Inherit from User class


// Customer class extends User to inherit common user attributes like name, contact, email, and address.
public class K2557703_Customer extends K2557703_User {

    // Fields specific to a customer
    private String nicOrPassport;  // Customer's NIC or Passport number
    private String customerID;     // Unique ID for the customer

    // Empty constructor (uses the parent class constructor)
    public K2557703_Customer() { 
        super(); // calling the User class's empty constructor
    }

    // Constructor with parameters to initialize all customer details at once
    public K2557703_Customer(String name, String contactNumber, String email, String address,
                             String nicOrPassport, String customerID) {

        // calling the parent (User) constructor to set the common fields like name, contact, email, and address
        super(name, contactNumber, email, address);

        // setting the customer-specific fields
        this.nicOrPassport = nicOrPassport;
        this.customerID = customerID;
    }

    // Getters and setters for the customer-specific fields (encapsulation)
    public String getNicOrPassport() { 
        return nicOrPassport; 
    }

    public void setNicOrPassport(String nicOrPassport) { 
        this.nicOrPassport = nicOrPassport; 
    }

    public String getCustomerID() { 
        return customerID; 
    }

    public void setCustomerID(String customerID) { 
        this.customerID = customerID; 
    }

    // Override the printInfo method to include customer-specific information
    @Override
    public void printInfo() {
        // Call the parent class's printInfo method to display common user details
        super.printInfo();

        // Then print the customer-specific details
        System.out.println("NIC/Passport: " + nicOrPassport);
        System.out.println("Customer ID: " + customerID);
    }

    // Override toString method to display a simplified customer information
    @Override
    public String toString() {
        // Format customer information as a simple string for displaying
        return customerID + " - " + getName();
    }
}



