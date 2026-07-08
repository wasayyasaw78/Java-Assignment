// 4
public class TableGenerator {

    // Function to print the multiplication table of a given integer
    public static void printMultiplicationTable(int number) {
        System.out.println("Multiplication Table for " + number + ":");
        
        // Loop from 1 to 10 to calculate and print each multiple
        for (int i = 1; i <= 10; i++) {
            int result = number * i;
            System.out.println(number + " x " + i + " = " + result);
        }
    }

    // Main method to test the function
    public static void main(String[] args) {
        int targetNumber = 7; 
        printMultiplicationTable(targetNumber);
    }
}
