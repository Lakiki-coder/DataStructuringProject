package Stack;
import java.util.ArrayList;

public class Map {
    private ArrayList<Entry> list;

    public Map() {
        list = new ArrayList<>();
    }

    private static class Entry {
        Object key;
        Object value;

        Entry(Object key, Object value) {
            this.key = key;
            this.value = value;
        }
    }

    public void put(Object key, Object value) {
        for (Entry let : list) {
            if (let.key.equals(key)) {
                let.value = value;
                return;
            }
        }
        list.add(new Entry(key, value));
    }

    public Object get(Object key) {
        for (Entry let : list) {
            if (let.key.equals(key)) return let.value;
        }
        return null;
    }

    public boolean remove(Object key) {
        return list.removeIf(let -> let.key.equals(key));
    }

    public boolean containsKey(Object key) {
        for (Entry let : list) {
            if (let.key.equals(key)) return true;
        }
        return false;
    }

    public boolean containsValue(Object value) {
        for (Entry let : list) {
            if (let.value.equals(value)) return true;
        }
        return false;
    }

    public int size() {
        return list.size();
    }

    public void clear() {
        list.clear();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }


}
