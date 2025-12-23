package set.StackTest;

import static org.junit.jupiter.api.Assertions.*;

import Stack.Map;
import org.junit.jupiter.api.Test;


public class MapTest {

    @Test
    public void testPutNewKey() {
        Map map = new Map();
        map.put("A", 1);
        assertEquals(1, map.size());
    }

    @Test
    public void testUpdateExistingKey() {
        Map map = new Map();
        map.put("A", 1);
        map.put("A", 2);
        assertEquals(2, map.get("A"));
    }

    @Test
    public void testGetExisting() {
        Map map = new Map();
        map.put("name", "Dave");
        assertEquals("Dave", map.get("name"));
    }

    @Test
    public void testGetNonExisting() {
        Map map = new Map();
        assertNull(map.get("Z"));
    }

    @Test
    public void testRemoveKey() {
        Map map = new Map();
        map.put("A", 1);
        assertTrue(map.remove("A"));
    }

    @Test
    public void testContainsKey() {
        Map map = new Map();
        map.put("A", 1);
        assertTrue(map.containsKey("A"));
    }

    @Test
    public void testContainsValue() {
        Map map = new Map();
        map.put("A", 99);
        assertTrue(map.containsValue(99));
    }

    @Test
    public void testClear() {
        Map map = new Map();
        map.put("X", "Y");
        map.clear();
        assertTrue(map.isEmpty());
    }

    @Test
    public void testIsEmptyInitially() {
        Map map = new Map();
        assertTrue(map.isEmpty());
    }

    @Test
    public void testToStringOutput() {
        Map map = new Map();
        map.put("A", "Apple");
        assertTrue(map.toString().contains("A=Apple"));
    }
}
