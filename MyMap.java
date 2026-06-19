
class MyMap {
    String[] keys = new String[5];
    String[] values = new String[5];
    int size = 0;

    void put(String key, String value) {
        for (int i = 0; i < size; i++) {
            if (keys[i].equals(key)) {
                values[i] = value;
                return;
            }
        }
        if (size < keys.length) {
            keys[size] = key;
            values[size] = value;
            size++;
        } else {
            System.out.println("Map Overflow");
        }
    }

    String get(String key) {
        for (int i = 0; i < size; i++) {
            if (keys[i].equals(key)) return values[i];
        }
        return null;
    }

    int size() {
        return size;
    }
}




import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyMapTest {

    @Test
    void testEmptyMap() {
        MyMap map = new MyMap();
        assertEquals(0, map.size());
    }

    @Test
    void testPutNewKeyValue() {
        MyMap map = new MyMap();
        map.put("Emma", "25");
        assertEquals("25", map.get("Emma"));
    }

    @Test
    void testUpdateExistingKey() {
        MyMap map = new MyMap();
        map.put("Emma", "25");
        map.put("Emma", "26");
        assertEquals("26", map.get("Emma"));
    }

    @Test
    void testMultipleKeys() {
        MyMap map = new MyMap();
        map.put("Emma", "25");
        map.put("John", "30");
        assertEquals("25", map.get("Emma"));
        assertEquals("30", map.get("John"));
    }

    @Test
    void testGetUnknownKeyReturnsNull() {
        MyMap map = new MyMap();
        assertNull(map.get("Alice"));
    }
}


