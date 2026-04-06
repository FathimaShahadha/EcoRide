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

public class K2557703_Database {

    // this method loads all the sample vehicles
    public static void loadSampleVehicles(K2557703_VehicleService vehicleService) {

        vehicleService.addVehicle(
                new K2557703_Vehicle("V001", "Toyota Aqua", "Compact Petrol",
                        vehicleService.getPackageByCategory("Compact Petrol"))
        );

        vehicleService.addVehicle(
                new K2557703_Vehicle("V002", "Nissan Leaf", "Electric",
                        vehicleService.getPackageByCategory("Electric"))
        );

        vehicleService.addVehicle(
                new K2557703_Vehicle("V003", "Toyota Prius", "Hybrid",
                        vehicleService.getPackageByCategory("Hybrid"))
        );

        vehicleService.addVehicle(
                new K2557703_Vehicle("V004", "BMW X5", "Luxury SUV",
                        vehicleService.getPackageByCategory("Luxury SUV"))
        );
    }

    // this method loads sample customers
    public static void loadSampleCustomers(K2557703_CustomerService customerService) {

        customerService.registerCustomer(
                new K2557703_Customer(
                        "Fathima Shahadha",
                        "0771234567",
                        "fathima@example.com",
                        "Batticaloa",
                        "991234567V",
                        "CUST001")
                
        );
    }

}
