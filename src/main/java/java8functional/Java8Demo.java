package java8functional;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class Java8Demo {
    public static void main(String[] args) {
        // streams
        // java 8 --> functional  programming (minimal code, functional interfaces, lambda expressions, method references,streams API and Date and Time API)
        // lambda  expression
        // lambda expression is a anonymous function ( no name, no return type, no access modifier)
        // syntax : (parameters) -> { body }

        // Functional Interfaces
        //Predicate<T>  -- boolean test(T t) - (Boolean valued function)
        //Function<T, R> -- R apply(T t)
        // Consumer<T>   -- void accept(T t)
        // Supplier<T>   -- T get()


        Thread t1 = new Thread(() -> {
            System.out.println("Task is running in a thread");
        });
        t1.start();

       MathOperation sumOperation =  (a, b) -> a + b;
         MathOperation multiplyOperation = (a, b) -> a * b;
            MathOperation subtractOperation = (a, b) -> a - b;
        int operation = sumOperation.operation(1, 2);
        System.out.println("Result: " + operation);


        // Predicate example
        Predicate<Integer> isEven = (n) -> n % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));

        Predicate<String> isWordStartsWithA = (s) -> s.startsWith("A");
        System.out.println("Does 'Apple' start with A? " + isWordStartsWithA.test("Apple"));


        // Function  --> works on input and produces output
        Function<Integer, String> intToString = (n) -> "Number: " + n;
        System.out.println(intToString.apply(5));

        // Function to calculate numbers
        Function<Integer, Integer> doubleIt = n -> 2 * n;
        Function<Integer, Integer> tripleIt = n -> 3 * n;
        System.out.println(doubleIt.andThen(tripleIt).apply(20));   // Output 120
        System.out.println(tripleIt.andThen(tripleIt).apply(20) ); // Output 180
        System.out.println(doubleIt.compose(tripleIt).apply(20));  // Output 120
        System.out.println(doubleIt.apply(100)); // Output: 200
        System.out.println(tripleIt.apply(100)); // Output: 200
       // Identity Function returns the same value as its input
        Function<Integer, Integer> identity = Function.identity();
        Integer res = identity.apply(5);
        System.out.println(res);


        // Consumer example
        Consumer<String> printConsumer = (s) -> System.out.println("Consumed: " + s);
        printConsumer.accept("Hello, World!");

        Consumer<Integer> printConsumer1 = (n) -> System.out.println("Consumed: " + n);
        printConsumer1.accept(100);

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        //list.forEach(printConsumer1);
        //list.iterator().forEachRemaining(System.out::println);

        Consumer<List<Integer>> printList = (s) ->{
            for(Integer i : s){
                System.out.println("Item: " + i);
            }
        };
        printList.accept(list);

        //Supplier example
        // Supplier<T>   -- T get()

        Supplier<String> stringSupplier = () -> "Hello from Supplier!";
        System.out.println(stringSupplier.get());

        Supplier<Double> randomValueSupplier = () -> Math.random();
        System.out.println("Random Value: " + randomValueSupplier.get());

        // Combines Predicate, Function, and Consumer example
        Predicate<Integer> predicate = x -> x % 2 == 0;
        Function<Integer, Integer> function = x -> x * x;
        Consumer<Integer> consumer = x -> System.out.println(x);
        Supplier<Integer> supplier = () -> 100;
    // output is 10000 by combining and getting the result from all functions
       if(predicate.test(supplier.get())){
              Integer result1 = function.apply(supplier.get());
              consumer.accept(result1);
       }


       // BiPredicate, BiFunction, BiConsumer examples
       BiPredicate<Integer, Integer> isSumEven = (a, b) -> (a + b) % 2 == 0;
        System.out.println(isSumEven.test(5, 5));

       BiFunction<Integer, Integer, Integer> biFunction = (a, b) -> a * b;
        System.out.println(biFunction.apply(5, 5));

        BiFunction<String, String, String> bifunction1 = (x, y) -> (x + y).toLowerCase();
        System.out.println(bifunction1.apply("Hello", "World"));

        BiFunction<String, String, Integer> bifunction2 = (x, y) -> (x + y).length();
        System.out.println(bifunction2.apply("Hello", "World"));

       BiConsumer<Integer, Integer> biConsumer = (a, b) -> System.out.println(a + ", " + b);
         biConsumer.accept(5, 10);

         // UnaryOperator Function example can use only one argument regardless of multiple
        UnaryOperator<Integer> unaryOperator  = x -> 2 * x;
        System.out.println(unaryOperator.apply(5));

        // BinaryOperator Function example can use only one argument regardless of multiple
        BinaryOperator<Integer> binaryOperator = (a, b) -> a * b;
        System.out.println(binaryOperator.apply(5, 5));

        // Method Reference --> use method without invoking and in place of lambda expression
        Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9).forEach(System.out::print);
        System.out.println();
        List<String> students = Arrays.asList("Syed", "Imtiaz", "Hassan", "Rizvi", "Nargis", "Fatima", "Rizvi", "Hussain");
        //students.forEach(s -> System.out.print(" "+s));
        students.forEach(System.out::println);

        // Constructor Reference
//        List<String> names = Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H");
//       names.stream().map(MobilePhone::new).collect(Collectors.toList()).forEach(System.out::println);
       students.stream().map(MobilePhone::new).collect(Collectors.toList()).forEach(System.out::println);

    }
//
//    private static void (String s) {
//        System.out.print(" " + s);
//    }
}

class MobilePhone{
    String name;

    public MobilePhone(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "MobilePhone{" +
                "name='" + name + '\'' +
                '}';
    }
}

//class Task implements Runnable{
//    @Override
//    public void run() {
//        System.out.println("Task is running in a thread");
//    }
//}

    interface MathOperation {
        int operation(int a, int b);

}