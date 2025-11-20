package controlstatements;

public class ControlStatementsExperiment {


    public static void main(String[] args) {

        checkNumber(10);
        checkNumber(-5);
        checkNumber(0);

        loopExamples();

        breakContinueExample();
    }

    // 1. Conditional Statements
    public static void checkNumber(int num) {
        if (num > 0) {
            System.out.println(num + " is a positive number");
        } else if (num < 0) {
            System.out.println(num + " is a negative number");
        } else {
            System.out.println("The number is zero");
        }
    }

    // 2. Loop Statements
    public static void loopExamples() {
        System.out.println("Using for loop to print numbers from 1 to 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        System.out.println("\nUsing while loop to print numbers from 1 to 5:");
        int count = 1;
        while (count <= 5) {
            System.out.println(count);
            count++;
        }
    }

    // 3. Jump Statements
    public static void breakContinueExample() {
        System.out.println("\nUsing break and continue:");
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                System.out.println("Encountered 5, exiting the loop");
                break; // Exit the loop
            }
            if (i % 2 == 0) {
                System.out.println(i + " is even, continuing to the next");
                continue; // Skip the remaining part of the current loop
            }
            System.out.println(i + " is odd");
        }

    }

}