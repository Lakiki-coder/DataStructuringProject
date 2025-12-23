package set.StackTest;

import static org.junit.jupiter.api.Assertions.*;

import Stack.MyArrayLists;
import org.junit.jupiter.api.Test;

import java.util.*;

public class MyArrayListsTest {


    @Test
    public void testListIsEmpty() {
        MyArrayLists myArrayLists = new MyArrayLists(0);
        assertEquals(0, myArrayLists.size());

    }

    @Test
    public void testListIsNotEmpty() {
        MyArrayLists myArrayLists = new MyArrayLists(1);
        assertEquals(1, myArrayLists.size());
    }

    @Test
    public void testI_CanToAddOneItemToMyList() {
        MyArrayLists myArrayLists = new MyArrayLists(1);
        myArrayLists.addItemByElement("Lakiki");
        assertEquals(1, myArrayLists.size());
    }

    @Test
    public void testI_CanToAddMoreThanOneItemToMyList() {
        MyArrayLists myArrayLists = new MyArrayLists(3);
        myArrayLists.addItemByElement("Lakiki");
        myArrayLists.addItemByElement(545);
        Object pimp = new Object[]{"jaja", 709, "pop"};
        myArrayLists.addItemByElement(pimp);

        Object[] expected = {"Lakiki", 545, pimp};

        assertEquals(
                Arrays.deepToString(expected),
                Arrays.deepToString(myArrayLists.getMyCurrentArray())
        );
    }

    @Test
    public void testThatICanGetItemByIndex() {
        MyArrayLists myArrayLists = new MyArrayLists(3);
        myArrayLists.addItemByElement("Lakiki");
        myArrayLists.addItemByElement(545);
        myArrayLists.addItemByElement("Bilal");
        //myArrayLists.getIndex(2);
        assertEquals("Bilal", myArrayLists.getIndex(2));
        assertEquals("Lakiki", myArrayLists.getIndex(0));
    }

    @Test
    public void testThatICanRemoveItemByIndexFromMyList() {
        MyArrayLists myArrayLists = new MyArrayLists(3);
        myArrayLists.addItemByElement("Lakiki");
        myArrayLists.addItemByElement(545);
        myArrayLists.addItemByElement("Bilal");
        myArrayLists.removeByIndex(2);

        Object [] expected = {"Lakiki", 545,null};
        assertArrayEquals(expected, myArrayLists.getMyCurrentArray());


    }

    @Test
    public void testI_CanRemoveItemByElementFromMyList() {
        MyArrayLists myArrayLists = new MyArrayLists(3);
        myArrayLists.addItemByElement("Lakiki");
        myArrayLists.addItemByElement(545);
        myArrayLists.removeByElement("Lakiki");
        myArrayLists.addItemByElement("Bilal");
        Object[] expected = {545, "Bilal", null};
        assertArrayEquals(expected, myArrayLists.getMyCurrentArray());
    }

    @Test
    public void testThatICanAddItemByIndexToMyList() {
        MyArrayLists myArrayLists = new MyArrayLists(3);
        myArrayLists.addItemByIndex(0, "kiki");
        myArrayLists.addItemByIndex(1, "Lakiki");
        myArrayLists.addItemByIndex(2, 999);

        Object[] expected = {"kiki", "Lakiki", 999};
        assertArrayEquals(expected, myArrayLists.getMyCurrentArray());
    }

    @Test
    public void testThatICanAddItemByAndRetriveIndexFromMyList() {
        MyArrayLists myArrayLists = new MyArrayLists(3);
        myArrayLists.addItemByIndex(0, "kiki");
        myArrayLists.addItemByIndex(1, "Lakiki");
        myArrayLists.addItemByIndex(2, 999);
        assertEquals("Lakiki", myArrayLists.getIndex(1));

    }
    @Test
    public void testIfItemIsContainedInMyList() {
        MyArrayLists myArrayLists = new MyArrayLists(3);
        myArrayLists.addItemByIndex(0, "kiki");
        myArrayLists.addItemByIndex(1, "Lakiki");
        myArrayLists.addItemByIndex(2, 999);


        assertTrue(myArrayLists.isContained("Lakiki"));
    }

}
