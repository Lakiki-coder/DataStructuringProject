package set.StackTest;

import static org.junit.jupiter.api.Assertions.*;

import Stack.NewStack;
import org.junit.jupiter.api.Test;

public class StackTesting {

    @Test
    public void testStackIsInitiallyEmpty() {
        NewStack stack = new NewStack(10);
        assertTrue(stack.isEmpty(), "Stack should be empty when created");
    }

    @Test
    public void testPushElement() {
        NewStack stack = new NewStack(5);
        stack.addItem("kiki");
        assertEquals("kiki", stack.getCurrent(), "Top element should be 'kiki' after push");
    }


    @Test
    public void testPopRemovesElement() {
        NewStack stack = new NewStack(2);
        stack.addItem("Bilal");
        stack.addItem("Lakiki");
        Object popped = stack.pop();
        assertEquals("Lakiki", popped, "Top element should be 'Lakiki' after pop");
        assertEquals( "Bilal",stack.getCurrent(), "Pop should return the last pushed element");
        assertFalse(stack.isEmpty(), "Stack should be empty after popping last element");
    }


}
