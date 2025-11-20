package lambda;

import java.util.Comparator;

public class ComparatorLambdaExample {

    public static void main(String[] args) {

        // traditional
  Comparator<Integer> comparator = new Comparator<Integer>() {
      @Override
      public int compare(Integer o1, Integer o2) {
          return o1.compareTo(o2); // 0 -> o1 == o2
                                   // 1 ->  o1 > o2
                                   // -1 -> o1 < o2
      }
  };
        System.out.println("Result of the Comparator is : "+comparator.compare(2,2));
        System.out.println("Result of the Comparator is : "+comparator.compare(3,2));
        System.out.println("Result of the Comparator is : "+comparator.compare(2,3));


          // Lambda way

        Comparator<Integer> comparatorLambda = ( Integer a, Integer b) -> a.compareTo(b);
        System.out.println("Result of the Comparator Lambda is : "+comparatorLambda.compare(3,2));
              // data type no need to declare
        Comparator<Integer> comparatorLambda1 = (a, b) -> a.compareTo(b);
        System.out.println("Result of the Comparator Lambda is : "+comparatorLambda1.compare(2,3));
            // method reference
        Comparator<Integer> comparatorLambda2 = Integer::compareTo;
        System.out.println("Result of the Comparator Lambda is : "+comparatorLambda2.compare(2,2));

    }
}
