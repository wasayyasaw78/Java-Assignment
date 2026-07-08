import java.util.Arrays;

public class GeometricSequence {

    /**
     * Generates a geometric sequence array.
     * 
     * @param a The starting (first) term of the sequence
     * @param r The common ratio
     * @param n The total number of terms to calculate
     * @return An array of doubles representing the geometric sequence
     */
    public static double[] generateGeometricSequence(double a, double r, int n) {
        // Handle edge case where number of terms requested is zero or negative
        if (n <= 0) {
            return new double[0];
        }

        double[] sequence = new double[n];
        sequence[0] = a;

        // Multiply the previous term by the common ratio to find the next term
        for (int i = 1; i < n; i++) {
            sequence[i] = sequence[i - 1] * r;
        }

        return sequence;
    }

    public static void main(String[] args) {
        // Example configuration
        double startingTerm = 2.0;
        double commonRatio = 3.0;
        int numberOfTerms = 5;

        // Generate the sequence
        double[] result = generateGeometricSequence(startingTerm, commonRatio, numberOfTerms);

        // Print the output array: [2.0, 6.0, 18.0, 54.0, 162.0]
        System.out.println("Geometric Sequence: " + Arrays.toString(result));
    }
}
