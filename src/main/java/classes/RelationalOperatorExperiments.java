package classes;

public class RelationalOperatorExperiments {

    public static void main(String[] args) {

        int i = 5;
        double d = 5.0;

        System.out.println(i == d);


        char char1 = 'A';
        char char2 = 'B';

        System.out.println(char1 == char2); // not right
        System.out.println(char1 > char2);  // not right
        System.out.println(char1 < char2);  // correct

        double result = 0.0 / 0.0;  // output is NAN not a Number
        System.out.println(result); // undesirable value in math operation is always NAN

        System.out.println(result > 5); //In relation operator NAN is part of float and double type and
        // considered greater than any other value

        boolean bool1 = true;
        boolean bool2 = false;
        System.out.println(bool1 != bool2);
    }
}
