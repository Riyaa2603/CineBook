// abstract class: you cannot create a plain User. Only subclasses (Customer, Admin) can be created.
public abstract class User {

    String name;
    String email;
    String phone;

    // Constructor
    User(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // abstract method: every subclass MUST say its role
    abstract String getRole();

    // Display user details
    void displayUser() {
        System.out.println("Role: " + getRole());
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}
