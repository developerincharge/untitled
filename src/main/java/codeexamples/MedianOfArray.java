package codeexamples;

import java.util.Arrays;

public class MedianOfArray {


    public static void main(String[] args) {
        int[] array = {1,2,3,4,5,6,7,8,9};
        System.out.println(findMedianOfArray(array));
    }

    public static double findMedianOfArray(int[] array) {
         Arrays.sort(array);
         int n = array.length;
        if (n%2 == 1) {
            return array[n/2];
        } else{
            return (array[n/2] + array[n/2 - 1])/2.0;
        }

    }
}
