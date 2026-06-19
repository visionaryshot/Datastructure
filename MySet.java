class MySet {
    String[] value = new String[5];
    int size = 0;

    void add(String item) {
        for (int counter = 0; counter < size; counter++) {
            if (value[counter].equals(item))
                return;
        }
        if (size < value.length) {
            value[size++] = item;
        } else {
            System.out.println("Set Overflow");
        }
    }

    boolean contains(String item) {
        for (int counter = 0; counter < size; counter++) {
            if (value[counter].equals(item))
                return true;
        }
        return false;
    }

    int size() {
        return size;
    }
}


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MySetTest {

    @Test
    void testThatSetIsEmpty() {
        MySet set = new MySet();
        assertEquals(0, set.size());
    }

    @Test
    void testToAddElement() {
        MySet set = new MySet();
        set.add("Fareed");
        assertTrue(set.contains("Fareed"));
        assertEquals(1, set.size());
    }

    @Test
    void testToMakeSureThereIsNoDuplicates() {
        MySet set = new MySet();
        set.add("Fareed");
        set.add("Fareed");
        assertEquals(1, set.size());
    }

    @Test
    void testThatResultIncludesItAfterAddition() {
        MySet set = new MySet();
        set.add("Ola");
        assertTrue(set.contains("Ola"));
        assertFalse(set.contains("Alice"));
    }

    @Test
    void testForUniquenessAcrossMultipleItems() {
        MySet set = new MySet();
        set.add("Fareed");
        set.add("Ola");
        set.add("Basit");
        assertEquals(3, set.size());
    }
}


