import java.util.HashSet;
import java.util.Set;

public class Show {

    int showId;
    Movie movie;
    Screen screen;
    String showTime;

    // Seat numbers already booked for this show.
    // HashSet = no duplicate seats are ever stored.
    Set<Integer> bookedSeats = new HashSet<>();

    // Constructor
    Show(int showId, Movie movie, Screen screen, String showTime) {

        this.showId = showId;
        this.movie = movie;
        this.screen = screen;
        this.showTime = showTime;
    }

    // Seats still free for this show
    int availableSeats() {
        return screen.totalSeats - bookedSeats.size();
    }

    // Display show details
    void displayShow() {

        System.out.println("Show ID: " + showId);
        System.out.println("Movie: " + movie.movieName);
        System.out.println("Screen: " + screen.screenNumber);
        System.out.println("Show Time: " + showTime);
        System.out.println("Available Seats: " + availableSeats());
    }
}
