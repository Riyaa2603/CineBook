import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// DAO for bookings: the ONLY class that writes SQL for bookings.
public class BookingDao {

    // Save a booking and its seats in ONE transaction.
    // Either both are saved, or nothing is saved.
    public void save(Booking booking) throws SQLException {

        String insertBooking = "INSERT INTO bookings (booking_id, customer_id, show_id, tickets, amount) VALUES (?, ?, ?, ?, ?)";
        String insertSeat = "INSERT INTO booked_seats (show_id, seat_no, booking_id) VALUES (?, ?, ?)";

        Connection con = null;
        try {
            con = DatabaseConnection.getConnection();
            con.setAutoCommit(false);   // start transaction

            try (PreparedStatement ps = con.prepareStatement(insertBooking)) {
                ps.setInt(1, booking.bookingId);
                ps.setInt(2, booking.customer.getId());
                ps.setInt(3, booking.show.showId);
                ps.setInt(4, booking.numberOfTickets);
                ps.setDouble(5, booking.totalAmount);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = con.prepareStatement(insertSeat)) {
                for (int seat : booking.seatNumbers) {
                    ps.setInt(1, booking.show.showId);
                    ps.setInt(2, seat);
                    ps.setInt(3, booking.bookingId);
                    ps.executeUpdate();
                }
            }

            con.commit();   // both steps succeeded, save them

        } catch (SQLException e) {
            System.out.println("SQL State: " + e.getSQLState() + ", Error Code: " + e.getErrorCode());
            if (con != null) {
                con.rollback();   // undo everything if any step failed
            }
            throw e;
        } finally {
            if (con != null) {
                con.close();
            }
        }
    }

    // Delete a booking and its seats in ONE transaction
    public void delete(int bookingId) throws SQLException {

        Connection con = null;
        try {
            con = DatabaseConnection.getConnection();
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement("DELETE FROM booked_seats WHERE booking_id = ?")) {
                ps.setInt(1, bookingId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = con.prepareStatement("DELETE FROM bookings WHERE booking_id = ?")) {
                ps.setInt(1, bookingId);
                ps.executeUpdate();
            }

            con.commit();

        } catch (SQLException e) {
            if (con != null) {
                con.rollback();
            }
            throw e;
        } finally {
            if (con != null) {
                con.close();
            }
        }
    }

    // Load all bookings (and their seats) from MySQL and rebuild Booking objects
    public ArrayList<Booking> loadAll(Repository<Customer> customers, ArrayList<Show> shows) throws SQLException {

        ArrayList<Booking> bookings = new ArrayList<>();
        String sql = "SELECT booking_id, customer_id, show_id, amount FROM bookings ORDER BY booking_id";
        String seatSql = "SELECT seat_no FROM booked_seats WHERE booking_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int bookingId = rs.getInt("booking_id");
                Customer customer = customers.findById(rs.getInt("customer_id"));
                Show show = findShow(shows, rs.getInt("show_id"));
                double amount = rs.getDouble("amount");

                if (customer == null || show == null) {
                    continue;   // skip a row whose customer or show is unknown
                }

                ArrayList<Integer> seats = new ArrayList<>();
                try (PreparedStatement seatPs = con.prepareStatement(seatSql)) {
                    seatPs.setInt(1, bookingId);
                    try (ResultSet seatRs = seatPs.executeQuery()) {
                        while (seatRs.next()) {
                            seats.add(seatRs.getInt("seat_no"));
                        }
                    }
                }

                show.bookedSeats.addAll(seats);   // mark seats as taken again
                bookings.add(new Booking(bookingId, customer, show, seats, amount));
            }
        }
        return bookings;
    }

    // Find a show in the list by its ID
    private Show findShow(ArrayList<Show> shows, int showId) {
        for (Show s : shows) {
            if (s.showId == showId) {
                return s;
            }
        }
        return null;
    }
}