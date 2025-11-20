package coding;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;



import static java.lang.Math.sqrt;
import static java.util.stream.Collectors.summingInt;

public class SumOfArrayList {

    public static void main(String[] args) {

        List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        int sum = list.stream().mapToInt(i -> i).sum();
        int sum1 = list.stream().reduce(0, (a, b) -> a + b);
        int sum2 = list.stream().filter(i -> i % 2 == 0).mapToInt(i -> i).sum();
        int sum3 = list.stream().filter(i -> i % 2 == 1).collect(summingInt(i -> i));


        System.out.println(sum);
        System.out.println(sum1);
        System.out.println(sum2);
        System.out.println(sum3);


        List<Integer> sum4 = list.stream().filter(n -> n % 2 == 0).map(n -> (int) Math.pow(2, n)).collect(Collectors.toList());
        System.out.println(sum4);

        List<Integer> sum5 = list.stream().map((a) -> (int) sqrt(a)).collect(Collectors.toList());
        System.out.println(sum5);
        System.out.println("List: "+list);
        System.out.println("Multiplication of all the elements of list : "+list.stream().reduce(1,  (a, b) -> a * b));
        System.out.println("Addition of each of the  elements in  list : "+list.stream().reduce(0,  (a, b) -> a + b));
        System.out.println("Sum of the Square root of each elements in the list : "+list.stream().map((a) -> (int) sqrt(a)).collect(Collectors.toList()));
        System.out.println("Sum of Square root of all elements in the list : "+list.stream().map((a) -> (int) sqrt(a)).reduce(0,  (a, b) ->  a + b));



    }

}
