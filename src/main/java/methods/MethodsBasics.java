package methods;

public class MethodsBasics {

    public static void main(String[] args) {

/*        for(String arg : args){
            System.out.println(arg);
        }*/
        //System.out.println(arg);
        /***
         * Methods in Java
         * A method is a block of code that performs a specific task.
         * Methods are used to organize code, improve readability,
         * and promote code reusability.
         * Methods parameter are  input value accepted by method and can return a value.
         * Methods are defined using the following syntax:
         *         // Declaring and Calling Methods in Java
         * returnType methodName(parameterType parameterName, parameterType parameterName, ...) {
         *     // method body
         *     return returnValue; // if returnType is not void
         *     }
         *     *     - returnType: The data type of the value that the method returns.
         *            If the method does not return a value, use void.
         *           int average(int a, int b) {
         *            return (a + b) / 2;
         *           }
         *     * Methods can be called by using the method name followed by parentheses.
         *     methodName(arguments);
         *
         */




       int averageFunction = average(4, 6, false);
       int doubleOfAve = averageFunction * 2;
        System.out.println("Double of Average is : " + doubleOfAve);
        int avg = average(10, 20, true);
        System.out.println("Returned Average is : " + avg);
         int min = minimum(30, 20);
        System.out.println("Minimum is : " + min);
        int minMath = minMath(15, 25);
        System.out.println("Minimum using Math.min is : " + minMath);


    }
        // 4. Method with parameter and with return type
        public static int average(int a, int b, boolean shouldAverage){
        if(shouldAverage == false){
            return -1;
        }
              int avg = (a + b) / 2;
            System.out.println("Average is : " + avg);
                return avg;
        }


        static int minimum(int a, int b){
            return (a < b) ? a : b;
        }
    static int minMath(int a, int b){
        return Math.min(a, b);
    }


        // 1. Method without parameter and without return type
        //2. Method with parameter and without return type
        //3. Method without parameter and with return type
        //4. Method with parameter and with return type

}
