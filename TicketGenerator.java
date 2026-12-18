public class TicketGenerator {

    int nextTicketId = 501;

    // Generate a new ticket
    Ticket generateTicket(Booking booking) {

        Ticket ticket = new Ticket(nextTicketId, booking);

        nextTicketId++;

        System.out.println("Ticket generated successfully!");

        return ticket;
    }
}