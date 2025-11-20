package controlstatements;

public class ControlFlowExperiments {

    public static void main(String[] args) {

        // Nested "if-else" Statements

//        boolean isRaining = false;
//        int tempreature = 3;
//
//        if (isRaining) {
//            System.out.println("Take the Umbrella");
//
//            if (tempreature < 20) {
//                System.out.println("Wear a jacket, it's cold out there");
//            }
//
//        } else {
//            System.out.println("It's clear, No need for the Umbrella");
//        }

        // if-else-if-else Statements

//        int number = 44;
//        if(number > 0) {
//            System.out.println(number+ "  is a positive number");
//            if(number % 2 == 0) {
//                System.out.println(number+ "  is positive and an even number");
//            }else if (number % 2 != 0) {
//                System.out.println(number + "  is positive and an odd number");
//            }
//
//        } else {
//            System.out.println(number+ "  is not positive number");
//        }
//        System.out.println("Thank you!");


            //  "if-else-if-else Ladders" Statements


//        int num = -45;
//        if (num > 0) {
//            System.out.println(num + " is a positive number");
//        } else if (num < 0) {
//            System.out.println(num + " is a negative number");
//        } else {
//            System.out.println("The number is zero");
//        }

        //  "if-else-if-else Ladder"

        int age = 15;
        if(age < 13){
            System.out.println("You are a child");
        }else if (age >= 13 && age < 20){
            System.out.println("You are a teenager");
        } else if (age >= 20 && age < 60) {
            System.out.println("You are an adult");
        }else{
            System.out.println("You are a senior citizen");
        }

    }

}
