
import java.util.ArrayList;

public class SeatManager {

    // Display all seats
    void displaySeats(ArrayList<Seat> seats) {

        for (Seat s : seats) {

            s.displaySeat();
        }
    }
}
