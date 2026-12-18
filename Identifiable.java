// An interface is a "contract".
// Any class that says "implements Identifiable" MUST have a getId() method.
// This lets the Repository work with Movie, Customer and Booking in the same way.
import java.util.*;
public interface Identifiable {

    int getId();
}
