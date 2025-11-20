package arrays;

public class ArrayTest {

    public static void main(String[] args) {

        System.out.println("##########  static Array  ##########");

        int[] a = {11, 22, 33, 44, 55}; // arrays are object in java
        System.out.println(a[0]);
        System.out.println(a[1]);
        System.out.println(a[2]);
        System.out.println(a[3]);
        System.out.println(a.length);


        System.out.println("#########  Dynamic Array  #########");

        int[] b = new int[4];
        for(int i =0; i < b.length; i++){
            System.out.println(b[i]);
        }
         b[0] = 101;
         b[1] = 102;
         b[2] = 103;
         b[3] = 104;


        for(int i =0; i < b.length; i++){
            System.out.println(b[i]);
        }


        int[][] ab = new int [3][3];

    }
}
