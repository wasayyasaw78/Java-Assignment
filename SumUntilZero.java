// 3
import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        int sum = 0;
        
        System.out.println("Enter integers to sum up (Enter 0 to exit):");
        
        // Infinite loop that breaks when 0 is entered
        while (true) {
            int input = scanner.nextInt();
            
            // Check for exit condition
            if (input == 0) {
                break;
            }
            
            // Add input to the running total
            sum += input;
        }
        
        // Print the final accumulated sum
        System.out.println("The final sum is: " + sum);
        
        // Close the scanner resource
        scanner.close();
    }
}
