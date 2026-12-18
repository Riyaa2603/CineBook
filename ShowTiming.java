
public class ShowTiming {

    String startTime;
    String endTime;
    String date;

    // Constructor
    ShowTiming(String startTime, String endTime, String date) {

        this.startTime = startTime;
        this.endTime = endTime;
        this.date = date;
    }

    // Display timing details
    void displayTiming() {

        System.out.println("Date: " + date);
        System.out.println("Start Time: " + startTime);
        System.out.println("End Time: " + endTime);
    }
}
