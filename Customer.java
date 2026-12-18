public class Customer extends User implements Identifiable {

    int customerId;

    // Constructor
    Customer(int customerId, String name, String email, String phone) {

        super(name, email, phone);

        this.customerId = customerId;
    }

    @Override
    public int getId() {
        return customerId;
    }

    // Required by the abstract User class
    @Override
    String getRole() {
        return "Customer";
    }

    void displayCustomer() {

        System.out.println("Customer ID: " + customerId);

        displayUser();
    }
}
