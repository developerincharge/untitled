package loops;

public class ForLoopExperiments {
    public static void main(String[] args) {

        // curly braces are optional. However, without curly braces,
        // you are allowed to have only one statement, which is not a declaration

//        for (int i = 0; i < 10; i++)
//            System.out.println("Hello");
//        System.out.println("Hi");


//        for (int i = 0; i < 10; i++);

//
//        for(int i = 0; i < 10; i++) {
//            int x = 10;
//
//        }



        // we are allowed to declare any number of variables in this  section,
        // however they should be of the same datatype.

//        for(int i = 0, j = 0; i < 10; i++) {
//            System.out.println("hello");
//        }

        // not allowed

//        for(int i = 0, int j = 0; i < 10; i++, j++) {
//            System.out.println("hello");
//        }
          // not allowed
//        for(int i = 0, String s ="Hi"; i<10; i++){
//            System.out.println("Hello");
//        }


    // initialization section can contain any valid java statement

//    int i = 0;
//        for(System.out.println("Hi"); i < 10; i++){
//            System.out.println("Hello");
//        }

   // Facts about conditional section in for loop :
   // This part is optional. If we skip this part then compiler
   // places "true" in its place

//   for(int i =0; true; i++){
//       System.out.println("Hello");
//   }

//  Conditional section should be boolean  expression

//  for(int i = 0; 20+10; i++){
//      System.out.println("Hello");
//  }

//        for(int i = 0; false; i++){
//            System.out.println("Hello");
//        }
//            System.out.println("Hi");


//        for(int i = 0; ; i++){
//            System.out.println("Hello");
//        }
//        System.out.println("Hi");

//       int a= 10, b = 20;  // it's always true
//        for(int i = 0; a<b; i++){
//            System.out.println("Hello");
//        }
//        System.out.println("Hi");

//        int a= 10, b = 20;  // it's always false
//        for(int i = 0; a>b; i++){
//            System.out.println("Hello");
//        }
//        System.out.println("Hi");

//        final int a= 10, b = 20;  // final variable will never change  its value
//        for(int i = 0; a<b; i++){
//            System.out.println("Hello");
//        }
//        System.out.println("Hi");

//        final int a= 10, b = 20;  //final variable will make condition always false the value never change
//        for(int i = 0; a>b; i++){
//            System.out.println("Hello");
//        }
//        System.out.println("Hi");



        // Facts about increment or decrement section in for loop :
        // Increment  or decrement section is optional. If we skip this part then compiler
        // places "i++" in its place , it can contain any valid java statement.

//        for(int i = 0; i < 10; System.out.println("Hi")){
//            System.out.println("Hello");
//        }





    }
}
