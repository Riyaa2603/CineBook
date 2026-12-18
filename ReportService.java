import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

// All reports use the Stream API and lambdas.
public class ReportService {

    // count(): number of bookings
    public static long countBookings(ArrayList<Booking> bookings) {
        return bookings.stream().count();
    }

    // map() + reduce(): add up all booking amounts
    public static double totalRevenue(ArrayList<Booking> bookings) {
        return bookings.stream()
                .map(b -> b.totalAmount)
                .reduce(0.0, Double::sum);
    }

    // groupingBy() + counting(): number of bookings per movie, then pick the biggest
    public static String mostBookedMovie(ArrayList<Booking> bookings) {
        Map<String, Long> counts = bookings.stream()
                .collect(Collectors.groupingBy(b -> b.show.movie.movieName, Collectors.counting()));

        return counts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No bookings yet");
    }

    // filter(): shows that still have free seats
    public static ArrayList<Show> availableShows(ArrayList<Show> shows) {
        return shows.stream()
                .filter(s -> s.availableSeats() > 0)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // distinct(): genres with no repeats
    public static ArrayList<String> distinctGenres(ArrayList<Movie> movies) {
        return movies.stream()
                .map(m -> m.genre)
                .distinct()
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // partitioningBy(): split bookings into "big" (>= limit) and "small"
    public static Map<Boolean, List<Booking>> splitByAmount(ArrayList<Booking> bookings, double limit) {
        return bookings.stream()
                .collect(Collectors.partitioningBy(b -> b.totalAmount >= limit));
    }

    // max() with a Comparator: the highest rated movie
    public static Optional<Movie> highestRatedMovie(ArrayList<Movie> movies) {
        return movies.stream()
                .max(Comparator.comparingDouble((Movie m) -> m.rating));
    }

    // PriorityQueue: top N movies, highest rating first
    public static ArrayList<Movie> topMovies(ArrayList<Movie> movies, int n) {
        PriorityQueue<Movie> queue = new PriorityQueue<>(Comparator.comparingDouble((Movie m) -> -m.rating));
        queue.addAll(movies);

        ArrayList<Movie> top = new ArrayList<>();
        while (top.size() < n && !queue.isEmpty()) {
            top.add(queue.poll());
        }
        return top;
    }

    // TreeSet: genres in sorted order, no repeats
    public static TreeSet<String> sortedGenres(ArrayList<Movie> movies) {
        return movies.stream()
                .map(m -> m.genre)
                .collect(Collectors.toCollection(TreeSet::new));
    }

    // toSet(): unique genres (order not guaranteed)
    public static Set<String> uniqueGenres(ArrayList<Movie> movies) {
        return movies.stream().map(m -> m.genre).collect(Collectors.toSet());
    }

    // joining(): all titles as one sorted text
    public static String titlesJoined(ArrayList<Movie> movies) {
        return movies.stream()
                .map(m -> m.movieName)
                .sorted()
                .collect(Collectors.joining(", "));
    }

    // summarizingDouble(): count, average, min and max of ratings
    public static DoubleSummaryStatistics ratingStats(ArrayList<Movie> movies) {
        return movies.stream().collect(Collectors.summarizingDouble(m -> m.rating));
    }

    // skip() and limit(): page of movies
    public static List<Movie> page(ArrayList<Movie> movies, int skip, int limit) {
        return movies.stream()
                .skip(skip)
                .limit(limit)
                .collect(Collectors.toList());
    }

    // anyMatch(): is any show completely full?
    public static boolean anyFullShow(ArrayList<Show> shows) {
        return shows.stream().anyMatch(s -> s.availableSeats() == 0);
    }

    // findFirst(): first movie within a price limit
    public static Optional<Movie> firstWithinPrice(ArrayList<Movie> movies, double maxPrice) {
        return movies.stream()
                .filter(m -> m.price <= maxPrice)
                .findFirst();
    }

    // min(): cheapest ticket price
    public static Optional<Double> cheapestPrice(ArrayList<Movie> movies) {
        return movies.stream()
                .map(m -> m.price)
                .min(Comparator.naturalOrder());
    }
}
