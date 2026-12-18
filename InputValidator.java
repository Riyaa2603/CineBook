import java.util.ArrayList;

public class InputValidator {

    boolean validateName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    // Basic email format check (for example: name@example.com).
    boolean validateEmail(String email) {
        return email != null
                && email.trim().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }


    boolean validatePhone(String phone) {
        if (phone == null || !phone.matches("[+0-9][0-9 +\\-]{6,18}")) {
            return false;
        }
        String digits = phone.replaceAll("\\D", "");
        return digits.length() >= 7 && digits.length() <= 15;
    }

    // Check number of tickets
    boolean validateTickets(int tickets) {

        if (tickets <= 0) {
            return false;
        }
        return true;
    }

    boolean validateSeats(ArrayList<Integer> seats, int totalSeats) {

        for (int seat : seats) {
            if (seat < 1 || seat > totalSeats) {
                return false;
            }
        }
        return true;
    }
}

