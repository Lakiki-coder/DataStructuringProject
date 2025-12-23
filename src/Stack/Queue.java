package Stack;
import java.util.ArrayList;

public class Queue {
    private ArrayList<Object> queue;

    public Queue() {
        queue = new ArrayList<>();
    }

    public void enqueue(Object item) {
        queue.addLast(item);
    }

    public  Object dequeue() {
        if (queue.isEmpty()) throw new IllegalStateException("Queue is empty");
        return queue.removeFirst();
    }

    public Object peek() {
        if (queue.isEmpty()) return null;
        return queue.getFirst();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public void clear() {
        queue.clear();
    }

    @Override
    public String toString() {
        return queue.toString();
    }
}
