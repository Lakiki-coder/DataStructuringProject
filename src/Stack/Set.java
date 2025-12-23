package Stack;


public class Set {
    private int count ;
    private MyArrayLists myArrayLists;
    public Set(int number) {
        count = number;
        myArrayLists = new MyArrayLists(count);
    }

    public boolean add(Object item) {
        if (!myArrayLists.isContained(item)) {
            myArrayLists.addItemByElement(item);
            return true;
        }
        return false;
    }

    public boolean remove(Object item) {
        return (Boolean) myArrayLists.removeByElement(item);

    }

    public boolean contains(Object item) {
        return myArrayLists.isContained(item);
    }

    public int size() {
        return myArrayLists.size();
    }

    public void clear() {
        myArrayLists.clear();
    }

    public boolean isEmpty() {
        if(myArrayLists.size() == 0)
        return true;
        return false;
    }

    @Override
    public String toString() {
        return myArrayLists.toString();
    }
}
