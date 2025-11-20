package coding;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ReversingIntArray {

    private static void reverseIntegerArray(int[] arr) {


        for (int i = 0; i < arr.length / 2; i++) {
           int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
        System.out.println(Arrays.toString(arr));


/*         IntStream.range(0, arr.length / 2).forEach(i -> {
             int temp = arr[i];
             arr[i] = arr[arr.length - 1 - i];
             arr[arr.length - 1 - i] = temp;
         });
        System.out.println(Arrays.toString(arr));*/

    }


    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        reverseIntegerArray(arr);
    }


}
