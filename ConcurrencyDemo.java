import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// Demo for ExecutorService + synchronization.
// 10 customers try to book 5 seats at the same time (using a thread pool).
// Expected result: exactly 5 succeed, 5 fail, and 5 seats are booked. No seat is booked twice.
public class ConcurrencyDemo {

    // Runs the demo and returns how many bookings succeeded
    public static int run() throws InterruptedException {

        // A separate demo show, so real data is not touched
        Movie demoMovie = new Movie(0, "Demo Movie", "Demo", 0, 0);
        Screen demoScreen = new Screen(9, 5, "Demo");
        Show demoShow = new Show(999, demoMovie, demoScreen, "Demo");

        BookingService service = new BookingService();
        ResultCounter counter = new ResultCounter();

        // Thread pool with 4 worker threads
        ExecutorService pool = Executors.newFixedThreadPool(4);

        for (int i = 1; i <= 10; i++) {
            final int customerNo = i;
            final int seat = (i - 1) % 5 + 1;   // seats 1,2,3,4,5,1,2,3,4,5

            pool.submit(() -> {
                try {
                    ArrayList<Integer> seats = new ArrayList<>();
                    seats.add(seat);
                    service.reserveSeats(demoShow, seats);
                    counter.addSuccess();
                    System.out.println("Customer " + customerNo + " booked seat " + seat);
                } catch (DuplicateSeatException e) {
                    counter.addFailure();
                    System.out.println("Customer " + customerNo + " failed: " + e.getMessage());
                }
            });
        }

        // Stop accepting new tasks, then wait until all are finished
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Successful bookings: " + counter.successes + " (expected 5)");
        System.out.println("Failed bookings: " + counter.failures + " (expected 5)");
        System.out.println("Seats booked: " + demoShow.bookedSeats.size() + " (expected 5)");
        return counter.successes;
    }

    // Counts results. synchronized methods keep the counts correct.
    static class ResultCounter {

        int successes = 0;
        int failures = 0;

        synchronized void addSuccess() {
            successes++;
        }

        synchronized void addFailure() {
            failures++;
        }
    }
}
