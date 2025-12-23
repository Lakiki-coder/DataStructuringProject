package Stack;
public class NewStack {
    private int count ;
    private final Object [] array  = new Object[count];

    public NewStack(int count) {
        this.count = count;
    }
    public boolean isEmpty() {
        if(array.length == 0){
            return true;
        }

        return false;
    }

    public void addItem(Object item) {
        if(item == null) {
            throw new IllegalStateException("Cannot pop from empty stack");

        }if(array.length > 0) array[count] = item;
        else if(array.length == count) {
            array[count] = count * 2;
            array[count] = item;
        };
    }

    public Object removeItem() {
        return array[count - 1] = null;
    }
    public Object peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot peek empty stack");
        }
        return array[count];
    }

    public Object pop() {
        if (isEmpty()) {
            return null;
        }
        Object popped = array[--count];
        array[count] = null;
        return popped;
    }
    public Object getCurrent() {
        if (isEmpty()) {
            return null;
        }
        return array[count - 1];
    }


}
