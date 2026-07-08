// 2
import java.util.Scanner;

public class DigitSum {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        
        // Store the original number for the output message
        int originalNumber = number;
        int sum = 0;
        
        // Handle negative numbers by converting to absolute value
        number = Math.abs(number);
        
        // Loop to extract and sum digits
        while (number > 0) {
            sum += number % 10;  // Extract the last digit
            number /= 10;        // Remove the last digit
        }
        
        // Output the result
        System.out.println(originalNumber + " -> sum of digits = " + sum);
        
        // Close the scanner resource
        scanner.close();
    }
}
