
public class Genre {

    String genreName;
    String description;

    // Constructor
    Genre(String genreName, String description) {

        this.genreName = genreName;
        this.description = description;
    }

    // Display genre details
    void displayGenre() {

        System.out.println("Genre: " + genreName);
        System.out.println("Description: " + description);
    }
}
