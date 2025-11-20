package arrays;

public class MultiDimensionalDeepDive {
    public static void main(String[] args) {

        // DECLARATION

        // datType[][] arrayRefVar;
        // int[][] array;

        // datType[][] arrayRefVar;
        // int [][]array;

        // dataType arrayRefVar[][] ;
        // int array[][];

        // dataType []arrayRefVar[];
        // int []array[];

        // INITIALIZATION

//        int[][] array;
//        array = new int[3][3];

        // DECLARE WITH SIZE
      //  int[][] array = new int[3][3];

        // INLINE INITIALIZATION
        int array[][]  = {{1,2,3},{4,5,6},{7,8,9}};

        // PARTIAL INITIALIZATION
/*     int array[][]  = new int[3][3];
       array[0] = new int[] {1, 2, 3};
       array[1] = new int[] {4, 5};*/


       // ARRAY INITIALIZER SYNTAX
//        int array[][]  = new int[][]{
//                {1,2,3},
//                {4,5,6},
//                {7,8,9}
//        };
        //to find the length of array and its sub arrays
        System.out.println(array.length);
        System.out.println(array[0].length);
        System.out.println(array[1].length);
        System.out.println(array[2].length);

        for (int i = 0; i <array.length ; i++) {
            for (int j = 0; j <array[i].length ; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();

        }

    }
}
