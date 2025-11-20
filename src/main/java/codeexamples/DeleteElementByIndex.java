package codeexamples;
import java.util.Arrays;

public class DeleteElementByIndex {

    public static void main(String[] args) {


        int[] firstArray = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(" Original Array :  "+ Arrays.toString(firstArray));
        int index = 7;

        int[] newArray = new int[firstArray.length - 1];

        for (int i = 0, j = 0; i < firstArray.length; i++) {
            if (i == index) {
                continue;
            }
            newArray[j++] = firstArray[i];
        }
        System.out.println("  New  Array :  " + Arrays.toString(newArray));
    }

}
