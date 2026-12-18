
public class Payment {

    int paymentId;
    double amount;
    String paymentMethod;
    String paymentStatus;

    // Constructor
    Payment(int paymentId, double amount, String paymentMethod) {

        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "Successful";
    }

    // Display payment details
    void displayPayment() {

        System.out.println("Payment ID: " + paymentId);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Payment Status: " + paymentStatus);
    }
}

