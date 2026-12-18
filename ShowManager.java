
import java.util.ArrayList;

public class ShowManager {

    // Display all shows
    void displayAllShows(ArrayList<Show> shows) {

        for (Show s : shows) {

            s.displayShow();
            System.out.println("--------------------");
        }
    }
}
