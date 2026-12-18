
public class Seat {

    int seatNumber;
    String seatType;
    boolean isBooked;

    // Constructor
    Seat(int seatNumber, String seatType) {

        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.isBooked = false;
    }

    // Display seat details
    void displaySeat() {

        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Seat Type: " + seatType);

        if (isBooked) {
            System.out.println("Status: Booked");
        } else {
            System.out.println("Status: Available");
        }
    }
}
