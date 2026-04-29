package math;

public class LearningMathFunction {

    public static void main(String[] args) {

        int a = 4;
        int b = 7;

        System.out.println("The maximum value between " + a + " and " + b + " is: " + Math.max(a, b));
        System.out.println("The minimum value between " + a + " and " + b + " is: " + Math.min(a, b));
        System.out.println("The square root of " + a + " is: " + Math.sqrt(a));
        System.out.println(a + " raised to the power of " + b + " is: " + Math.pow(a, b));
        System.out.println("The maximum value is: " + Math.max(10, 20));
        System.out.println("The minimum value is: " + Math.min(10, 20));
        System.out.println("The square root of 16 is: " + Math.sqrt(16));
        System.out.println("The power of 2 raised to 3 is: " + Math.pow(2, 3));
        System.out.println("The power of 3 raised to 4 is: " + Math.pow(3, 4));
        System.out.println("The print the value of  PI : " + Math.PI);
        System.out.println("Generating a Random number between 0 and 1: " + Math.random());
        System.out.println("The absolute value of -99 is: " + Math.abs(-99));
        System.out.println("Generating a Random integer value between 0 and 10: " + getRandomValue());
        System.out.println("Generating a Random integer value between 10 and 20: " + getRandom(10, 50));
        System.out.println("Floor Number`s of 5.07 is : " + Math.floor(5.07));
        System.out.println("Ceil Number`s of 5.57 is : " + Math.ceil(5.57));
        System.out.println("Rounding of 5.57 is : " + Math.round(5.57));

        for(int i = 0; i < 10; i++) {
            System.out.println("Random integer between 1 and 100 using utility method: " + getRandom(1, 100) );
        }
        for(int i = 0; i < 10; i++) {
            int random = (int) Math.round(Math.random() * 100 + 1); // Generates a random number between 1 and 100
            System.out.println("Random integer between 1 and 100 using Math : " + random);

        }


    }


    public static int getRandomValue() {
        return (int) (Math.random() * 10) + 1 ;

    }



    public static int getRandom(int a, int b) {
        return (int) (Math.random() * (b - a + 1)) + a;
    }

}
