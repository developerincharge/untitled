package arraylist;

public class MultiDimensionalUseCases {
    public static void main(String[] args) {

        int  [][] pixelGrid = new int[10][10];

        // Let's initialize it with some values
        for(int i =0; i < pixelGrid.length; i++){
            for(int j =0; j < pixelGrid[i].length; j++){
                pixelGrid[i][j] =  (i+j);  // just some values
            }
        }

        // Let's print it
        for(int i =0; i < pixelGrid.length; i++){
            for(int j =0; j < pixelGrid[i].length; j++){
                System.out.print(pixelGrid[i][j] + " ");
            }
            System.out.println();
        }
    }
}
