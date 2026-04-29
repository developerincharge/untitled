package coding;

public class CountOfEvenOrOddNumbers {


    public void countEvenNumbers(int[] nums) {
        // Initialize a counter for even and odd numbers
        int evenCount = 0;
        int oddCount = 0;

        // Iterate through the array
        for (int num : nums) {
            // Check if the number is even
            if (num % 2 == 0) {
                evenCount++; // Increment the counter
            // Check if the number is odd
            } else {
                oddCount++;
            }
        }
        // Print the counts of even and odd numbers
        System.out.println("Even numbers: " + evenCount);
        System.out.println("Odd numbers: " + oddCount);

    }

    // Main method to test the countEvenNumbers method
    public static void main(String[] args) {
        CountOfEvenOrOddNumbers countInteger = new CountOfEvenOrOddNumbers();

        // Test cases
        int[] nums1 = {}; // Empty array
        System.out.println("countEvenNumbers in empty array ({}) ::" );
        countInteger.countEvenNumbers(nums1); // Expected: 0

        int[] nums2 = {1, 3, 5, 8, 7, 9}; // No even numbers
        System.out.println("countOddNumbers from num2 [] = {1, 3, 5, 7, 9} ::" );
        countInteger.countEvenNumbers(nums2); // Expected: 5

        int[] nums3 = {2, 4, 6, 8, 10}; // All even numbers
        System.out.println("countEvenNumbers from nums3 [] = {2, 4, 6, 8, 10} ::" );
        countInteger.countEvenNumbers(nums3); // Expected: 5

        int[] nums4 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; // Mixed even and odd numbers
        System.out.println("count of Even and Odd Numbers from nums4 [] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10} ::" );
        countInteger.countEvenNumbers(nums4); // Expected  Even: 5, Odd:5
    }

}
