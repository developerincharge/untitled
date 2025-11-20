package arrays;

public class AnonymousArrayExample {

    public static void main(String[] args) {

     // garbage collectors clears the memory for anonymous array from Heap
        // traditionally you have to create a new array and assign it to a variable
//        int[] myArray = new int[]{1,2,3,4,5};
//        System.out.println(sum(myArray));


        int numbers[] = new int[]{23, 12, 6, 7, 15, 3, 2, 56};

//        int sum = 0;
//       // enhanced for loop
//        for(int number : numbers){
//            sum += number;
//        }
//        System.out.println("Sum is: " + sum);



//        int min = 0;
//        // traditional for loop to find min value in array
//        for(int i =0; i < numbers.length; i++){
//
//            if(i == 0){
//                min = numbers[i];
//            } else if(numbers[i] < min){
//                min = numbers[i];
//            }
//
//        }
//        System.out.println("Min value is: " + min);



//        int min = Integer.MAX_VALUE;
//        // enhanced for loop to find min value in array
//        for(int number : numbers){
//            if(number < min) {
//                min = number;
//            }
//        }
//        System.out.println("Min value is: " + min);

        int max = Integer.MIN_VALUE;
        // enhanced for loop to find max value in array
        for(int number : numbers){
            if(number > max) {
                max = number;
            }
        }
        System.out.println("Max value is: " + max);





          //  traditional for loop fo sum of array elements


        System.out.println(sum(new int[]{1,2,3,4,5}));
        System.out.println(sum(new int[]{6,7,8,9,10}));
        System.out.println(sum(new int[]{11,12,13,14,15}));
        System.out.println(sum(new int[]{21,22,23,24,25}));
        System.out.println(sum(new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15, 16,17,18,19,20 ,21,22,23,24,25}));



    }
        // method that takes an anonymous array as an argument
    private static int sum(int[] numbers) {
        int total = 0;
        for( int num : numbers){
            total += num;
        }
        return total;
    }
}
