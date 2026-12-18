import java.util.ArrayList;

public class BookingService {

    // Customer ki seats book karne ke liye
    public void reserveSeats(Show show, ArrayList<Integer> seats)
            throws DuplicateSeatException {

        // Step 1: check karo ki user ne same seat do baar to nahi di
        for (int i = 0; i < seats.size(); i++) {
            for (int j = i + 1; j < seats.size(); j++) {
                if (seats.get(i).equals(seats.get(j))) {
                    throw new DuplicateSeatException(
                            "You entered the same seat more than once!");
                }
            }
        }

        // Ek show par ek time mein ek hi booking process chale
        synchronized (show) {

            // Step 2: check karo ki koi seat pehle se booked to nahi hai
            for (int i = 0; i < seats.size(); i++) {
                int seat = seats.get(i);

                if (show.bookedSeats.contains(seat)) {
                    throw new DuplicateSeatException(
                            "Seat " + seat + " is already booked for this show!");
                }
            }

            // Step 3: saari seats free hain, ab unhe book kar do
            for (int i = 0; i < seats.size(); i++) {
                show.bookedSeats.add(seats.get(i));
            }
        }
    }

    // Booking cancel hone par seats ko free karta hai
    public void releaseSeats(Show show, ArrayList<Integer> seats) {

        synchronized (show) {
            for (int i = 0; i < seats.size(); i++) {
                show.bookedSeats.remove(seats.get(i));
            }
        }
    }
}