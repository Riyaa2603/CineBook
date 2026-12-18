import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

// Queue = First In, First Out. The first customer who waits is served first.
public class WaitingList {

    private final Queue<String> queue = new ArrayDeque<>();

    // offer() adds at the end of the queue
    void join(String customerName) {
        queue.offer(customerName);
    }

    // poll() removes from the front of the queue. Returns null if empty.
    String serveNext() {
        return queue.poll();
    }

    int size() {
        return queue.size();
    }

    // Iterator shows the queue from front to back
    void display() {
        Iterator<String> it = queue.iterator();
        int position = 1;
        while (it.hasNext()) {
            System.out.println(position + ". " + it.next());
            position++;
        }
    }
}
