import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FoodStore<T> {
    private final List<T> items = new ArrayList<>();

    public void add(T item) { items.add(item); }
    public List<T> getAll() { return Collections.unmodifiableList(new ArrayList<>(items)); }
    public int size() { return items.size(); }
}
