import java.util.Arrays;

public class Arrattask {
    public static void main(String[] args) {

        int[] input = {3, 5, 8, 1, 10};
        System.out.println(Arrays.toString(findMissingNumbers(input)));

        int[] input2 = {-3, 7, 1};
        System.out.println(Arrays.toString(findMissingNumbers(input2)));
    }

    public static int[] findMissingNumbers(int[] array) {
        int largest = array[0];
        int smallest = array[0];
        for(int count : array) {
            if(count > largest) largest = count;
            if(count < smallest) smallest = count;


        // find total possible numbers between smallest and largest
        int totalNumbers = largest - smallest + 1;

        // create boolean array to mark present numbers
        boolean[] present = new boolean[totalNumbers];
        for (int num : array) {
            present[num - smallest] = true;
        }

        // count missing numbers
        int missingCount = 0;
        for (boolean value : present) {
            if (!value) missingCount++;
        }

        // create array to store missing numbers
        int[] missing = new int[missingCount];
        int index = 0;
        for (int i = 0; i < present.length; i++) {
            if (!present[i]) {
                missing[index++] = i + smallest;
            }
        }

        return missing;
    }
}
