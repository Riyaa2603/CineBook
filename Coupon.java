public class Coupon {

    String couponCode;
    double discountPercentage;

    // Constructor
    Coupon(String couponCode, double discountPercentage) {

        this.couponCode = couponCode;
        this.discountPercentage = discountPercentage;
    }

    // Calculate discount
    double calculateDiscount(double amount) {

        return amount * discountPercentage / 100;
    }

    // Display coupon details
    void displayCoupon() {

        System.out.println("Coupon Code: " + couponCode);
        System.out.println("Discount: " + discountPercentage + "%");
    }
}