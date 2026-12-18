import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Invoice threads started during bookings (we wait for them before exit)
    static ArrayList<Thread> invoiceThreads = new ArrayList<>();

    public static void main(String[] args) {

        // Movies (IDs 1 to 4)
        Repository<Movie> movieRepo = new Repository<>();
        movieRepo.add(new Movie(1, "Inception", "Sci-Fi", 250, 8.8));
        movieRepo.add(new Movie(2, "Interstellar", "Sci-Fi", 300, 8.7));
        movieRepo.add(new Movie(3, "Avengers", "Action", 200, 8.0));
        movieRepo.add(new Movie(4, "Frozen", "Animation", 180, 7.5));

        // Customers. HashSet keeps every email once, so duplicates are caught.
        Repository<Customer> customerRepo = new Repository<>();
        CustomerDao customerDao = new CustomerDao();
        Set<String> emails = new HashSet<>();

        try {
            for (Customer saved : customerDao.findAll()) {
                customerRepo.add(saved);
                emails.add(saved.email.trim().toLowerCase());
            }
            System.out.println("Welcome back! Your account details are ready.");
        } catch (SQLException e) {
            System.out.println("We could not load saved customer details. " + e.getMessage());
        }

        // Screens, theatre and shows
        Screen screen1 = new Screen(1, 100, "2D");
        Screen screen2 = new Screen(2, 80, "3D");

        Theatre theatre = new Theatre("CineBook Cinema", "Chandigarh", 2);

        ArrayList<Show> shows = new ArrayList<>();
        shows.add(new Show(101, movieRepo.findById(1), screen1, "10:00 AM"));
        shows.add(new Show(102, movieRepo.findById(2), screen2, "1:00 PM"));
        shows.add(new Show(103, movieRepo.findById(3), screen1, "4:00 PM"));
        shows.add(new Show(104, movieRepo.findById(4), screen2, "7:00 PM"));

        // One waiting list (Queue) per show. HashMap: show ID -> its waiting list.
        HashMap<Integer, WaitingList> waitingLists = new HashMap<>();

        // Managers and helpers
        MovieManager movieManager = new MovieManager();
        MovieSearch movieSearch = new MovieSearch();
        ShowManager showManager = new ShowManager();
        BookingManager bookingManager = new BookingManager();
        BookingHistory history = new BookingHistory();
        TicketGenerator ticketGenerator = new TicketGenerator();
        InputValidator validator = new InputValidator();
        LoginService loginService = new LoginService();

        // Load saved bookings (and their seats) from MySQL
        try {
            bookingManager.loadFromDatabase(customerRepo, shows);
            System.out.println("Your previous bookings have been loaded.");
        } catch (SQLException e) {
            System.out.println("We could not load your previous bookings. " + e.getMessage());
        }

        Customer customer = null;

        int paymentId = 1;
        int choice = 0;

        while (choice != 8) {

            System.out.println("\n========== CINEBOOK ==========");
            System.out.println("       Your Movie, Your Show, Your Seat!");
            System.out.println("\n--- MOVIE & TICKET SERVICES ---");
            System.out.println("1. Browse Movies");
            System.out.println("2. Find Your Favourite Movie");
            System.out.println("3. Create a New Account");
            System.out.println("4. Explore Show Timings");
            System.out.println("5. Book Your Tickets");
            System.out.println("6. View My Bookings");
            System.out.println("7. Cancel My Booking");
            System.out.println("8. Exit CineBook");
            System.out.println("\n--- MORE SERVICES ---");
            System.out.println("9. Sort Movies");
            System.out.println("10. View Booking Summary");
            System.out.println("11. Download My Booking History");
            System.out.println("13. Join the Waiting List");
            System.out.println("14. Sign In to My Account");
            System.out.println("15. Manage My Account");
            System.out.println("\n--- EXTRA FEATURES ---");
            System.out.println("16. Background Activities");
            System.out.println("17. Special Features");
            System.out.println("\nSigned in as: " + (customer == null ? "Guest" : customer.name));
            System.out.print("Choose an option: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    movieManager.displayAllMovies(movieRepo.findAll());
                    break;

                case 2:
                    System.out.print("Which movie would you like to find? ");
                    String name = sc.nextLine();

                    movieSearch.searchMovie(movieRepo.findAll(), name);
                    break;

                case 3:
                    System.out.print("Enter your name: ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter your email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter your phone: ");
                    String phone = sc.nextLine();

                    customerName = customerName.trim();
                    email = email.trim();
                    phone = phone.trim();

                    if (!validator.validateName(customerName)
                            || !validator.validateEmail(email)
                            || !validator.validatePhone(phone)) {
                        System.out.println("Invalid details. Check your name, email and phone number.");
                        break;
                    }

                    if (emails.contains(email.toLowerCase())) {
                        System.out.println("This email already has an account. Please choose option 14 to sign in.");
                        break;
                    }

                    Customer newCustomer = new Customer(customerRepo.nextId(), customerName, email, phone);

                    try {
                        // Save to MySQL first. Only update memory after the database save succeeds.
                        customerDao.save(newCustomer);
                        customerRepo.add(newCustomer);
                        emails.add(email.toLowerCase());
                        customer = newCustomer;
                        System.out.println("Customer registered successfully!");
                        customer.displayCustomer();
                    } catch (SQLException e) {
                        System.out.println("We could not save your account right now. " + e.getMessage());
                        System.out.println("Please check your MySQL connection and try again.");
                    }
                    break;

                case 4:
                    theatre.displayTheatre();

                    System.out.println("\nAVAILABLE SHOWS");
                    showManager.displayAllShows(shows);
                    break;

                case 5:

                    if (customer == null) {
                        System.out.println("Please create an account or sign in before booking.");
                        break;
                    }

                    System.out.println("\nAVAILABLE SHOWS");
                    showManager.displayAllShows(shows);

                    System.out.print("Choose a show ID: ");
                    int showId = readInt();

                    Show selectedShow = findShow(shows, showId);

                    if (selectedShow == null) {
                        System.out.println("Sorry, that show could not be found. Please try again.");
                        break;
                    }

                    System.out.print("How many tickets would you like? ");
                    int tickets = readInt();

                    if (!validator.validateTickets(tickets)) {
                        System.out.println("Please enter a valid number of tickets.");
                        break;
                    }

                    System.out.print("Enter your preferred seat number(s), separated by commas (for example, 3, 4): ");
                    ArrayList<Integer> seats = readSeats();

                    if (seats == null) {
                        System.out.println("Please enter seat numbers using digits only.");
                        break;
                    }

                    if (seats.size() != tickets) {
                        System.out.println("Please choose exactly one seat for each ticket.");
                        break;
                    }

                    // throws + custom exception: checkSeats() throws InvalidInputException
                   if (!validator.validateSeats(seats, selectedShow.screen.totalSeats)) {
                        System.out.println("Please choose seat numbers from 1 to " + selectedShow.screen.totalSeats + ".");
                        break;
                    }

                    double amount = selectedShow.movie.price * tickets;
                    double discount = 0;

                    System.out.print("Would you like to use the MOVIE10 discount? (yes/no): ");
                    String answer = sc.nextLine();

                    if (answer.equalsIgnoreCase("yes")) {
                        Coupon coupon = new Coupon("MOVIE10", 10);
                        discount = coupon.calculateDiscount(amount);
                        System.out.println("Coupon applied!");
                    }

                    double finalAmount = amount - discount;

                    System.out.println("\n1. UPI");
                    System.out.println("2. Card");
                    System.out.println("3. Cash");
                    System.out.print("How would you like to pay? ");

                    int paymentChoice = readInt();

                    Payment payment;

                    if (paymentChoice == 1) {

                        System.out.print("Enter UPI ID: ");
                        String upi = sc.nextLine();
                        payment = new UpiPayment(paymentId, finalAmount, upi);

                    } else if (paymentChoice == 2) {

                        System.out.print("Enter your card number for this demo: ");
                        String card = sc.nextLine();
                        payment = new CardPayment(paymentId, finalAmount, card);

                    } else if (paymentChoice == 3) {

                        System.out.print("Enter cash received: ");
                        double cash = readDouble();

                        if (cash < finalAmount) {
                            System.out.println("Insufficient cash!");
                            break;
                        }
                        payment = new CashPayment(paymentId, finalAmount, cash);

                    } else {
                        System.out.println("Invalid payment method!");
                        break;
                    }

                    // Reserve seats (synchronized) and save to MySQL (transaction)
                    int bookingId = bookingManager.nextBookingId();
                    Booking booking = new Booking(bookingId, customer, selectedShow, seats, finalAmount);

                    try {
                        bookingManager.createBooking(booking);
                    } catch (DuplicateSeatException e) {
                        System.out.println("Booking failed: " + e.getMessage());
                        System.out.println("You can join the waiting list using option 13.");
                        break;
                    } catch (SQLException e) {
                        System.out.println("Booking failed, could not save to database: " + e.getMessage());
                        break;
                    }

                    payment.displayPayment();

                    Ticket ticket = ticketGenerator.generateTicket(booking);
                    ticket.displayTicket();

                    Invoice invoice = new Invoice(bookingId, booking, discount);
                    invoice.displayInvoice();

                    // Invoice file is written in a background thread
                    Thread invoiceThread = new Thread(new InvoiceTask(booking, discount));
                    invoiceThread.start();
                    invoiceThreads.add(invoiceThread);

                    new Notification("Your movie booking is successful!").sendNotification();

                    paymentId++;
                    break;

                case 6:
                    history.displayHistory(bookingManager);
                    break;

                case 7:
                    System.out.print("Enter the booking number you would like to cancel: ");
                    int cancelId = readInt();
                    try {
                        bookingManager.cancelBooking(cancelId);
                    } catch (SQLException e) {
                        System.out.println("Could not cancel booking: " + e.getMessage());
                    }
                    break;

                case 8:
                    System.out.println("Thank you for using CineBook!");
                    break;

                case 9:
                    System.out.print("Sort movies by title, rating, or default order: ");
                    String sortBy = sc.nextLine();

                    movieManager.displayAllMovies(movieManager.sortMovies(movieRepo.findAll(), sortBy));
                    break;

                case 10:
                    showReports(bookingManager, movieRepo, shows);
                    break;

                case 11:
                    try {
                        BookingCsv.export(bookingManager.getAllBookings(), "booking_history.csv");
                        System.out.println("Your booking history has been saved to booking_history.csv.");
                    } catch (IOException e) {
                        System.out.println("Export failed: " + e.getMessage());
                    }
                    break;

                case 16:
                    try {
                        ConcurrencyDemo.run();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.out.println("Demo was interrupted.");
                    }
                    break;

                case 13:
                    System.out.print("Which show would you like to join the waiting list for? Enter its show ID: ");
                    int waitShowId = readInt();

                    if (findShow(shows, waitShowId) == null) {
                        System.out.println("Sorry, that show could not be found. Please try again.");
                        break;
                    }

                    waitingListMenu(waitingLists, waitShowId);
                    break;



                case 17:
                    ArrayList<String> highRated = LambdaLessons.highRatedLabels(movieRepo.findAll());
                    LambdaLessons.printLabels(highRated);
                    break;

                case 15:
                    updateOrDeleteCustomer(customerDao, customerRepo, emails);
                    if (customer != null && customerRepo.findById(customer.getId()) == null) {
                        customer = null;
                        System.out.println("The active customer was deleted. Please log in or register again.");
                    }
                    break;

               


                case 14:
                    System.out.print("Enter the email address linked to your account: ");
                    String loginEmail = sc.nextLine().trim();

                    try {
                        Customer loggedIn = loginService.login(loginEmail, customerDao);
                        if (loggedIn != null) {
                            // Use the repository's existing object when it is already loaded.
                            Customer existing = customerRepo.findById(loggedIn.getId());
                            if (existing == null) {
                                customerRepo.add(loggedIn);
                                existing = loggedIn;
                                emails.add(loggedIn.email.trim().toLowerCase());
                            }
                            customer = existing;
                            customer.displayCustomer();
                        }
                    } catch (SQLException e) {
                        System.out.println("Login failed because of a database error: " + e.getMessage());
                    }
                    break;

                default:
                    System.out.println("That option is not available. Please choose a number from the menu.");
            }
        }

        // Wait for all background invoice threads to finish before closing
        for (Thread t : invoiceThreads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        sc.close();
    }

    // Find a show by ID
    static Show findShow(ArrayList<Show> shows, int showId) {
        for (Show s : shows) {
            if (s.showId == showId) {
                return s;
            }
        }
        return null;
    }

    // Waiting list for one show (Queue)
    static void waitingListMenu(HashMap<Integer, WaitingList> lists, int showId) {

        WaitingList list = lists.computeIfAbsent(showId, id -> new WaitingList());

        System.out.println("1. Join the waiting list   2. Call the next person   3. View the waiting list");
        System.out.print("Choose an option: ");
        int option = readInt();

        if (option == 1) {
            System.out.print("Enter customer name: ");
            list.join(sc.nextLine());
            System.out.println("You have joined the waiting list. People ahead of you: " + list.size());
        } else if (option == 2) {
            String next = list.serveNext();
            System.out.println(next == null ? "There is no one waiting right now." : "Now welcoming: " + next);
        } else {
            System.out.println("Waiting list for show " + showId + ":");
            list.display();
        }
    }

    // Update a customer's phone or delete the customer (JDBC UPDATE and DELETE)
    static void updateOrDeleteCustomer(CustomerDao dao, Repository<Customer> customers, Set<String> emails) {

        System.out.print("Enter your customer number: ");
        int id = readInt();

        Customer found = customers.findById(id);
        if (found == null) {
            System.out.println("Customer not found!");
            return;
        }

        System.out.println("1. Change my phone number   2. Delete my account");
        System.out.print("Choose an option: ");
        int option = readInt();

        try {
            if (option == 1) {
                System.out.print("Enter your new phone number: ");
                String newPhone = sc.nextLine().trim();
                if (!new InputValidator().validatePhone(newPhone)) {
                    System.out.println("Invalid phone number!");
                    return;
                }
                int rows = dao.updatePhone(id, newPhone);
                if (rows > 0) {
                    found.phone = newPhone;
                }
                System.out.println("Your account details have been updated. " + rows);

            } else if (option == 2) {
                int rows = dao.delete(id);
                customers.removeById(id);
                emails.remove(found.email.trim().toLowerCase());
                System.out.println("Your account has been deleted. " + rows);
            }
        } catch (SQLException e) {
            // Usually a foreign key error: the customer still has bookings
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // Stream API reports
    static void showReports(BookingManager bookingManager, Repository<Movie> movieRepo, ArrayList<Show> shows) {

        ArrayList<Booking> all = bookingManager.getAllBookings();
        ArrayList<Movie> movies = movieRepo.findAll();

        System.out.println("Bookings made: " + ReportService.countBookings(all));
        System.out.println("Total revenue: Rs. " + ReportService.totalRevenue(all));
        System.out.println("Customer favourite: " + ReportService.mostBookedMovie(all));

        System.out.println("Most popular movies: " + ReportService.topMovies(movies, 2));
        System.out.println("Movie categories: " + ReportService.sortedGenres(movies));
        System.out.println("All movie titles: " + ReportService.titlesJoined(movies));

        DoubleSummaryStatistics stats = ReportService.ratingStats(movies);
        System.out.println("Movie ratings: average " + stats.getAverage() + " out of 10, highest " + stats.getMax());

        System.out.println("Another movie to explore: " + ReportService.page(movies, 1, 1).get(0).movieName);
        System.out.println("Is any show fully booked? " + (ReportService.anyFullShow(shows) ? "Yes" : "No"));
        System.out.println("Cheapest ticket: Rs. " + ReportService.cheapestPrice(movies).orElse(0.0));
        ReportService.firstWithinPrice(movies, 200)
                .ifPresent(m -> System.out.println("A movie with tickets under Rs. 200: " + m.movieName));

        System.out.println("Shows with free seats:");
        for (Show s : ReportService.availableShows(shows)) {
            System.out.println("  " + s.movie.movieName + " at " + s.showTime + " (" + s.availableSeats() + " seats free)");
        }

        Map<Boolean, List<Booking>> parts = ReportService.splitByAmount(all, 500);
        System.out.println("Bookings worth Rs. 500 or more: " + parts.get(true).size());
        System.out.println("Bookings worth less than Rs. 500: " + parts.get(false).size());
    }

    // Reads seat numbers like "3,4,5". Returns null if input is not numbers.
    static ArrayList<Integer> readSeats() {

        String line = sc.nextLine();
        ArrayList<Integer> seats = new ArrayList<>();

        try {
            for (String part : line.split(",")) {
                seats.add(Integer.parseInt(part.trim()));
            }
        } catch (NumberFormatException e) {
            return null;
        }
        return seats;
    }

    // Read integer safely
    static int readInt() {

        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // Read decimal number safely
    static double readDouble() {

        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }
}
