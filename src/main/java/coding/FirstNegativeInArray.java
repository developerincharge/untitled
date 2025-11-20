package coding;

public class FirstNegativeInArray {

    public static void printFirstNegative(int[] numbers){
        for(int num : numbers){
            if(num < 0){
                System.out.println(num);
                return;
            }
        }
        System.out.println("No negative found");
    }

    public static void main(String[] args) {


        // Test cases
        printFirstNegative(new int[] {1, 2, 3, -4, 5});     // Expected: -4
        printFirstNegative(new int[] {1, 2, 3, 4, 5});      // Expected: No negative numbers found
        printFirstNegative(new int[] {-1, -2, -3, -4, -5}); // Expected: -1


    }
}
