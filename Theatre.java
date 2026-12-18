
public class Theatre {

    String theatreName;
    String location;
    int numberOfScreens;

    // Constructor
    Theatre(String theatreName, String location, int numberOfScreens) {

        this.theatreName = theatreName;
        this.location = location;
        this.numberOfScreens = numberOfScreens;
    }

    // Display theatre details
    void displayTheatre() {

        System.out.println("Theatre: " + theatreName);
        System.out.println("Location: " + location);
        System.out.println("Number of Screens: " + numberOfScreens);
    }
}
