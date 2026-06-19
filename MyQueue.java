class MyQueue {
    String[] value = new String[5];
    int front = 0, rear = 0, size = 0;

    void add(String item) {   
        if (size < value.length) {
            value[rear] = item;
            rear = (rear + 1) % value.length;
            size++;
        } else {
            System.out.println("Queue Overflow");
        }
    }

    String remove() { 
        if (size == 0) {
            System.out.println("Queue Underflow");
            return null;
        }
        String item = value[front];
        front = (front + 1) % value.length;
        size--;
        return item;
    }

    boolean isEmpty() {
        return size == 0;
    }
}




import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyQueueTest {

    @Test
    void testThatQueueIsEmpty() {
        MyQueue queue = new MyQueue();
        assertTrue(queue.isEmpty());
    }

    @Test
    void testAddElementToQueue() {
        MyQueue queue = new MyQueue();
        queue.add("Ola");
        assertFalse(queue.isEmpty());
    }

    @Test
    void testRemoveElement() {
        MyQueue queue = new MyQueue();
        queue.add("Ola");
        assertEquals("Ola", queue.remove());
        assertTrue(queue.isEmpty());
    }

    @Test
    void testThatFirstInFirstOOrder() {
        MyQueue queue = new MyQueue();
        queue.add("Ola");
        queue.add("John");
        assertEquals("Ola", queue.remove());
        assertEquals("John", queue.remove());
    }

    @Test
    void testRemoveEmptyReturnsNull() {
        MyQueue queue = new MyQueue();
        assertNull(queue.remove());
    }
}

