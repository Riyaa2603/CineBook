public class Admin extends User {

    int adminId;

    // Constructor
    Admin(int adminId, String name, String email, String phone) {

        super(name, email, phone);

        this.adminId = adminId;
    }

    // Required by the abstract User class
    @Override
    String getRole() {
        return "Admin";
    }

    // Display admin details
    void displayAdmin() {

        System.out.println("Admin ID: " + adminId);

        displayUser();
    }
}
