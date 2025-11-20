package basiccalculator;

public class CalculatorProject {

    public static int substract(int num1, int num2){
        return  num1 - num2;
    }
    public static int addition(int num1, int num2){
        return  num1 + num2;
    }
    public static int multiplication(int num1, int num2){
        return  num1 * num2;
    }
    public static double division(int num1, int num2){
        return (double)num1 / num2;
    }


    public static void main(String[] args) {

      int number1 =  20;
      int number2 =  10;

        System.out.println("The addition is  :  "+addition(number1, number2));
        System.out.println("The Subtraction is  :  "+substract(number1, number2));
        System.out.println("The multiplication is  :  "+multiplication(number1, number2));
        System.out.println("The division is  :  "+division(number1, number2));


    }
}
