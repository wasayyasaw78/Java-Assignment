import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class FindDuplicates {
    public static void main(String[] args) {
        // Input ArrayList
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 4, 5, 3, 6, 1));
        
        // Sets to track elements and unique duplicates
        HashSet<Integer> seen = new HashSet<>();
        LinkedHashSet<Integer> duplicates = new LinkedHashSet<>();
        
        // Identify duplicates
        for (Integer num : list) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        
        // Print the result
        System.out.println("Duplicates: " + duplicates);
    }
}
