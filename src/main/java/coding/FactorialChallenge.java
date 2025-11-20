package coding;

public class FactorialChallenge {

    public int factorialCalculator(int n) {
        // Handle negative numbers by returning 1
        if (n < 0) {
            return 1;
        }

        //  first method

        // Initialize factorial to 1
   /*     int factorial = 1;
        int i = 1;

        // Use a do-while loop to calculate the factorial
        do {
            factorial *= i; // Multiply factorial by i
            i++; // Increment i
        } while (i <= n); // Continue while i is less than or equal to n

        // Return the final factorial
        return factorial;
    }*/

       // Another method
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }
        return factorial;
    }



    // Main method to test the factorialCalculator method
    public static void main(String[] args) {
        FactorialChallenge challenge = new FactorialChallenge();

        // Test cases
        System.out.println("factorialCalculator(0) => " + challenge.factorialCalculator(0)); // Expected: 1
        System.out.println("factorialCalculator(5) => " + challenge.factorialCalculator(5)); // Expected: 120
        System.out.println("factorialCalculator(-5) => " + challenge.factorialCalculator(-5)); // Expected: 1
        System.out.println("factorialCalculator(-5) => " + challenge.factorialCalculator(6)); // Expected: 720
    }
}
