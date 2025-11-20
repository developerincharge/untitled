package codeexamples;

public class LeftRotateArrayDemo {
    public static void main(String[] args) {

        int array[] = {10, 20, 30, 40, 50};

        // store the value of the first element to the temp variable
        // as we are going to shift all the elements to the left, temp[0] = 10;
        int temp = array[0];

         // shift all the elements to the left
        for(int i = 1; i < array.length; i++) {
            array[i-1] = array[i];
        }
        // assign the temp variable to the last position
         array[array.length-1] = temp;
         for(int i : array) {
            System.out.print(" "+i);
        }
    }
}
