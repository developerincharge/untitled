package streams;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class ParallelStreamDemo {
    public static void main(String[] args) {

        // A type of stream that enables parallel processing of elements
        // Allowing multiple threads to process parts oif the stream simultaneously
        // This can significantly improve performance for large data sets
        // workloads is distributed across multiple threads


         long startTime = System.currentTimeMillis();
        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(10).toList();
        List<Long> factorialList = list.stream().map(ParallelStreamDemo::factorial).toList();
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken with sequential Stream  : "+(endTime - startTime) +  "ms");


        startTime = System.currentTimeMillis();
        factorialList = list.parallelStream().map(ParallelStreamDemo::factorial).toList();
//        factorialList = list.parallelStream().map(ParallelStreamDemo::factorial)
//                .sequential().toList();
        endTime = System.currentTimeMillis();
        System.out.println("Time taken with parallel Stream  : "+(endTime - startTime) +  "ms");
        System.out.println(factorialList);
    //  Parallel Streams are most effective for CPU-intensive or large datasets where tasks are independent
    // They must add overhead for simple task or smaller datasets

    // Cumulative Sum  - adding first two then three, four ... till end.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        AtomicInteger sum = new AtomicInteger(0);
        //List<Integer> cumulativeSum = numbers.stream().map(sum::addAndGet).toList();
        List<Integer> cumulativeSum = numbers.parallelStream().map(sum::addAndGet).toList();
        System.out.println("Expected cumulatative sum: [ 1, 3, 6, 10, 15, 21, 28, 36, 45, 55");
        System.out.println(" Actual result with parallel stream :  "+cumulativeSum);




    }
    private static long factorial(int n){
        long result = 1;
        for(int i = 2; i <= n; i++){
            result *= i;
        }
        return result;
    }
}
