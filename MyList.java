class MyList {
    String[] data = new String[5];
    int size = 0;

    void add(String item) {
        if (size < data.length) {
            data[size++] = item;
        } else {
            System.out.println("List Overflow");
        }
    }

    String get(int count) {
        if (count < 0 || count >= size) {
            throw new IndexOutOfBoundsException("Index: " + count);
        }
        return data[count];
    }

    int size() {
        return size;
    }
}




import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyListTest {

    @Test
    void testNewListIsEmpty() {
        MyList list = new MyList();
        assertEquals(0, list.size());
    }

    @Test
    void testAddSingleElement() {
        MyList list = new MyList();
        list.add("Emma");
        assertEquals(1, list.size());
        assertEquals("Emma", list.get(0));
    }

    @Test
    void testAddMultipleElements() {
        MyList list = new MyList();
        list.add("Emma");
        list.add("John");
        assertEquals(2, list.size());
        assertEquals("John", list.get(1));
    }

    @Test
    void testGetElementByIndex() {
        MyList list = new MyList();
        list.add("Emma");
        list.add("John");
        assertEquals("Emma", list.get(0));
        assertEquals("John", list.get(1));
    }

    @Test
    void testListSizeAfterAdds() {
        MyList list = new MyList();
        list.add("Emma");
        list.add("John");
        list.add("Alice");
        assertEquals(3, list.size());
    }
}

