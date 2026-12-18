import java.sql.*;
import java.util.ArrayList;

public class CustomerDao {

    // Save customer
    public void save(Customer customer) throws SQLException {

        Connection con = DatabaseConnection.getConnection();

        String sql = "INSERT INTO customers VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, customer.getId());
        ps.setString(2, customer.name);
        ps.setString(3, customer.email);
        ps.setString(4, customer.phone);

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    // Get all customers
    public ArrayList<Customer> findAll() throws SQLException {

        ArrayList<Customer> customers = new ArrayList<>();

        Connection con = DatabaseConnection.getConnection();

        String sql = "SELECT * FROM customers";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Customer c = new Customer(
                rs.getInt("customer_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("phone")
            );

            customers.add(c);
        }

        rs.close();
        ps.close();
        con.close();

        return customers;
    }

    // Find customer by email
    public Customer findByEmail(String email) throws SQLException {

        Connection con = DatabaseConnection.getConnection();

        String sql = "SELECT * FROM customers WHERE email = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            Customer c = new Customer(
                rs.getInt("customer_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("phone")
            );

            rs.close();
            ps.close();
            con.close();

            return c;
        }

        rs.close();
        ps.close();
        con.close();

        return null;
    }

    // Update phone number
    public int updatePhone(int customerId, String phone) throws SQLException {

        Connection con = DatabaseConnection.getConnection();

        String sql = "UPDATE customers SET phone = ? WHERE customer_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, phone);
        ps.setInt(2, customerId);

        int result = ps.executeUpdate();

        ps.close();
        con.close();

        return result;
    }

    // Delete customer
    public int delete(int customerId) throws SQLException {

        Connection con = DatabaseConnection.getConnection();

        String sql = "DELETE FROM customers WHERE customer_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, customerId);

        int result = ps.executeUpdate();

        ps.close();
        con.close();

        return result;
    }
}