package loops;

public class WhileLoopExperiments {

    public static void main(String[] args) {
          // while loop is being used when you dont know the number of iterations

          // while working with enums , until it ends

        // valid

        // while(true) {
        // infinite loop , it will never stop, have to break the statement

        // }

        //  while(true);

//        while(true){
//        int x = 100;
//    }


        // not Valid

/*
    while(1){

    }
    while(1.0{

    }
    while(-1){

    }
    */


     //  while(true)   // one statement in not accurate declaration
     //    int x = 100;


        // Point # 1

//        while(true){
//            System.out.println("hello");
//            break;
//        }
//        System.out.println("Hi");

        // this works :
//        while(true){
//            System.out.println("hello");
//            break;
//        }
//        System.out.println("Hi");

       // Point # 2
        //  false condition never works

//        while(false){
//            System.out.println("hello");
//        }
//        System.out.println("Hi");


        // Point # 3

     //   never stops

//     int a = 10, b = 20;
//     while(a<b){
//         System.out.println("hello");
//     }
//        System.out.println("Hi");


       // this works


        int a = 10, b = 20;
        while(a<b){
            System.out.println("hello  = "+ a);
            a++;
            //b--;
        }
        System.out.println("Hi");


        // Point # 4

     //   not working
 //    int a = 10, b = 20;
//     while(a>b){
//         System.out.println("hello");
//     }
//        System.out.println("Hi");



        // Point # 5

        //  this does not works

//      final  int a = 10, b = 20;
//      while(a<b){
//         System.out.println("hello");
//     }
//        System.out.println("Hi");


        // Point # 6


//        //  this does not works

//        final  int a = 10, b = 20;
//        while(a>b){
//            System.out.println("hello");
//        }
//        System.out.println("Hi");




        // Point # 7


  //  value of x i final , so the compiler know the value of x is not change  , so it will not work
  //  value of y is not final , so the compiler does not know the value of y can change.
//        final  int x = 10;
//        int y = 20;
//        while(x<y){
//            System.out.println("hello");
//            y--;
//        }
//        System.out.println("Hi");
//
//          // on compilation
//        y = 30;
//        System.out.println(" Value of x is " + 10);
//        System.out.println(" Value of y is " +y);













    }

}
