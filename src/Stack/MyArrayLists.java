package Stack;
import java.util.Objects;

public class MyArrayLists {
    private final Object [] array ;
    private int currentIndex = 0;

    public MyArrayLists(int count){
        this.array = new Object[count];
    }

    public int size() {
        return array.length;
    }

    public Object addItemByElement(Object value) {
        if(currentIndex < array.length){
            array[currentIndex] = value;
            currentIndex++;
        }else{
            throw new ArrayIndexOutOfBoundsException();
        }
        return value;
    }
    public Object addItemByIndex(int index, Object value) {
        if(currentIndex < array.length){
            array[index] = value;
            currentIndex++;
        }else {
            throw new ArrayIndexOutOfBoundsException();
        }
        return value;
    }

    public Object[] getMyCurrentArray() {
        return this.array;
    }

    public Object getIndex(int value) {
            if(value >= 0 && value < array.length){
            return  array[value];
         }else {
            throw new ArrayIndexOutOfBoundsException();
         }
    }

    public Object removeByIndex(int value) {
        if(value >= 0 && value < array.length){
            array[value] = null;
            currentIndex--;
        }
        return array[value];
    }

    public Object removeByElement(Object value) {
        for(int index = 0; index < currentIndex; index++){
        if(array[index] != null && array[index].equals(value)){
            Object temp = array[index];

        for(int count = index;count < currentIndex - 1;count++){
            array[count] = array[count + 1];
            }
        array[currentIndex - 1] = null;
        currentIndex--;
        return true;
        }
        }
        return false;
    }

    public boolean isContained(Object value) {
        for (Object element : array) {
            if (Objects.equals(element, value)) {
                return true;
            }
        }
        return false;
    }
    public boolean clear() {
        if(currentIndex < array.length){
            array[currentIndex] = null;
            return  true;
        }
        return false;
    }
}

