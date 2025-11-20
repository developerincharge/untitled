package loops;

public class DoWhileExperiments {
    public static void main(String[] args) {

        // example code

        int i = 0;
        do {
            System.out.println(i);
            i++;
        } while (i < 10);

        int j = 0;
        do {
            System.out.println(j);
            j++;
        } while (j < 10);

//        int k = 0;
//        do {
//            System.out.println(k);
//            k++;
//        } while (k < 10);
//
//        int l = 0;
//        do {
//            System.out.println(l);
//            l++;
//        } while (l < 10);




        // example  # 1

        // curly braces are optional and without curly braces we can take only one statement
        // between do and while which should not be a declarative statements.

        // as we know that do while loop,  we can not take a declarative statement
        //below do and while loop.... we are hard coding true it becomes an infinite loop until errors out ....

//        do
            //  int x = 100; can not use declarative statements not allowed
//            System.out.println("Hello");
//        while(true);

  //  not valid :

        // unreachable statement - outside the loop
        // do while loop is an infinite loop
//        do {
//            System.out.println("Hello");
//        } while(true);
//        System.out.println("Hi");


        // example 2

        // variable b is not initialized in do while loop
        // so we can not use b in do while loop
        // so it becomes infinite loop ....
//        int a = 10,  b = 20;
//        do{
//            System.out.println("hello");
//        }while(a<b);
//        System.out.println("Hi");


        // example # 3

        // Condition 'a>b' is always 'false' , since it is false and do while is never executed
        // we are not modifying these values and a is not modifying and b is also not being modifying
        // so in fact it executes only once and it will print "Hello: and "Hi"

        // valid code , this will not execute next time

//        int a = 10,  b = 20;
//        do{
//            System.out.println("hello");
//        }while(a>b);
//        System.out.println("Hi");


        // example # 4
        // since it is true outside statement is not reachable
        // so it will print "Hello" after removing outside statement and it is infinite loop

//        final int a = 10,  b = 20;
//        do{
//            System.out.println("hello");
//        }while(a<b);
//        //System.out.println("Hi");



                 // example 5
        //Condition 'a>b' is always 'false'  , since it is false and do while is never executed
        // we are not modifying these values and a is not modifying and b is also not being modifying
        // so in fact it executes only once and it will print "Hello: and "Hi"

          // valid code , this will execute once
//        final int a = 10,  b = 20;
//        do{
//            System.out.println("hello");
//        }while(a>b);
//        System.out.println("Hi");


          // example # 6

        // infinite loop
        // since it is true and do while is executed
//        do
//            System.out.println("Hello");
//        while(true);


          // example # 7

        // there is no statement
       // valid code , but it is infinite loop does not anything
//        do;
//        while(true);

          // example # 8
       // so without curly braces, declarative statements are not allowed

       // not valid code, compilation error

//        do
//            int x = 10;
//         while(true);


        // infinite loop
        // since it is true and do while is executed

//        do {
//            int x = 10;
//            System.out.println("Hello : "+x);
//        }while(true);


        // example 9
          // do without semicolon is not valid


//        do
//           while(true);





    }
}
