package coding;

public class CalculateSumOfPositiveNumbers {

    public static void calculatePositiveSum(int[] numbers) {
        // Initialize a variable to store the sum of positive numbers
        int sum = 0;

        // Traverse the array using a for loop
        for (int num : numbers) {
            // Check if the number is positive
            if (num > 0) {
                sum += num; // Add the positive number to the sum
            }
        }

        // Print the sum of positive numbers
        System.out.println(sum);
    }

    // Main method to test the calculatePositiveSum method
    public static void main(String[] args) {
        // Test cases
        calculatePositiveSum(new int[] {1, -2, 3, 4, -5}); // Expected: 8
        calculatePositiveSum(new int[] {-1, -2, -3, -4, -5}); // Expected: 0
        calculatePositiveSum(new int[] {0, 0, 0}); // Expected: 0
        calculatePositiveSum(new int[] {10, 20, 30}); // Expected: 60
    }

}
