package arrays;

import java.util.Arrays;

public class ArraysIntroduction {
    public static void main(String[] args) {
        /*
         DECLARE ARRAYS:
         data-Type array-name[] ;
         data-type[] array-name ;

         MEMORY ALLOCATION:
         data-Type array-name[] = new data-Type[size];
         data-type[] array-name = new data-type[size];

         INITIALIZE ARRAY:
         data-Type array-name[] = {value1, value2, value3, value4, value5};
        */

        int[] a;
        int b[];

        a = new int[6];

        a[0] = 10;
        a[1] = 20;
        a[2] = 30;
        a[3] = 40;
        a[4] = 50;
        a[5] = 60;

       // int[] array = {12,4,5,9,8,6};

        // sorting {4,5,6,8,9,12}

        int[] array = {20,50,40,60,10,30};

      double median = findMedian(array);
        System.out.println(" Median  =   "+median);

 /*       for (int i = 0; i <= a.length - 1; i++) {
            System.out.print("Value of a[" + i + "] is: " + a[i]);

            System.out.println();

            // COMBINE DECLARATION AND ALLOCATE MEMORY
            //int c[] = new int[5];

            int[] d = {1, 2, 3, 4, 5};

            for (int j = 0; j <= d.length - 1; j++) {
                System.out.println("Values of array d is: " + d[j]);
            }
            System.out.println();
        }*/


        // Median of the int arr[] a



    }

    public static double findMedian(int[] array){
        Arrays.sort(array);
        int n = array.length;
        if(n % 2 == 0){
            return (array[n/2] + array[n/2 - 1])/2.0;
        }
        else{
            return array[n/2];
        }


    }
}
