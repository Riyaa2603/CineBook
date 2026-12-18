import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Opens connections to the MySQL database using JDBC.
// Database settings can be supplied through environment variables.
public class DatabaseConnection {

    private static final String URL = System.getenv().getOrDefault(
            "CINEBOOK_DB_URL", "jdbc:mysql://localhost:3306/cinebook");
    private static final String USER = System.getenv().getOrDefault(
            "CINEBOOK_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault(
            "CINEBOOK_DB_PASSWORD", "CHANGE_ME");

    // DriverManager opens a connection using the MySQL Connector/J driver.
    // The calling DAO closes the connection with try-with-resources.
    public static Connection getConnection() throws SQLException {
        if ("CHANGE_ME".equals(PASSWORD)) {
            throw new SQLException(
                    "Set the CINEBOOK_DB_PASSWORD environment variable before running CineBook.");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
