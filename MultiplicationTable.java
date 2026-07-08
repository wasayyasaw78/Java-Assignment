// 1
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user for an integer
        System.out.print("Enter an integer: ");
        int num = scanner.nextInt();
        
        System.out.println("Multiplication Table for " + num + ":");
        
        // Loop 10 times to generate the table
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
        
        // Close the scanner resource
        scanner.close();
    }
}
