package loops;

public class NestedLoops {
    public static void main(String[] args) throws InterruptedException {



        for(int i = 0; i < 15; i++) { // outer loop
            for(int j = 0; j <= i; j++) {  // inner loop
                System.out.print("* ");
            }
            System.out.println();
        }


        for(int i = 15; i > 0; i--) { // outer loop
             for(int j = 0; j < i; j++) {  // inner loop
                 System.out.print("* ");
             }
             System.out.println();
         }


        for (int i = 0; i <10 ; i++) {
            int j = 0;
            while(j <= i) {
                System.out.print("# ");
                j++;
            }
            System.out.println();
        }

      /*  for (int hour = 0; hour < 24; hour++) { // outer loop for hours
            for (int minute = 0; minute < 60; minute++) {  // inner loop for minutes
                for (int second = 0; second < 60; second++) {  // inner loop for seconds
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
                    // Print the current time in HH:MM:SS format
                    System.out.printf("%02d:%02d:%02d\n", hour, minute, second);

                    // Pause for 1 second to simulate real-time
                    Thread.sleep(1);

                }
            }

        }*/

    }

}
