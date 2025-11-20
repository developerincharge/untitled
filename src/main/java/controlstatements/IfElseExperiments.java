package controlstatements;

public class IfElseExperiments {
    public static void main(String[] args) {
        // required boolean as int through complication error

//        int x = 0;
//        if(x){
//            System.out.println("Hello World");
//        }else{
//            System.out.println("Hello Java");
//        }

         // as assignment operator = is not boolean expression and its not allowed

//        int x = 10;
//        if(x = 20){
//            System.out.println("Hello World");
//        }else{
//            System.out.println("Hello Java");
//        }


        //  valid


//        int x = 10;
//        if(x == 20){
//            System.out.println("Hello World");
//        }else{
//            System.out.println("Hello Java");
//        }

         //  valid its boolean expression as b=false is
        //  assigned and b is evaluated as a condition

//        boolean b = true;
//        if(b = false){
//            System.out.println("Hello World");
//        }else{
//            System.out.println("Hello Java");
//        }



  // valid just comparing boolean


//        boolean b = false;
//        if(!b){
//            System.out.println("Hello World");
//        }else{
//            System.out.println("Hello Java");
//        }


        //  valid , as boolean expression evualation is done  and then
        // it is false , as evaulating true , false is not printing  because there are no
        // no curly braces statements in if block, so it is not executed the first adjacent
        // statement, as the condition is dangling else block problem and else statement gets associated
        // with the nearest if block, so it gets associated with the nearest if block

//        if(true)
//        if(false) {
//            System.out.println("Hello World");
//        } else {
//            System.out.println("Hello Java");
//        }


        // it is true , as expression is evaluating true  ,
        // first  if block, so it gets evaluated as true with the nearest if block

//        if(true)
//            if(!false)
//                System.out.println("Hello World");
//             else
//                System.out.println("Hello Java");

        //  valid , as expression is evaluating we can use multiple statement with this logical operators  ,


//        int num = 15;
//        if (num > 10 && num < 20){
//            System.out.println("The number is between 10 and 20");
//        }


   //   Not valid : both statements will print because the condition is only
   //   evaluated as true and the last statement will always print because
   //   the second statement is not a part of if block and it considered only
   //   as a part first statement as true condition.

//        int num = 10;
//        if(num > 5)
//            System.out.println("The number is greater than 5");
//            System.out.println("This will always print");

       //  valid  :  As the first statement is a part of if block and
        //   the second statement will print irrespective  of conditions
        //   as it always considered is a part of else block
        //  as shown in below example that is valid of coding
        int num = 10;
        if(num > 5){
            System.out.println("The number is greater than 5");
        }else{
            System.out.println("This will always print");
        }


    }
}
