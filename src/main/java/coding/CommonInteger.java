package coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonInteger {

    public static void main(String[] args) {

        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {4, 5, 6, 7, 8};

        fetchCommonElement(array1, array2);

   //     System.out.println();
        // sort the array  and remove the duplicate value
        //System.out.println("# duplicates element #");
        Arrays.stream(array1)
                .filter(x -> Arrays.stream(array2)
                .anyMatch(y -> x == y))
                .boxed()
                .collect(Collectors.toSet())
                .forEach(System.out::print);

    }

    public static void fetchCommonElement(int[] arr1, int[] arr2) {
       // System.out.println("## first way  ##");
        Arrays.stream(arr1).filter(i -> Arrays.stream(arr2)
                .anyMatch(j -> i == j)).forEach(System.out::println);
//
//       // System.out.println("## Second way  ##");
//        Arrays.stream(arr1)
//                .filter(number -> Arrays.stream(arr2)
//                        .anyMatch(arr2Number -> arr2Number == number))
//                .forEach(System.out::println);
//
//       // System.out.println("## third way  ##");
//
//       List<Integer> commonElements = Arrays.stream(arr1)
//                .filter(number -> Arrays.stream(arr2)
//                        .anyMatch(arr2Number -> arr2Number == number))
//                .boxed()
//                .toList();
//   //     System.out.println("Common Elements are : " + commonElements);
//
//
//     //   System.out.println("## fourth way  ##");
//        //  Another way
//      //  System.out.println("Common elements:");
//        for (int num1 : arr1) {
//            for (int num2 : arr2) {
//                if (num1 == num2) {
//                    System.out.print(num1 + " ");
//                    break; // Avoid duplicate printing
//                }
//            }
//        }


   }
}
