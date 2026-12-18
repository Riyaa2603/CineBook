public class Ticket {

    int ticketId;
    Booking booking;

    // Constructor
    Ticket(int ticketId, Booking booking) {

        this.ticketId = ticketId;
        this.booking = booking;
    }

    // Display ticket details
    void displayTicket() {

        System.out.println("===== MOVIE TICKET =====");
        System.out.println("Ticket ID: " + ticketId);

        booking.displayBooking();

        System.out.println("========================");
    }
}