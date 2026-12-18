import java.util.ArrayList;

public class Booking implements Identifiable {

    int bookingId;
    Customer customer;
    Show show;
    ArrayList<Integer> seatNumbers;
    int numberOfTickets;
    double totalAmount;

    // Constructor: booking ki saari details receive karta hai
    Booking(int bookingId, Customer customer, Show show,
            ArrayList<Integer> seatNumbers, double totalAmount) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.seatNumbers = seatNumbers;

        // Jitni seats, utne hi tickets
        this.numberOfTickets = seatNumbers.size();
        this.totalAmount = totalAmount;
    }

    // Identifiable interface ka method
    @Override
    public int getId() {
        return bookingId;
    }

    // Seats ko 3-4-5 jaise text mein convert karta hai
    String seatsAsText() {
        String result = "";

        for (int i = 0; i < seatNumbers.size(); i++) {
            result = result + seatNumbers.get(i);

            if (i < seatNumbers.size() - 1) {
                result = result + "-";
            }
        }

        return result;
    }

    // Booking ki details print karta hai
    void displayBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer.name);
        System.out.println("Movie: " + show.movie.movieName);
        System.out.println("Seats: " + seatsAsText());
        System.out.println("Number of Tickets: " + numberOfTickets);
        System.out.println("Total Amount: Rs. " + totalAmount);
    }
}