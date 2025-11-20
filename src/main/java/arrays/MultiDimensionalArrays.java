package arrays;

public class MultiDimensionalArrays {
    public static void main(String[] args) {


    // Declaration
    //    int[][] my2DArray;

        // Memory Allocation
       //   my2DArray = new int[3][3];

   //     int [][] my2DArray = new int[3][3];

        int [][] my2DArray = {
    //row/column   0 1 2
                  {1,2,3},
                  {4,5,6},
                  {7,8,9}
        };

        System.out.println("#######  Before Updating  ########");
        System.out.println(" 2D-Array - " + my2DArray[0][2]);
        System.out.println(" 2D-Array - " + my2DArray[1][2]);
        System.out.println(" 2D-Array - " + my2DArray[2][2]);


        my2DArray[0][2] = 5;
        my2DArray[1][2] = 15;
        my2DArray[2][2] = 25;


        System.out.println("########   After Updating    #########");
        System.out.println(" 2D-Array - " + my2DArray[0][2]);
        System.out.println(" 2D-Array - " + my2DArray[1][2]);
        System.out.println(" 2D-Array - " + my2DArray[2][2]);


        System.out.println("#######    Another Example  #########");


        // row -> student roll number
        // column -> subject marks position


//        int marks[][] = new int[4][3];
//
//        marks[0][0] = 35;
//        marks[0][1] = 90;
//        marks[0][2] = 55;
//
//        marks[1][0] = 65;
//        marks[1][1] = 75;
//        marks[1][2] = 85;
//
//        marks[2][0] = 45;
//        marks[2][1] = 95;
//        marks[2][2] = 80;
//
//        marks[3][0] = 25;
//        marks[3][1] = 55;
//        marks[3][2] = 65;

        int marks[][] = {
                {35, 90, 55},
                {65, 75, 85},
                {45, 95, 80},
                {25, 55, 65}
        };

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i + 1) + " Marks:");
            for (int j = 0; j < marks[i].length; j++) {
                System.out.println(" Subject " + (j + 1) + ": " + marks[i][j]);
            }
        }

    }
}
