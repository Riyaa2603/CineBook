// Custom (user-defined) checked exception.
// Thrown when a customer tries to book a seat that is already taken.
public class DuplicateSeatException extends Exception {

    private static final long serialVersionUID = 1L;

    public DuplicateSeatException(String message) {
        super(message);
    }
}
