import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// Functional interfaces: Predicate (test), Function (transform), Consumer (use), Supplier (create).
public class LambdaLessons {

    // Predicate: is this movie rated 8.0 or more?
    static final Predicate<Movie> HIGH_RATED = m -> m.rating >= 8.0;

    // Function: turn a movie into a text label
    static final Function<Movie, String> LABEL = m -> m.movieName + " (" + m.rating + ")";

    // Supplier: produce a value when asked
    static final Supplier<String> DEFAULT_TITLE = () -> "Coming soon";

    // Returns labels for highly rated movies
    static ArrayList<String> highRatedLabels(ArrayList<Movie> movies) {

        ArrayList<String> labels = new ArrayList<>();
        for (Movie m : movies) {
            if (HIGH_RATED.test(m)) {
                labels.add(LABEL.apply(m));
            }
        }
        return labels;
    }

    // Prints the labels. Consumer + method reference (System.out::println).
    static void printLabels(ArrayList<String> labels) {
        Consumer<String> printer = System.out::println;
        for (String label : labels) {
            printer.accept(label);
        }
        System.out.println(DEFAULT_TITLE.get());
    }
}
