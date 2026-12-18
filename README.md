# CineBook - Java Movie Ticket Booking System

CineBook is a console-based Java application for browsing movies, registering customers, booking and cancelling seats, viewing booking history, and generating reports. It demonstrates core and intermediate Java programming concepts together with MySQL persistence through JDBC.

## Main features

- View, search, and sort movies.
- Register a customer and log in again using the registered email address.
- Book multiple seats and prevent duplicate seat reservations.
- Demonstrate UPI, card, and cash payment flows (demo only; no real payment is processed).
- Cancel bookings and view booking history.
- Persist customers, bookings, and booked seats in MySQL using JDBC.
- Export and import booking history using CSV files.
- Generate reports using collections and the Stream API.
- Demonstrate queues, generics, lambda expressions, threads, synchronization, `Callable`, `Future`, and producer-consumer coordination.
- Generate invoice files in a background thread.

## Technology

- Java 17 or later (the project uses standard Java APIs).
- MySQL 8.x.
- MySQL Connector/J (JDBC driver).
- No external libraries are required for the non-database features or the simple test classes.

## Project structure

- `Main.java` - console menu and application workflow.
- `Customer.java`, `Movie.java`, `Booking.java`, `Show.java`, `Payment.java` and related classes - domain model and OOP examples.
- `Repository.java` - reusable generic in-memory repository using `ArrayList` and `HashMap`.
- `CustomerDao.java` - JDBC operations for customer records.
- `BookingDao.java` - JDBC operations for bookings and seats, including transactions.
- `DatabaseConnection.java` - central MySQL connection configuration.
- `LoginService.java` - looks up an existing customer by registered email.
- `InputValidator.java` - validates customer details and ticket/seat input.
- `database/schema.sql` - database and table creation script.
- `*Test.java` - executable test classes.

## Database setup

1. Install MySQL Server and make sure the MySQL service is running.
2. Open MySQL Workbench or the MySQL command line.
3. Run the contents of `database/schema.sql` to create the `cinebook` database and its tables.
4. If you created the `customers` table using an older version of this project, add the email uniqueness constraint once (first check that there are no duplicate email addresses):

   ```sql
   ALTER TABLE customers ADD UNIQUE KEY uq_customers_email (email);
   ```

5. Download the MySQL Connector/J JAR from the official MySQL website and place it inside the `lib` folder. The JAR is intentionally not committed to this repository.
6. Set the database connection environment variables before running the application:

   **Windows Command Prompt (for the current terminal):**

   ```bat
   set CINEBOOK_DB_URL=jdbc:mysql://localhost:3306/cinebook
   set CINEBOOK_DB_USER=root
   set CINEBOOK_DB_PASSWORD=your_mysql_password
   ```

   **PowerShell (for the current terminal):**

   ```powershell
   $env:CINEBOOK_DB_URL="jdbc:mysql://localhost:3306/cinebook"
   $env:CINEBOOK_DB_USER="root"
   $env:CINEBOOK_DB_PASSWORD="your_mysql_password"
   ```

   Do not commit your real database password to GitHub.

## Compile and run on Windows

Open Command Prompt in the `CineBook` project folder. Replace the JAR filename below with the exact Connector/J filename you downloaded.

```bat
javac -cp ".;lib\mysql-connector-j-9.4.0.jar" *.java
java -cp ".;lib\mysql-connector-j-9.4.0.jar" Main
```

If you use PowerShell, the same commands work in its terminal. On macOS/Linux, use `:` instead of `;` in the classpath.

## Run the tests

The tests are simple Java programs and do not require a testing framework. Compile the source files using the compile command above, then run:

```bat
java -cp ".;lib\mysql-connector-j-9.4.0.jar" RepositoryTest
java -cp ".;lib\mysql-connector-j-9.4.0.jar" FeatureTest
java -cp ".;lib\mysql-connector-j-9.4.0.jar" AdvancedTest
java -cp ".;lib\mysql-connector-j-9.4.0.jar" ValidationTest
```

`RepositoryTest`, `FeatureTest`, `AdvancedTest`, and `ValidationTest` exercise in-memory behavior and do not require a live MySQL server. JDBC integration must be tested separately with MySQL running.

## Typical application workflow

1. Start CineBook and view/search movies.
2. Register a new customer (option 3), or log in with an existing customer's email (option 21).
3. View shows and book available seats (option 5).
4. Review booking history (option 6) or cancel a booking (option 7).
5. Restart the application and log in again to verify that customer and booking records were loaded from MySQL.
6. Use the reporting, CSV, waiting-list, and Java-concept demonstration menu options as needed.

## JDBC design and data flow

`Main` calls the DAO classes rather than embedding SQL throughout the application. `CustomerDao` handles customer CRUD and email lookup. `BookingDao` saves a booking and its seat rows in a single transaction: it disables auto-commit, inserts the booking, inserts the seats, and commits only when all operations succeed. If a SQL operation fails, it rolls back and reports the exception to the caller.

At startup, CineBook loads customers first and then loads their bookings and booked seats. The application uses the in-memory `Repository` collections while running, and MySQL provides persistence between runs.

## Important notes and limitations

- This is an academic console project, not a production ticketing/payment platform.
- Payment methods are demonstrations only; no real payment gateway is connected.
- Login currently identifies an existing customer by email and is not password-based authentication.
- Movies and show schedules are initialized in Java; customer and booking data are stored in MySQL.
- The waiting list is in memory and is cleared when the application exits.
- Keep database credentials in environment variables and never commit them.

## Viva preparation

See [`VIVA_NOTES.md`](VIVA_NOTES.md) for explanations of the major Java concepts and project modules.
"# CineBook" 
