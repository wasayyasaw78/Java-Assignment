import java.util.HashMap;
import java.util.Map;

public class WordCounter {
    public static void main(String[] args) {
        String input = "the cat and the dog and the bird";
        
        // Split the string into words using a space delimiter
        String[] words = input.split(" ");
        
        // Use a HashMap to store word frequencies
        Map<String, Integer> wordCountMap = new HashMap<>();
        
        for (String word : words) {
            // Increment the count if the word exists, otherwise set to 1
            wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
        }
        
        // Print the results
        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
