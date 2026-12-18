
public class CashPayment extends Payment {

    double cashReceived;

    // Constructor
    CashPayment(int paymentId, double amount, double cashReceived) {

        super(paymentId, amount, "Cash");

        this.cashReceived = cashReceived;
    }

    // Display cash payment details
    void displayPayment() {

        super.displayPayment();

        System.out.println("Cash Received: Rs. " + cashReceived);
        System.out.println("Change: Rs. " + (cashReceived - amount));
    }
}
