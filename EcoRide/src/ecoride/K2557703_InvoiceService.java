package ecoride;

import java.util.ArrayList;
import java.util.List;

// This class is responsible for managing invoices (abstraction)
public class K2557703_InvoiceService {

    // list that stores all invoice objects
    private List<K2557703_Invoice> invoiceList;

    // constructor 
    public K2557703_InvoiceService() {
        invoiceList = new ArrayList<>();
    }

    // Ssearch invoice by booking id
    public K2557703_Invoice searchInvoiceByBookingID(String bookingID) {

        for (K2557703_Invoice invoice : invoiceList) {

            if (invoice != null &&
                invoice.booking != null &&
                invoice.booking.getBookingID().equalsIgnoreCase(bookingID)) {

                return invoice;   // invoice found
            }
        }

        return null; // not found
    }

    // generate invoice without duplicate
    public K2557703_Invoice generateInvoice(K2557703_Booking booking) {

        // Check if invoice already exists
        K2557703_Invoice existing = searchInvoiceByBookingID(booking.getBookingID());
        if (existing != null) {
            return existing;  // return existing invoice
        }

        // Create new invoice
        K2557703_Invoice invoice = new K2557703_Invoice(booking);

        // Add to list
        invoiceList.add(invoice);

        return invoice;
    }

    // get all invoices
    public List<K2557703_Invoice> getAllInvoices() {
        return new ArrayList<>(invoiceList);
    }
}
