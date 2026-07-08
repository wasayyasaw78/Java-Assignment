import java.util.ArrayList;

public class PrimeGenerator {

    // Function that returns an ArrayList of primes up to n
    public static ArrayList<Integer> getPrimeNumbers(int n) {
        ArrayList<Integer> primes = new ArrayList<>();
        
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }
        return primes;
    }

    // Helper method to check if a single number is prime
    private static boolean isPrime(int num) {
        if (num <= 1) return false;
        
        // Loop up to the square root of the number for optimal performance
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Main method to test the functionality
    public static void main(String[] args) {
        int input = 19;
        ArrayList<Integer> result = getPrimeNumbers(input);
        
        // Displays the elements separated by commas
        System.out.println(result.toString().replaceAll("[\\[\\]]", ""));
    }
}
