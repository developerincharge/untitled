package coding;

public class SumOfDigitsChallenge {
    public int sumOfDigits(int number) {
        // Handle negative numbers by taking their absolute value
        number = Math.abs(number);

        // Initialize the sum to 0
        int sum = 0;

        // Use a while loop to iterate through the digits
        while (number > 0) {
            // Extract the last digit
            int digit = number % 10;
            // Add the digit to the sum
            sum += digit;
            // Remove the last digit from the number
            number = number / 10;
        }
        // Return the final sum
        return sum;
    }

    // Main method to test the sumOfDigits method
    public static void main(String[] args) {
        SumOfDigitsChallenge totalSum = new SumOfDigitsChallenge();

        // Test cases
        System.out.println("sumOfDigits(5) => " + totalSum.sumOfDigits(5)); // Expected: 5
        System.out.println("sumOfDigits(12345) => " + totalSum.sumOfDigits(12345)); // Expected: 15
        System.out.println("sumOfDigits(-9876) =>  " + totalSum.sumOfDigits(-9876)); // Expected: 30
        System.out.println("sumOfDigits(0) => " + totalSum.sumOfDigits(0)); // Expected: 0
        System.out.println("sumOfDigits(5432) => " + totalSum.sumOfDigits(5432)); // Expected: 14
        System.out.println("sumOfDigits(-732) => " + totalSum.sumOfDigits(-732)); // Expected: 12
        System.out.println("sumOfDigits(123456789) => " + totalSum.sumOfDigits(123456789)); // Expected: 45
    }
}

