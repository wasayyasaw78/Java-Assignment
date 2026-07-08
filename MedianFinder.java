import java.util.Arrays;

public class MedianFinder {
    public static double findMedian(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);

        int n = sorted.length;
        if (n % 2 != 0) {
            return sorted[n / 2];
        } else {
            return (sorted[(n / 2) - 1] + sorted[n / 2]) / 2.0;
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {1, 2, 3};

        System.out.println("Median of [1, 2, 3, 4] = " + findMedian(arr1));
        System.out.println("Median of [1, 2, 3] = " + findMedian(arr2));
    }
}
