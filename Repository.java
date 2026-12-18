import java.util.ArrayList;
import java.util.HashMap;

public class Repository<T extends Identifiable> {


    private final ArrayList<T> items = new ArrayList<>();

    // HashMap lets us find an item by its ID very quickly
    private final HashMap<Integer, T> index = new HashMap<>();

    private int lastId = 0;

    public int nextId() {
        lastId++;
        return lastId;
    }

    public boolean add(T item) {
        int id = item.getId();

        if (index.containsKey(id)) {
            return false;
        }

        items.add(item);
        index.put(id, item);

    
        if (id > lastId) {
            lastId = id;
        }
        return true;
    }

    public T findById(int id) {
        return index.get(id);
    }

public boolean removeById(int id) {

    boolean removed = items.removeIf(item -> item.getId() == id);

    if (removed) {
        index.remove(id);
    }

    return removed;
}

    public ArrayList<T> findAll() {
        return new ArrayList<>(items);
    }

    public int count() {
        return items.size();
    }
}