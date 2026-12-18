
import java.util.ArrayList;

public class MovieSearch {

    // Search movie by name
    void searchMovie(ArrayList<Movie> movies, String name) {

        boolean found = false;

        for (Movie m : movies) {

            if (m.movieName.equalsIgnoreCase(name)) {

                System.out.println("Movie Found!");
                m.displayMovie();

                found = true;
            }
        }

        if (!found) {
            System.out.println("Movie not found!");
        }
    }
}
// Movie → user-defined class datatype
// ArrayList is designed to store only Movie objects.
