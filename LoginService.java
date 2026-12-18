import java.sql.SQLException;

public class LoginService {

    public Customer login(String email, CustomerDao customerDao) throws SQLException {

        if (email == null || email.trim().isEmpty()) {
            System.out.println("Email cannot be empty!");
            return null;
        }

        Customer customer = customerDao.findByEmail(email.trim());

        if (customer == null) {
            System.out.println("No customer found with this email. Please register first.");
            return null;
        }

        System.out.println("Welcome back, " + customer.name + "!");
        return customer;
    }
}
// throws SQLException → If a database error occurs, it can pass the error to the calling method
//SQLException--exception class used to handle database-related errors.
//means customerDao is a variable that can refer to a CustomerDao object.