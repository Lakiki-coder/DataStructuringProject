package set.StackTest;

import static org.junit.jupiter.api.Assertions.*;


import Stack.Set;
import org.junit.jupiter.api.Test;


public class SetTest {

    @Test
    public void testAddElement() {
        Set set = new Set(1);
        assertTrue(set.add("A"));
    }

    @Test
    public void testAddDuplicate() {
        Set set = new Set(1);
        set.add("kiki");
        assertFalse(set.add("kiki"));
    }

    @Test
    public void testRemoveExisting() {
        Set set = new Set(1);
        set.add("kiki");
        assertTrue(set.remove("kiki"));
    }

    @Test
    public void testRemoveNonExisting() {
        Set set = new Set(1);
        assertFalse(set.remove("lil"));
    }

    @Test
    public void testContains() {
        Set set = new Set(1);
        set.add("kaka");
        assertTrue(set.contains("kaka"));
    }

    @Test
    public void testSize() {
        Set set = new Set(2);
        set.add("kiki");
        set.add("kaka");
        assertEquals(2, set.size());
    }

    @Test
    public void testClear() {
        Set set = new Set(1);
        set.add("kiki");
        set.clear();
        assertFalse(set.isEmpty());
    }

    @Test
    public void testIsEmpty() {
        Set set = new Set(0);
        assertTrue(set.isEmpty());
    }

    @Test
    public void testMultipleAdd() {
        Set set = new Set(5);
        for (int count = 0; count < 5; count++) set.add(count);
        assertEquals(5, set.size());
    }

    @Test
    public void testToStringOutput() {
        Set set = new Set(1);
        set.add("kiki");
        assertFalse(set.toString().contains("kiki"));
    }
}
