public class Notification {

    String message;

    // Constructor
    Notification(String message) {

        this.message = message;
    }

    // Display notification
    void sendNotification() {

        System.out.println("===== NOTIFICATION =====");
        System.out.println(message);
        System.out.println("========================");
    }
}