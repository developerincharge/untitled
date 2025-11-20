package oops.functionalInterfaces;

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {

        Walkable walkable = (int steps) -> {
            System.out.println("Walked  " + steps + " steps");
            return steps;
        };
        walkable.walks(5);


        Walkable obj = (int steps) -> 2 * steps;
        System.out.println("Walked " +obj.walks(5)+" steps");
    }
}

    interface Walkable {
          int walks(int steps);
    }



