// Comparable: gives the movie a "natural" order (by name). Used by Collections.sort(list).
public class Movie implements Identifiable, Comparable<Movie> {

    int movieId;
    String movieName;
    String genre;
    double price;
    double rating;

    // Constructor
    Movie(int movieId, String movieName, String genre, double price, double rating) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.genre = genre;
        this.price = price;
        this.rating = rating;
    }

    // Required by the Identifiable interface
    @Override
    public int getId() {
        return movieId;
    }

    // Required by the Comparable interface
    @Override
    public int compareTo(Movie other) {
        return this.movieName.compareTo(other.movieName);
    }

    void displayMovie() {
        System.out.println("Movie ID: " + movieId);
        System.out.println("Movie: " + movieName);
        System.out.println("Genre: " + genre);
        System.out.println("Ticket Price: Rs. " + price);
        System.out.println("Rating: " + rating);
        System.out.println("----------------------------- ");
    }

    // Printed name when a Movie is shown inside a list
    @Override
    public String toString() {
        return movieName;
    }
}
