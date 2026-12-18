
public class Screen {

    int screenNumber;
    int totalSeats;
    String screenType;

    // Constructor
    Screen(int screenNumber, int totalSeats, String screenType) {

        this.screenNumber = screenNumber;
        this.totalSeats = totalSeats;
        this.screenType = screenType;
    }

    // Display screen details
    void displayScreen() {

        System.out.println("Screen Number: " + screenNumber);
        System.out.println("Total Seats: " + totalSeats);
        System.out.println("Screen Type: " + screenType);
    }
}
