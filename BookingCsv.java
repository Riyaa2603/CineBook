
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BookingCsv {

    public static void export(ArrayList<Booking> bookings, String fileName)
            throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

        writer.write("BookingID,Customer,Movie,Tickets,Amount,Seats");
        writer.newLine();

        for (Booking b : bookings) {

            String line = b.bookingId + ","
                    + b.customer.name + ","
                    + b.show.movie.movieName + ","
                    + b.numberOfTickets + ","
                    + b.totalAmount + ","
                    + b.seatsAsText();

            writer.write(line);
            writer.newLine();
        }

        writer.close();
    }
}
