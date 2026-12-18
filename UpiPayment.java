
public class UpiPayment extends Payment {

    String upiId;

    // Constructor
    UpiPayment(int paymentId, double amount, String upiId) {

        super(paymentId, amount, "UPI");

        this.upiId = upiId;
    }

    // Display UPI payment details
    void displayPayment() {

        super.displayPayment();

        System.out.println("UPI ID: " + upiId);
    }
}
