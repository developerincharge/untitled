package loops;

public class BreakAndContinue {
    public static void main(String[] args) throws InterruptedException {


     //     BREAK
        for (int i = 0; i < 10; i++) {
            if(i == 5){
                break;
              //  continue;
            }
            System.out.println(i);
        }


      //  CONTINUE
        for (int i = 0; i < 10; i++) {
            if(i == 5){
            //   break;
                continue;
            }
            System.out.println(i);
        }



    // Digital Clock
   //outer:  label to stop the loop:
//     for (int hour = 0; hour < 24; hour++) { // outer loop for hours
//            for (int minute = 0; minute < 60; minute++) {// inner loop for minutes
//                for (int second = 0; second < 60; second++) {// inner loop for seconds
//
//                    if(minute == 30){
//                        continue;
//                    }
//                    if(hour == 10){
//                        break;
//                    }
//
//                    if(second == 5){
//                        break;
//                      // break outer;
//                    }
//
//                    System.out.print("\033[H\033[2J");
//                    System.out.flush();
//                    // Print the current time in HH:MM:SS format
//                    System.out.printf("%02d:%02d:%02d\n", hour, minute, second);
//
//                    // Pause for 1 second to simulate real-time
//                    Thread.sleep(5);
//
//                }
//            }
//
//        }





    }
}
