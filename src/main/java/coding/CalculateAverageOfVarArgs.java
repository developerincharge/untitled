package coding;

public class CalculateAverageOfVarArgs {


    public static double calculateAverage(int... numbers) {
        // Handle the case where no numbers are provided
        if (numbers.length == 0) {
            return 0.0;
        }
        // Calculate the sum of the numbers
        int sum = 0;
        for (int num : numbers) {
                sum += num;
        }
        // Calculate the average by dividing the sum by the number of elements
        // Cast sum to double to ensure accurate division

        return (double) sum / numbers.length;
    }

    // Main method to test the calculateAverage method
    public static void main(String[] args) {
        // Test cases
        System.out.println("calculateAverage() => " + calculateAverage()); // Expected: 0.0
        System.out.println("calculateAverage(5) => " + calculateAverage(5, -5)); // Expected: 5.0
        System.out.println("calculateAverage(2, 4, 6, 8) => " + calculateAverage(2, 4, 6, 8)); // Expected: 5.0
        System.out.println("calculateAverage(10, 20, 30) => " + calculateAverage(10, 20, 30)); // Expected: 20.0
    }

}
