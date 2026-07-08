import java.util.ArrayList;
import java.util.Arrays;

public class ReverseArrayList {
    public static void main(String[] args) {
        // Initialize the ArrayList with input values
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        
        System.out.println("Input: ArrayList: " + list);
        
        // Logic to reverse the ArrayList in-place
        int size = list.size();
        for (int i = 0; i < size / 2; i++) {
            // Store the current element temporarily
            Integer temp = list.get(i);
            
            // Get the index of the corresponding element from the back
            int swapIndex = size - 1 - i;
            
            // Swap elements using get() and set() methods
            list.set(i, list.get(swapIndex));
            list.set(swapIndex, temp);
        }
        
        System.out.println("Output: ArrayList: " + list);
    }
}
