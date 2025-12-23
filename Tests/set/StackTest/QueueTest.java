package set.StackTest;

import static org.junit.jupiter.api.Assertions.*;



import Stack.Queue;
import org.junit.jupiter.api.Test;
public class QueueTest {

    @Test
    public void testEnqueueOne() {
        Queue que = new Queue();
        que.enqueue(10);
        assertEquals(1, que.size());
    }

    @Test
    public void testEnqueueMultiple() {
        Queue que = new Queue();
        que.enqueue(1);
        que.enqueue(2);
        que.enqueue(3);
        assertEquals(3, que.size());
    }

    @Test
    public void testDequeue() {
        Queue que = new Queue();
        que.enqueue("A");
        assertEquals("A", que.dequeue());
    }

    @Test
    public void testDequeueEmpty() {
        Queue que = new Queue();
        assertThrows(IllegalStateException.class, que::dequeue);
    }

    @Test
    public void testPeek() {
        Queue que = new Queue();
        que.enqueue("A");
        assertEquals("A", que.peek());
    }

    @Test
    public void testPeekEmpty() {
        Queue que = new Queue();
        assertNull(que.peek());
    }

    @Test
    public void testFIFOOrder() {
        Queue que = new Queue();
        que.enqueue(1);
        que.enqueue(2);
        que.enqueue(3);
        assertEquals(1, que.dequeue());
    }

    @Test
    public void testClear() {
        Queue que = new Queue();
        que.enqueue("A");
        que.clear();
        assertTrue(que.isEmpty());
    }

    @Test
    public void testIsEmptyInitially() {
        Queue que = new Queue();
        assertTrue(que.isEmpty());
    }

    @Test
    public void testToStringOutput() {
        Queue que = new Queue();
        que.enqueue(10);
        assertTrue(que.toString().contains("10"));
    }
}

