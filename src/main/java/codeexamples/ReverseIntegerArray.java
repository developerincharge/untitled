package codeexamples;

import java.util.Arrays;

public class ReverseIntegerArray {
    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5,23,24,25,26,27,28,6,7,8,33,34,35,9,10,12,13,14,15,16,17,18,19,20,21,22,29,30,31,32,36,37,38,39,40};

        //System.out.println("Reversed Array: " + Arrays.toString(arr));

        int low = 0;
        int high = arr.length-1;

        Arrays.sort(arr);

        while(low < high){
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++;
            high--;
        }

        System.out.println("Reversed Array: " + Arrays.toString(arr));

/*     for(int i : arr){
               System.out.print(" "+i);
           }
        System.out.println();*/

    }
}
