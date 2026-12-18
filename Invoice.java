public class Invoice {

    int invoiceId;
    Booking booking;
    double discount;

    // Constructor
    Invoice(int invoiceId, Booking booking, double discount) {

        this.invoiceId = invoiceId;
        this.booking = booking;
        this.discount = discount;
    }

    // The booking already stores the amount paid (after discount)
    double calculateFinalAmount() {

        return booking.totalAmount;
    }

    // Display invoice
    void displayInvoice() {

        System.out.println("===== INVOICE =====");
        System.out.println("Invoice ID: " + invoiceId);
        System.out.println("Customer: " + booking.customer.name);
        System.out.println("Movie: " + booking.show.movie.movieName);
        System.out.println("Original Amount: Rs. " + (booking.totalAmount + discount));
        System.out.println("Discount: Rs. " + discount);
        System.out.println("Final Amount: Rs. " + calculateFinalAmount());
        System.out.println("===================");
    }
}
