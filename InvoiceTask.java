import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

// A Runnable is a task that a Thread can run in the background.
// This task writes the invoice to a text file while the customer continues.
public class InvoiceTask implements Runnable {

    private final Booking booking;
    private final double discount;

    InvoiceTask(Booking booking, double discount) {
        this.booking = booking;
        this.discount = discount;
    }

    @Override
    public void run() {

        // Pretend invoice creation is slow (like a real PDF tool)
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();   // keep the interrupt flag
            System.out.println("Invoice task was interrupted for booking " + booking.bookingId);
            return;
        }

        File folder = new File("invoices");
        folder.mkdirs();
        File file = new File(folder, "invoice_" + booking.bookingId + ".txt");

        // try-with-resources closes the writer automatically
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("INVOICE FOR BOOKING " + booking.bookingId);
            writer.newLine();
            writer.write("Customer: " + booking.customer.name);
            writer.newLine();
            writer.write("Movie: " + booking.show.movie.movieName);
            writer.newLine();
            writer.write("Seats: " + booking.seatsAsText());
            writer.newLine();
            writer.write("Discount: Rs. " + discount);
            writer.newLine();
            writer.write("Final Amount: Rs. " + booking.totalAmount);
            writer.newLine();
            System.out.println("[Background] Invoice saved to " + file.getPath());
        } catch (IOException e) {
            System.out.println("[Background] Could not save invoice: " + e.getMessage());
        }
    }
}
