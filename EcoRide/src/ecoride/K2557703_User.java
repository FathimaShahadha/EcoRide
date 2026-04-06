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

public class K2557703_User {

    // these are the basic details every user will have
    // keeping them private because of encapsulation (so other classes can't change them directly)
    private String name;
    private String contactNumber;
    private String email;
    private String address;

    // empty constructor ... this lets create a User without giving details immediately
    public K2557703_User() {}

    // constructor with parameters ... this helps to quickly make a User with all details at once
    public K2557703_User(String name, String contactNumber, String email, String address) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.address = address;
    }

    // getters and setters (encapsulation)
    
    public String getName() { 
        return name; 
    }

    public void setName(String name) { 
        this.name = name; 
    }

    public String getContactNumber() { 
        return contactNumber; 
    }

    public void setContactNumber(String contactNumber) { 
        this.contactNumber = contactNumber; 
    }

    public String getEmail() { 
        return email; 
    }

    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getAddress() { 
        return address; 
    }

    public void setAddress(String address) { 
        this.address = address; 
    }

    // this method prints the basic information of the user
    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Contact: " + contactNumber);
        System.out.println("Email: " + email);
        System.out.println("Address: " + address);
    }

    // toString helps to quickly show the user in a simple text format
     @Override
    public String toString() {
        return name + " (" + contactNumber + ")";
    }
}


