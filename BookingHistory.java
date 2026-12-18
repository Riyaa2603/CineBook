public class BookingHistory {

    // Booking history latest booking se oldest booking tak dikhata hai
    void displayHistory(BookingManager manager) {
        System.out.println("===== BOOKING HISTORY (newest first) =====");
        manager.displayNewestFirst();
    }
}