public class CardPayment extends Payment {

    String cardNumber;

    // Constructor
    CardPayment(int paymentId, double amount, String cardNumber) {

        super(paymentId, amount, "Card");

        this.cardNumber = cardNumber;
    }

    // Display card payment details
    @Override
    void displayPayment() {

        super.displayPayment();

        String masked = cardNumber;

        if (cardNumber.length() > 4) {
            masked = "****" + cardNumber.substring(cardNumber.length() - 4);
        }

        System.out.println("Card Number: " + masked);
    }
}
